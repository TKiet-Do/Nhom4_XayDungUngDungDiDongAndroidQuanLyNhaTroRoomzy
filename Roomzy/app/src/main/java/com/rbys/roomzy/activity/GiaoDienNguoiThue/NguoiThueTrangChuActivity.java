package com.rbys.roomzy.activity.GiaoDienNguoiThue;
import com.rbys.roomzy.activity.HoSoCaNhanActivity;
import com.rbys.roomzy.activity.GiaoDienChuTro.ChiTietHoaDonActivity;


import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageButton;
import android.widget.TextView;

import com.rbys.roomzy.activity.BaseActivity;

import com.google.android.material.button.MaterialButton;
import com.google.android.material.card.MaterialCardView;
import com.rbys.roomzy.R;
import com.rbys.roomzy.dao.HoaDonDAO;
import com.rbys.roomzy.dao.HopDongDAO;
import com.rbys.roomzy.dao.KhachThueDAO;
import com.rbys.roomzy.model.HoaDon;
import com.rbys.roomzy.model.HopDong;
import com.rbys.roomzy.model.KhachThue;
import com.rbys.roomzy.utils.SessionManager;

import java.text.DecimalFormat;
import java.util.List;

public class NguoiThueTrangChuActivity extends BaseActivity {

    private TextView tvWelcomeTenant, tvRoomInfo;
    private MaterialCardView cardLatestInvoice, cardMenuTenantContract, cardMenuTenantInvoices, cardMenuSendFeedback;
    private TextView tvLatestInvoiceStatus, tvLatestInvoiceMonth, tvLatestInvoiceTotal, tvLatestInvoiceDetail;
    private MaterialButton btnViewInvoiceDetail;
    private ImageButton btnProfile;

    private SessionManager sessionManager;
    private KhachThueDAO khachThueDAO;
    private HopDongDAO hopDongDAO;
    private HoaDonDAO hoaDonDAO;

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
        khachThueDAO = new KhachThueDAO(this);
        hopDongDAO = new HopDongDAO(this);
        hoaDonDAO = new HoaDonDAO(this);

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
        currentTenant = khachThueDAO.layTheoIdTaiKhoan(userId);
        if (currentTenant != null) {
            activeContract = hopDongDAO.layTheoKhachThue(currentTenant.getId());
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
        List<HoaDon> invoices = hoaDonDAO.layTheoHopDong(contractId);
        if (!invoices.isEmpty()) {
            latestInvoice = invoices.get(0);
            cardLatestInvoice.setVisibility(View.VISIBLE);
            tvLatestInvoiceMonth.setText("Kỳ cước: Tháng " + latestInvoice.getThangNam());
            tvLatestInvoiceTotal.setText(formatter.format(latestInvoice.getTongTien()) + " đ");

            double elecUsage = latestInvoice.getChiSoDienMoi() - latestInvoice.getChiSoDienCu();
            double waterUsage = latestInvoice.getChiSoNuocMoi() - latestInvoice.getChiSoNuocCu();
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
