package com.rbys.roomzy.ui.tenant;

import com.rbys.roomzy.R;
import com.rbys.roomzy.ui.BaseActivity;
import com.rbys.roomzy.model.*;
import com.rbys.roomzy.data.*;
import com.rbys.roomzy.util.AppFormatUtils;
import com.rbys.roomzy.util.SessionManager;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.button.MaterialButton;

import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class NguoiThueDichVuActivity extends BaseActivity {

    private ImageButton btnBack;
    private MaterialButton btnContactLandlordServices;
    private TextView tvPriceInternet, tvPriceLaundry, tvPriceWater, tvPriceParking;
    private RecyclerView rvExtraServices;

    private DichVuDataSource dichVuDataSource;
    private PhongTroDichVuDataSource phongTroDichVuDataSource;
    private HopDongDataSource hopDongDataSource;
    private KhachThueDataSource khachThueDataSource;
    private PhongTroDataSource phongTroDataSource;
    private TaiKhoanDataSource taiKhoanDataSource;
    private SessionManager sessionManager;
    private String landlordPhone = "";
    private final DecimalFormat formatter = new DecimalFormat("#,###");

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_nguoi_thue_dich_vu);

        sessionManager = new SessionManager(this);
        dichVuDataSource = new DichVuDataSource(this);
        phongTroDichVuDataSource = new PhongTroDichVuDataSource(this);
        hopDongDataSource = new HopDongDataSource(this);
        khachThueDataSource = new KhachThueDataSource(this);
        phongTroDataSource = new PhongTroDataSource(this);
        taiKhoanDataSource = new TaiKhoanDataSource(this);

        initViews();
    }

    @Override
    protected void onResume() {
        super.onResume();
        loadLandlordContact();
        loadServiceRates();
    }

    private void initViews() {
        btnBack = findViewById(R.id.btnBack);
        btnContactLandlordServices = findViewById(R.id.btnContactLandlordServices);
        tvPriceInternet = findViewById(R.id.tvPriceInternet);
        tvPriceLaundry = findViewById(R.id.tvPriceLaundry);
        tvPriceWater = findViewById(R.id.tvPriceWater);
        tvPriceParking = findViewById(R.id.tvPriceParking);
        rvExtraServices = findViewById(R.id.rvExtraServices);

        if (rvExtraServices != null) {
            rvExtraServices.setLayoutManager(new LinearLayoutManager(this));
        }

        btnBack.setOnClickListener(v -> finish());
        btnContactLandlordServices.setOnClickListener(v -> {
            if (landlordPhone != null && !landlordPhone.isEmpty()) {
                try {
                    Intent intent = new Intent(Intent.ACTION_DIAL);
                    intent.setData(Uri.parse("tel:" + landlordPhone));
                    startActivity(intent);
                } catch (Exception e) {
                    Toast.makeText(this, "Không tìm thấy ứng dụng gọi điện trên thiết bị", Toast.LENGTH_SHORT).show();
                }
            } else {
                Toast.makeText(this, "Vui lòng liên hệ trực tiếp với chủ trọ của bạn", Toast.LENGTH_SHORT).show();
            }
        });
    }

    private void loadLandlordContact() {
        KhachThue kt = khachThueDataSource.layTheoIdTaiKhoan(sessionManager.getUserId());
        if (kt == null && sessionManager.getPhone() != null) {
            kt = khachThueDataSource.layTheoSoDienThoai(sessionManager.getPhone());
        }
        if (kt != null) {
            HopDong hd = hopDongDataSource.layTheoKhachThue(kt.getId());
            if (hd == null) {
                hd = hopDongDataSource.layHopDongGanNhatTheoKhachThue(kt.getId());
            }
            if (hd != null) {
                PhongTro pt = phongTroDataSource.layTheoId(hd.getIdPhong());
                if (pt != null) {
                    TaiKhoan landlord = taiKhoanDataSource.layTheoId(pt.getIdQuanLy());
                    if (landlord != null && landlord.getSoDienThoai() != null) {
                        landlordPhone = landlord.getSoDienThoai();
                    }
                }
            }
        }
        if (landlordPhone == null || landlordPhone.isEmpty()) {
            TaiKhoan defaultAdmin = taiKhoanDataSource.layTheoId(1);
            if (defaultAdmin != null && defaultAdmin.getSoDienThoai() != null) {
                landlordPhone = defaultAdmin.getSoDienThoai();
            }
        }
    }

    private void loadServiceRates() {
        int managerId = 1;
        int currentRoomId = -1;

        KhachThue kt = khachThueDataSource.layTheoIdTaiKhoan(sessionManager.getUserId());
        if (kt == null && sessionManager.getPhone() != null) {
            kt = khachThueDataSource.layTheoSoDienThoai(sessionManager.getPhone());
        }
        if (kt != null) {
            HopDong hd = hopDongDataSource.layTheoKhachThue(kt.getId());
            if (hd == null) {
                hd = hopDongDataSource.layHopDongGanNhatTheoKhachThue(kt.getId());
            }
            if (hd != null) {
                currentRoomId = hd.getIdPhong();
                PhongTro pt = phongTroDataSource.layTheoId(hd.getIdPhong());
                if (pt != null) {
                    managerId = pt.getIdQuanLy();
                }
            }
        }

        List<DichVu> list = dichVuDataSource.layTatCa(managerId);
        if (list != null) {
            for (DichVu dv : list) {
                if (dv == null || dv.getTenDichVu() == null) continue;
                String name = dv.getTenDichVu().toLowerCase();
                if (name.contains("wifi") || name.contains("internet")) {
                    if (tvPriceInternet != null) tvPriceInternet.setText(AppFormatUtils.formatCurrency(dv.getDonGia()) + "/tháng");
                } else if (name.contains("giặt") || name.contains("giat")) {
                    if (tvPriceLaundry != null) tvPriceLaundry.setText(AppFormatUtils.formatCurrency(dv.getDonGia()) + "/tháng");
                } else if (name.contains("nước") || name.contains("uống")) {
                    if (tvPriceWater != null) tvPriceWater.setText(AppFormatUtils.formatCurrency(dv.getDonGia()) + "/" + dv.getDonViTinh());
                } else if (name.contains("xe") || name.contains("gửi xe")) {
                    if (tvPriceParking != null) tvPriceParking.setText(AppFormatUtils.formatCurrency(dv.getDonGia()) + "/tháng");
                }
            }
        }

        if (rvExtraServices != null && list != null) {
            Map<Integer, PhongTroDichVu> appliedMap = new HashMap<>();
            if (currentRoomId > 0) {
                List<PhongTroDichVu> roomServices = phongTroDichVuDataSource.layTheoPhong(currentRoomId);
                for (PhongTroDichVu ptdv : roomServices) {
                    appliedMap.put(ptdv.getIdDichVu(), ptdv);
                }
            }
            rvExtraServices.setAdapter(new TenantServiceAdapter(list, appliedMap));
        }
    }

    private static class TenantServiceAdapter extends RecyclerView.Adapter<TenantServiceAdapter.ViewHolder> {
        private final List<DichVu> services;
        private final Map<Integer, PhongTroDichVu> appliedMap;

        TenantServiceAdapter(List<DichVu> services, Map<Integer, PhongTroDichVu> appliedMap) {
            this.services = services != null ? services : new ArrayList<>();
            this.appliedMap = appliedMap != null ? appliedMap : new HashMap<>();
        }

        @NonNull
        @Override
        public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
            View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_nguoi_thue_dich_vu, parent, false);
            return new ViewHolder(view);
        }

        @Override
        public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
            DichVu dv = services.get(position);
            holder.tvName.setText(dv.getTenDichVu());

            boolean isApplied = appliedMap.containsKey(dv.getId());
            if (isApplied) {
                PhongTroDichVu ptdv = appliedMap.get(dv.getId());
                double qty = ptdv != null ? ptdv.getSoLuong() : 1.0;
                String priceStr = AppFormatUtils.formatCurrency(dv.getDonGia()) + " / " + dv.getDonViTinh();
                if (dv.getLaDichVuDongHo() == 0 && qty > 1) {
                    priceStr += " (SL: " + (qty == (long) qty ? (long) qty : qty) + ")";
                }
                holder.tvPrice.setText(priceStr);
                holder.tvStatus.setText("Đang dùng");
                holder.tvStatus.setTextColor(ContextCompat.getColor(holder.itemView.getContext(), R.color.status_green));
                holder.tvStatus.setBackgroundResource(R.drawable.bg_status_green);
            } else {
                holder.tvPrice.setText(AppFormatUtils.formatCurrency(dv.getDonGia()) + " / " + dv.getDonViTinh());
                holder.tvStatus.setText("Chưa đăng ký");
                holder.tvStatus.setTextColor(ContextCompat.getColor(holder.itemView.getContext(), R.color.primary));
                holder.tvStatus.setBackgroundResource(R.drawable.bg_status_blue);
            }

            String nameLower = dv.getTenDichVu() != null ? dv.getTenDichVu().toLowerCase() : "";
            if (nameLower.contains("điện") || nameLower.contains("dien")) {
                holder.ivIcon.setImageResource(R.drawable.ic_flash);
            } else if (nameLower.contains("nước") || nameLower.contains("nuoc")) {
                holder.ivIcon.setImageResource(R.drawable.ic_water);
            } else if (nameLower.contains("wifi") || nameLower.contains("internet")) {
                holder.ivIcon.setImageResource(R.drawable.ic_wifi);
            } else if (nameLower.contains("xe")) {
                holder.ivIcon.setImageResource(R.drawable.ic_parking);
            } else if (nameLower.contains("giặt") || nameLower.contains("giat")) {
                holder.ivIcon.setImageResource(R.drawable.ic_laundry);
            } else {
                holder.ivIcon.setImageResource(R.drawable.ic_services);
            }
        }

        @Override
        public int getItemCount() {
            return services.size();
        }

        static class ViewHolder extends RecyclerView.ViewHolder {
            ImageView ivIcon;
            TextView tvName, tvPrice, tvStatus;

            ViewHolder(View v) {
                super(v);
                ivIcon = v.findViewById(R.id.ivTenantServiceIcon);
                tvName = v.findViewById(R.id.tvTenantServiceName);
                tvPrice = v.findViewById(R.id.tvTenantServicePrice);
                tvStatus = v.findViewById(R.id.tvTenantServiceStatus);
            }
        }
    }
}
