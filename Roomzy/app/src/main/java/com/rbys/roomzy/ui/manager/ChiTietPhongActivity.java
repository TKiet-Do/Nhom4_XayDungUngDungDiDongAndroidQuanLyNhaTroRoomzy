package com.rbys.roomzy.ui.manager;

import com.rbys.roomzy.R;
import com.rbys.roomzy.ui.BaseActivity;
import com.rbys.roomzy.model.DichVu;
import com.rbys.roomzy.model.HopDong;
import com.rbys.roomzy.model.PhongTro;
import com.rbys.roomzy.model.PhongTroDichVu;
import com.rbys.roomzy.data.DichVuDataSource;
import com.rbys.roomzy.data.HopDongDataSource;
import com.rbys.roomzy.data.PhongTroDataSource;
import com.rbys.roomzy.data.PhongTroDichVuDataSource;
import com.rbys.roomzy.util.AppFormatUtils;
import com.rbys.roomzy.util.SessionManager;

import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AlertDialog;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.button.MaterialButton;
import com.google.android.material.card.MaterialCardView;

import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class ChiTietPhongActivity extends BaseActivity {

    private TextView tvHeaderRoom, tvRoomNumber, tvRoomStatus, tvRoomPrice;
    private TextView tvRoomArea, tvRoomCapacity, tvRoomNote;
    private TextView tvTenantName, tvContractPeriod;
    private MaterialCardView cardContractInfo;
    private MaterialButton btnCreateContract, btnDeleteRoom;
    private ImageButton btnBack, btnEditRoom;

    private LinearLayout layoutRoomServicesList;
    private TextView tvEmptyRoomServices, btnConfigRoomServices;

    private PhongTroDataSource phongTroDataSource;
    private HopDongDataSource hopDongDataSource;
    private DichVuDataSource dichVuDataSource;
    private PhongTroDichVuDataSource phongTroDichVuDataSource;
    private SessionManager sessionManager;
    private int managerId;
    private int roomId;
    private PhongTro currentRoom;
    private final DecimalFormat formatter = new DecimalFormat("#,###");

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_chi_tiet_phong);

        sessionManager = new SessionManager(this);
        managerId = sessionManager.getUserId();
        phongTroDataSource = new PhongTroDataSource(this);
        hopDongDataSource = new HopDongDataSource(this);
        dichVuDataSource = new DichVuDataSource(this);
        phongTroDichVuDataSource = new PhongTroDichVuDataSource(this);

        Bundle bundle = getIntent().getExtras();
        if (bundle != null) {
            roomId = bundle.getInt("room_id", -1);
            if (bundle.containsKey("room")) {
                currentRoom = (PhongTro) bundle.getSerializable("room");
            }
        } else {
            roomId = getIntent().getIntExtra("room_id", -1);
        }

        initViews();
        setupListeners();
    }

    @Override
    protected void onResume() {
        super.onResume();
        loadRoomData();
        loadRoomServices();
    }

    private void initViews() {
        tvHeaderRoom = findViewById(R.id.tvHeaderRoom);
        tvRoomNumber = findViewById(R.id.tvRoomNumber);
        tvRoomStatus = findViewById(R.id.tvRoomStatus);
        tvRoomPrice = findViewById(R.id.tvRoomPrice);
        tvRoomArea = findViewById(R.id.tvRoomArea);
        tvRoomCapacity = findViewById(R.id.tvRoomCapacity);
        tvRoomNote = findViewById(R.id.tvRoomNote);
        tvTenantName = findViewById(R.id.tvTenantName);
        tvContractPeriod = findViewById(R.id.tvContractPeriod);
        cardContractInfo = findViewById(R.id.cardContractInfo);
        btnCreateContract = findViewById(R.id.btnCreateContract);
        btnDeleteRoom = findViewById(R.id.btnDeleteRoom);
        btnBack = findViewById(R.id.btnBack);
        btnEditRoom = findViewById(R.id.btnEditRoom);

        layoutRoomServicesList = findViewById(R.id.layoutRoomServicesList);
        tvEmptyRoomServices = findViewById(R.id.tvEmptyRoomServices);
        btnConfigRoomServices = findViewById(R.id.btnConfigRoomServices);
    }

    private void loadRoomData() {
        currentRoom = phongTroDataSource.layTheoId(roomId, managerId);
        if (currentRoom == null) {
            Toast.makeText(this, "Không tìm thấy thông tin phòng!", Toast.LENGTH_SHORT).show();
            finish();
            return;
        }

        tvHeaderRoom.setText("Phòng " + currentRoom.getSoPhong());
        tvRoomNumber.setText(currentRoom.getSoPhong());
        tvRoomPrice.setText(AppFormatUtils.formatCurrency(currentRoom.getGiaThueGoc()) + "/tháng");
        tvRoomArea.setText(currentRoom.getDienTich() > 0 ? currentRoom.getDienTich() + " m²" : "Chưa cập nhật");
        tvRoomCapacity.setText(currentRoom.getSucChuaToiDa() + " người");
        tvRoomNote.setText(currentRoom.getGhiChu() != null && !currentRoom.getGhiChu().isEmpty() ? currentRoom.getGhiChu() : "Không có");

        String status = currentRoom.getTrangThai();
        if ("TRONG".equals(status)) {
            tvRoomStatus.setText("TRỐNG");
            tvRoomStatus.setTextColor(ContextCompat.getColor(this, R.color.status_green_text));
            tvRoomStatus.setBackgroundResource(R.drawable.bg_status_green);
            cardContractInfo.setVisibility(View.GONE);
            btnCreateContract.setVisibility(View.VISIBLE);
        } else if ("DANG_THUE".equals(status)) {
            tvRoomStatus.setText("ĐANG THUÊ");
            tvRoomStatus.setTextColor(ContextCompat.getColor(this, R.color.status_blue_text));
            tvRoomStatus.setBackgroundResource(R.drawable.bg_status_blue);
            cardContractInfo.setVisibility(View.VISIBLE);
            btnCreateContract.setVisibility(View.GONE);
            loadActiveContract();
        } else {
            tvRoomStatus.setText("SỬA CHỮA");
            tvRoomStatus.setTextColor(ContextCompat.getColor(this, R.color.status_orange_text));
            tvRoomStatus.setBackgroundResource(R.drawable.bg_status_orange);
            cardContractInfo.setVisibility(View.GONE);
            btnCreateContract.setVisibility(View.GONE);
        }
    }

    private void loadActiveContract() {
        List<HopDong> contracts = hopDongDataSource.layTatCaTheoQuanLy(managerId);
        for (HopDong hd : contracts) {
            if (hd.getIdPhong() == roomId && "HIEU_LUC".equals(hd.getTrangThai())) {
                tvTenantName.setText("Khách thuê: " + (hd.getTenKhachThue() != null ? hd.getTenKhachThue() : "--"));
                tvContractPeriod.setText("Thời hạn: " + AppFormatUtils.formatDateRange(hd.getNgayBatDau(), hd.getNgayKetThuc()));
                return;
            }
        }
        tvTenantName.setText("Khách thuê: Đang cập nhật");
    }

    private void loadRoomServices() {
        if (layoutRoomServicesList == null) return;
        layoutRoomServicesList.removeAllViews();

        List<PhongTroDichVu> serviceList = phongTroDichVuDataSource.layTheoPhong(roomId);
        if (serviceList == null || serviceList.isEmpty()) {
            if (tvEmptyRoomServices != null) tvEmptyRoomServices.setVisibility(View.VISIBLE);
            layoutRoomServicesList.setVisibility(View.GONE);
            return;
        }

        if (tvEmptyRoomServices != null) tvEmptyRoomServices.setVisibility(View.GONE);
        layoutRoomServicesList.setVisibility(View.VISIBLE);

        LayoutInflater inflater = LayoutInflater.from(this);
        for (PhongTroDichVu ptdv : serviceList) {
            View itemView = inflater.inflate(R.layout.item_phong_dich_vu_detail, layoutRoomServicesList, false);

            ImageView ivIcon = itemView.findViewById(R.id.ivServiceIcon);
            TextView tvName = itemView.findViewById(R.id.tvDetailServiceName);
            TextView tvPrice = itemView.findViewById(R.id.tvDetailServicePrice);
            TextView tvQuantity = itemView.findViewById(R.id.tvDetailQuantity);

            tvName.setText(ptdv.getTenDichVu());
            String priceStr = AppFormatUtils.formatCurrency(ptdv.getDonGia()) + " / " + ptdv.getDonViTinh();
            if (ptdv.getLaDichVuDongHo() == 1) {
                priceStr += " (Theo đồng hồ)";
            }
            tvPrice.setText(priceStr);

            if (ptdv.getLaDichVuDongHo() == 1) {
                tvQuantity.setText("Đồng hồ");
            } else {
                tvQuantity.setText("SL: " + (ptdv.getSoLuong() == (long) ptdv.getSoLuong() ? (long) ptdv.getSoLuong() : ptdv.getSoLuong()));
            }

            String serviceNameLower = ptdv.getTenDichVu() != null ? ptdv.getTenDichVu().toLowerCase() : "";
            if (serviceNameLower.contains("điện") || serviceNameLower.contains("dien")) {
                ivIcon.setImageResource(R.drawable.ic_flash);
            } else if (serviceNameLower.contains("nước") || serviceNameLower.contains("nuoc")) {
                ivIcon.setImageResource(R.drawable.ic_water);
            } else if (serviceNameLower.contains("wifi") || serviceNameLower.contains("internet")) {
                ivIcon.setImageResource(R.drawable.ic_wifi);
            } else if (serviceNameLower.contains("xe")) {
                ivIcon.setImageResource(R.drawable.ic_parking);
            } else if (serviceNameLower.contains("giặt") || serviceNameLower.contains("giat")) {
                ivIcon.setImageResource(R.drawable.ic_laundry);
            } else {
                ivIcon.setImageResource(R.drawable.ic_services);
            }

            layoutRoomServicesList.addView(itemView);
        }
    }

    private void setupListeners() {
        btnBack.setOnClickListener(v -> finish());
        btnEditRoom.setOnClickListener(v -> {
            if (currentRoom == null) return;
            Intent intent = new Intent(this, ThemSuaPhongActivity.class);
            Bundle bundle = new Bundle();
            bundle.putInt("room_id", roomId);
            bundle.putSerializable("room", currentRoom);
            intent.putExtras(bundle);
            startActivity(intent);
        });

        btnCreateContract.setOnClickListener(v -> {
            if (currentRoom == null) return;
            Intent intent = new Intent(this, LapHopDongActivity.class);
            Bundle bundle = new Bundle();
            bundle.putInt("room_id", roomId);
            bundle.putSerializable("room", currentRoom);
            intent.putExtras(bundle);
            startActivity(intent);
        });

        btnDeleteRoom.setOnClickListener(v -> handleDeleteRoom());

        if (btnConfigRoomServices != null) {
            btnConfigRoomServices.setOnClickListener(v -> showConfigServicesDialog());
        }
    }

    private void showConfigServicesDialog() {
        if (isFinishing() || isDestroyed()) return;
        View dialogView = LayoutInflater.from(this).inflate(R.layout.dialog_chon_dich_vu_cho_phong, null);

        TextView tvTitle = dialogView.findViewById(R.id.tvRoomDialogTitle);
        TextView tvSelectedCount = dialogView.findViewById(R.id.tvSelectedServiceCount);
        TextView btnSelectAll = dialogView.findViewById(R.id.btnSelectAllServices);
        TextView btnDeselectAll = dialogView.findViewById(R.id.btnDeselectAllServices);
        RecyclerView rvServices = dialogView.findViewById(R.id.rvServicesSelection);
        TextView tvEmptyServices = dialogView.findViewById(R.id.tvEmptyServices);

        if (currentRoom != null) {
            tvTitle.setText("Dịch vụ cho Phòng " + currentRoom.getSoPhong());
        }

        List<DichVu> rawServices = dichVuDataSource.layTatCa(managerId);
        final List<DichVu> allServices = rawServices != null ? rawServices : new ArrayList<>();

        List<PhongTroDichVu> currentList = phongTroDichVuDataSource.layTheoPhong(roomId);
        Map<Integer, Double> serviceQuantityMap = new HashMap<>();
        Set<Integer> selectedServiceIds = new HashSet<>();

        for (PhongTroDichVu ptdv : currentList) {
            selectedServiceIds.add(ptdv.getIdDichVu());
            serviceQuantityMap.put(ptdv.getIdDichVu(), ptdv.getSoLuong() > 0 ? ptdv.getSoLuong() : 1.0);
        }

        Runnable updateCountDisplay = () -> {
            if (tvSelectedCount != null) {
                tvSelectedCount.setText("Đã chọn: " + selectedServiceIds.size() + "/" + allServices.size() + " dịch vụ");
            }
        };
        updateCountDisplay.run();

        if (allServices.isEmpty()) {
            tvEmptyServices.setVisibility(View.VISIBLE);
            rvServices.setVisibility(View.GONE);
        } else {
            tvEmptyServices.setVisibility(View.GONE);
            rvServices.setVisibility(View.VISIBLE);
        }

        ServiceSelectionAdapter adapter = new ServiceSelectionAdapter(allServices, selectedServiceIds, serviceQuantityMap, updateCountDisplay);
        rvServices.setLayoutManager(new LinearLayoutManager(this));
        rvServices.setAdapter(adapter);

        btnSelectAll.setOnClickListener(v -> {
            for (DichVu dv : allServices) {
                selectedServiceIds.add(dv.getId());
                if (!serviceQuantityMap.containsKey(dv.getId())) {
                    serviceQuantityMap.put(dv.getId(), 1.0);
                }
            }
            adapter.notifyDataSetChanged();
            updateCountDisplay.run();
        });

        btnDeselectAll.setOnClickListener(v -> {
            selectedServiceIds.clear();
            adapter.notifyDataSetChanged();
            updateCountDisplay.run();
        });

        new AlertDialog.Builder(this)
                .setView(dialogView)
                .setPositiveButton("Lưu dịch vụ", (d, which) -> {
                    List<PhongTroDichVu> toSave = new ArrayList<>();
                    for (Integer dvId : selectedServiceIds) {
                        double qty = serviceQuantityMap.containsKey(dvId) ? serviceQuantityMap.get(dvId) : 1.0;
                        toSave.add(new PhongTroDichVu(roomId, dvId, qty, null));
                    }
                    phongTroDichVuDataSource.capNhatApDungChoPhong(roomId, toSave);
                    Toast.makeText(this, "Đã cập nhật dịch vụ áp dụng cho phòng!", Toast.LENGTH_SHORT).show();
                    loadRoomServices();
                })
                .setNegativeButton("Hủy", null)
                .show();
    }

    private void handleDeleteRoom() {
        if (isFinishing() || isDestroyed()) return;
        if (currentRoom == null) return;

        if (phongTroDataSource.coHopDongHieuLuc(roomId)) {
            new AlertDialog.Builder(this)
                    .setTitle("Không thể xóa phòng")
                    .setMessage("Phòng này đang có hợp đồng thuê hiệu lực. Bạn phải thanh lý hợp đồng trước khi xóa phòng!")
                    .setPositiveButton("Đã hiểu", null)
                    .show();
            return;
        }

        new AlertDialog.Builder(this)
                .setTitle("Xác nhận xóa phòng")
                .setMessage("Bạn có chắc chắn muốn xóa phòng " + currentRoom.getSoPhong() + "?")
                .setPositiveButton("Xóa", (dialog, which) -> {
                    boolean ok = phongTroDataSource.xoa(roomId, managerId);
                    if (ok) {
                        phongTroDichVuDataSource.xoaTheoPhong(roomId);
                        Toast.makeText(this, "Đã xóa phòng thành công!", Toast.LENGTH_SHORT).show();
                        finish();
                    } else {
                        Toast.makeText(this, "Không thể xóa phòng do có dữ liệu liên quan!", Toast.LENGTH_SHORT).show();
                    }
                })
                .setNegativeButton("Hủy", null)
                .show();
    }

    private static class ServiceSelectionAdapter extends RecyclerView.Adapter<ServiceSelectionAdapter.ServiceViewHolder> {
        private final List<DichVu> serviceList;
        private final Set<Integer> selectedIds;
        private final Map<Integer, Double> quantityMap;
        private final Runnable onSelectionChanged;

        ServiceSelectionAdapter(List<DichVu> serviceList, Set<Integer> selectedIds,
                                Map<Integer, Double> quantityMap, Runnable onSelectionChanged) {
            this.serviceList = serviceList;
            this.selectedIds = selectedIds;
            this.quantityMap = quantityMap;
            this.onSelectionChanged = onSelectionChanged;
        }

        @NonNull
        @Override
        public ServiceViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
            View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_dich_vu_checkbox, parent, false);
            return new ServiceViewHolder(view);
        }

        @Override
        public void onBindViewHolder(@NonNull ServiceViewHolder holder, int position) {
            DichVu dv = serviceList.get(position);
            holder.tvServiceName.setText(dv.getTenDichVu());
            String price = AppFormatUtils.formatCurrency(dv.getDonGia()) + " / " + dv.getDonViTinh();
            if (dv.getLaDichVuDongHo() == 1) {
                price += " (Theo đồng hồ)";
                holder.layoutQuantity.setVisibility(View.GONE);
            } else {
                holder.layoutQuantity.setVisibility(View.VISIBLE);
            }
            holder.tvServicePrice.setText(price);

            double qty = quantityMap.containsKey(dv.getId()) ? quantityMap.get(dv.getId()) : 1.0;
            holder.etQuantity.setText(String.valueOf(qty == (long) qty ? (long) qty : qty));

            holder.cbSelectService.setOnCheckedChangeListener(null);
            holder.cbSelectService.setChecked(selectedIds.contains(dv.getId()));

            View.OnClickListener toggle = v -> {
                if (selectedIds.contains(dv.getId())) {
                    selectedIds.remove(dv.getId());
                    holder.cbSelectService.setChecked(false);
                } else {
                    selectedIds.add(dv.getId());
                    holder.cbSelectService.setChecked(true);
                }
                if (onSelectionChanged != null) onSelectionChanged.run();
            };

            holder.itemView.setOnClickListener(toggle);
            holder.cbSelectService.setOnClickListener(v -> {
                if (holder.cbSelectService.isChecked()) {
                    selectedIds.add(dv.getId());
                } else {
                    selectedIds.remove(dv.getId());
                }
                if (onSelectionChanged != null) onSelectionChanged.run();
            });

            holder.etQuantity.addTextChangedListener(new TextWatcher() {
                @Override
                public void beforeTextChanged(CharSequence s, int start, int count, int after) {}

                @Override
                public void onTextChanged(CharSequence s, int start, int before, int count) {}

                @Override
                public void afterTextChanged(Editable s) {
                    try {
                        double parsed = Double.parseDouble(s.toString());
                        if (parsed > 0) {
                            quantityMap.put(dv.getId(), parsed);
                        }
                    } catch (Exception ignored) {}
                }
            });
        }

        @Override
        public int getItemCount() {
            return serviceList == null ? 0 : serviceList.size();
        }

        static class ServiceViewHolder extends RecyclerView.ViewHolder {
            CheckBox cbSelectService;
            TextView tvServiceName, tvServicePrice;
            LinearLayout layoutQuantity;
            EditText etQuantity;

            ServiceViewHolder(View v) {
                super(v);
                cbSelectService = v.findViewById(R.id.cbSelectService);
                tvServiceName = v.findViewById(R.id.tvServiceName);
                tvServicePrice = v.findViewById(R.id.tvServicePrice);
                layoutQuantity = v.findViewById(R.id.layoutQuantity);
                etQuantity = v.findViewById(R.id.etQuantity);
            }
        }
    }
}
