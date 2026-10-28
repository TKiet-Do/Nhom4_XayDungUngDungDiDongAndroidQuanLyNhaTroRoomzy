package com.rbys.roomzy.ui.tenant;

import com.rbys.roomzy.R;
import com.rbys.roomzy.ui.BaseActivity;
import com.rbys.roomzy.model.*;
import com.rbys.roomzy.data.*;
import com.rbys.roomzy.adapter.*;
import com.rbys.roomzy.util.SessionManager;
import com.rbys.roomzy.ui.auth.HoSoCaNhanActivity;
import com.rbys.roomzy.ui.auth.DangNhapActivity;
import com.rbys.roomzy.ui.manager.ChiTietHoaDonActivity;


import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageButton;
import android.widget.TextView;

import com.google.android.material.button.MaterialButton;
import com.google.android.material.card.MaterialCardView;

import java.text.DecimalFormat;
import java.util.List;

public class NguoiThueTrangChuActivity extends BaseActivity {

    private TextView tvWelcomeTenant, tvRoomInfo;
    private MaterialCardView cardLatestInvoice, cardMenuTenantContract, cardMenuTenantInvoices, cardMenuSendFeedback;
    private TextView tvLatestInvoiceStatus, tvLatestInvoiceMonth, tvLatestInvoiceTotal, tvLatestInvoiceDetail;
    private MaterialButton btnViewInvoiceDetail;
    private ImageButton btnProfile;

    private SessionManager sessionManager;
    private KhachThueDataSource khachThueDataSource;
    private HopDongDataSource hopDongDataSource;
    private HoaDonDataSource hoaDonDataSource;

    private int userId;
    private KhachThue currentTenant;
    private HopDong activeContract;
    private HoaDon latestInvoice;
    private final DecimalFormat formatter = new DecimalFormat("#,###");

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_nguoi_thue_trang_chu);

        sessionManager = new SessionManager(this);
        userId = sessionManager.getUserId();
        khachThueDataSource = new KhachThueDataSource(this);
        hopDongDataSource = new HopDongDataSource(this);
        hoaDonDataSource = new HoaDonDataSource(this);

        initViews();
        setupListeners();
    }

    @Override
    protected void onResume() {
        super.onResume();
        loadTenantData();
    }

    private void initViews() {
        tvWelcomeTenant = findViewById(R.id.tvWelcomeTenant);
        tvRoomInfo = findViewById(R.id.tvRoomInfo);
        cardLatestInvoice = findViewById(R.id.cardLatestInvoice);
        cardMenuTenantContract = findViewById(R.id.cardMenuTenantContract);
        cardMenuTenantInvoices = findViewById(R.id.cardMenuTenantInvoices);
        cardMenuSendFeedback = findViewById(R.id.cardMenuSendFeedback);
        tvLatestInvoiceStatus = findViewById(R.id.tvLatestInvoiceStatus);
        tvLatestInvoiceMonth = findViewById(R.id.tvLatestInvoiceMonth);
        tvLatestInvoiceTotal = findViewById(R.id.tvLatestInvoiceTotal);
        tvLatestInvoiceDetail = findViewById(R.id.tvLatestInvoiceDetail);
        btnViewInvoiceDetail = findViewById(R.id.btnViewInvoiceDetail);
        btnProfile = findViewById(R.id.btnProfile);

        tvWelcomeTenant.setText("Xin chào, " + sessionManager.getFullName());
    }

    private void loadTenantData() {
        currentTenant = khachThueDataSource.layTheoIdTaiKhoan(userId);
        if (currentTenant != null) {
            activeContract = hopDongDataSource.layTheoKhachThue(currentTenant.getId());
            if (activeContract != null) {
                tvRoomInfo.setText("Phòng đang cư trú: " + activeContract.getTenPhong());
                loadLatestInvoice(activeContract.getId());
            } else {
                tvRoomInfo.setText("Hiện chưa có hợp đồng thuê phòng hiệu lực");
                cardLatestInvoice.setVisibility(View.GONE);
            }
        } else {
            tvRoomInfo.setText("Hồ sơ khách thuê đang cập nhật");
            cardLatestInvoice.setVisibility(View.GONE);
        }
    }

    private void loadLatestInvoice(int contractId) {
        List<HoaDon> invoices = hoaDonDataSource.layTheoHopDong(contractId);
        if (!invoices.isEmpty()) {
            latestInvoice = invoices.get(0);
            cardLatestInvoice.setVisibility(View.VISIBLE);
            tvLatestInvoiceMonth.setText("Kỳ cước: Tháng " + latestInvoice.getThangNam());
            tvLatestInvoiceTotal.setText(formatter.format(latestInvoice.getTongTien()) + " đ");

            double elecUsage = 0;
            double waterUsage = 0;
            List<ChiTietHoaDon> details = hoaDonDataSource.layChiTiet(latestInvoice.getId());
            for (ChiTietHoaDon ct : details) {
                if (ct.getDonViTinh() != null && ct.getDonViTinh().equalsIgnoreCase("kWh")) {
                    elecUsage = ct.getSoLuong();
                } else if (ct.getDonViTinh() != null && ct.getDonViTinh().toLowerCase().contains("khối")) {
                    waterUsage = ct.getSoLuong();
                }
            }
            tvLatestInvoiceDetail.setText("Điện: " + (long) elecUsage + " kWh • Nước: " + (long) waterUsage + " m³");

            if ("DA_THU".equals(latestInvoice.getTrangThaiThanhToan())) {
                tvLatestInvoiceStatus.setText("ĐÃ THANH TOÁN");
                tvLatestInvoiceStatus.setBackgroundResource(R.drawable.bg_status_green);
            } else {
                tvLatestInvoiceStatus.setText("CHƯA THANH TOÁN");
                tvLatestInvoiceStatus.setBackgroundResource(R.drawable.bg_status_orange);
            }
        } else {
            cardLatestInvoice.setVisibility(View.GONE);
        }
    }

    private void setupListeners() {
        btnProfile.setOnClickListener(v -> {
            Intent intent = new Intent(this, HoSoCaNhanActivity.class);
            startActivity(intent);
        });

        btnViewInvoiceDetail.setOnClickListener(v -> {
            if (latestInvoice != null) {
                Intent intent = new Intent(this, ChiTietHoaDonActivity.class);
                intent.putExtra("invoice_id", latestInvoice.getId());
                startActivity(intent);
            }
        });

        cardMenuTenantContract.setOnClickListener(v -> {
            Intent intent = new Intent(this, NguoiThueHopDongActivity.class);
            if (activeContract != null) {
                intent.putExtra("contract_id", activeContract.getId());
            }
            startActivity(intent);
        });

        cardMenuTenantInvoices.setOnClickListener(v -> {
            Intent intent = new Intent(this, NguoiThueHoaDonActivity.class);
            if (activeContract != null) {
                intent.putExtra("contract_id", activeContract.getId());
            }
            startActivity(intent);
        });

        cardMenuSendFeedback.setOnClickListener(v -> {
            Intent intent = new Intent(this, GuiPhanHoiActivity.class);
            if (activeContract != null && currentTenant != null) {
                intent.putExtra("room_id", activeContract.getIdPhong());
                intent.putExtra("tenant_id", currentTenant.getId());
            }
            startActivity(intent);
        });
    }
}
