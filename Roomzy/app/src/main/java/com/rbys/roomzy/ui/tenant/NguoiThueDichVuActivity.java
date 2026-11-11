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
import android.widget.ImageButton;
import android.widget.TextView;
import android.widget.Toast;

import com.google.android.material.button.MaterialButton;

import java.text.DecimalFormat;
import java.util.List;

public class NguoiThueDichVuActivity extends BaseActivity {

    private ImageButton btnBack;
    private MaterialButton btnContactLandlordServices;
    private TextView tvPriceInternet, tvPriceLaundry, tvPriceWater, tvPriceParking;

    private DichVuDataSource dichVuDataSource;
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
    }
}

