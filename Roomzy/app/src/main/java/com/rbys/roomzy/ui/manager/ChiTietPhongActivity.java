package com.rbys.roomzy.ui.manager;

import com.rbys.roomzy.R;
import com.rbys.roomzy.ui.BaseActivity;
import com.rbys.roomzy.model.*;
import com.rbys.roomzy.data.*;
import com.rbys.roomzy.util.AppFormatUtils;
import com.rbys.roomzy.util.SessionManager;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageButton;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AlertDialog;
import androidx.core.content.ContextCompat;

import com.google.android.material.button.MaterialButton;
import com.google.android.material.card.MaterialCardView;

import java.text.DecimalFormat;
import java.util.List;

public class ChiTietPhongActivity extends BaseActivity {

    private TextView tvHeaderRoom, tvRoomNumber, tvRoomStatus, tvRoomPrice;
    private TextView tvRoomArea, tvRoomCapacity, tvRoomNote;
    private TextView tvTenantName, tvContractPeriod;
    private MaterialCardView cardContractInfo;
    private MaterialButton btnCreateContract, btnDeleteRoom;
    private ImageButton btnBack, btnEditRoom;

    private PhongTroDataSource phongTroDataSource;
    private HopDongDataSource hopDongDataSource;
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
                        Toast.makeText(this, "Đã xóa phòng thành công!", Toast.LENGTH_SHORT).show();
                        finish();
                    } else {
                        Toast.makeText(this, "Không thể xóa phòng do có dữ liệu liên quan!", Toast.LENGTH_SHORT).show();
                    }
                })
                .setNegativeButton("Hủy", null)
                .show();
    }
}
