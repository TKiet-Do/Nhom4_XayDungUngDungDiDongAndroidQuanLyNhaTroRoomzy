package com.rbys.roomzy.ui.manager;

import com.rbys.roomzy.R;
import com.rbys.roomzy.ui.BaseActivity;
import com.rbys.roomzy.model.*;
import com.rbys.roomzy.data.*;
import com.rbys.roomzy.adapter.*;
import com.rbys.roomzy.util.SessionManager;
import com.rbys.roomzy.ui.auth.HoSoCaNhanActivity;
import com.rbys.roomzy.ui.auth.DangNhapActivity;


import android.content.Intent;
import android.os.Bundle;
import android.widget.ImageButton;
import android.widget.TextView;

import com.google.android.material.card.MaterialCardView;

public class ManagerDashboardActivity extends BaseActivity {

    private TextView tvWelcomeManager, tvTotalRooms, tvRentedRooms, tvEmptyRooms;
    private TextView tvUnpaidInvoices, tvPendingFeedbacks;
    private MaterialCardView cardMenuRooms, cardMenuTenants, cardMenuContracts;
    private MaterialCardView cardMenuMeters, cardMenuInvoices, cardMenuFeedback, cardMenuReports, cardMenuServices, cardMenuTenantAccounts;
    private MaterialCardView cardUnpaidInvoicesAlert, cardPendingFeedbacksAlert;
    private ImageButton btnProfile;

    private SessionManager sessionManager;
    private PhongTroDataSource phongTroDataSource;
    private HoaDonDataSource hoaDonDataSource;
    private PhanHoiDataSource phanHoiDataSource;
    private int managerId;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_manager_dashboard);

        sessionManager = new SessionManager(this);
        managerId = sessionManager.getUserId();

        phongTroDataSource = new PhongTroDataSource(this);
        hoaDonDataSource = new HoaDonDataSource(this);
        phanHoiDataSource = new PhanHoiDataSource(this);

        initViews();
        setupListeners();
    }

    @Override
    protected void onResume() {
        super.onResume();
        loadDashboardStats();
    }

    private void initViews() {
        tvWelcomeManager = findViewById(R.id.tvWelcomeManager);
        tvTotalRooms = findViewById(R.id.tvTotalRooms);
        tvRentedRooms = findViewById(R.id.tvRentedRooms);
        tvEmptyRooms = findViewById(R.id.tvEmptyRooms);
        tvUnpaidInvoices = findViewById(R.id.tvUnpaidInvoices);
        tvPendingFeedbacks = findViewById(R.id.tvPendingFeedbacks);

        cardMenuRooms = findViewById(R.id.cardMenuRooms);
        cardMenuTenants = findViewById(R.id.cardMenuTenants);
        cardMenuContracts = findViewById(R.id.cardMenuContracts);
        cardMenuMeters = findViewById(R.id.cardMenuMeters);
        cardMenuInvoices = findViewById(R.id.cardMenuInvoices);
        cardMenuFeedback = findViewById(R.id.cardMenuFeedback);
        cardMenuReports = findViewById(R.id.cardMenuReports);
        cardMenuServices = findViewById(R.id.cardMenuServices);
        cardMenuTenantAccounts = findViewById(R.id.cardMenuTenantAccounts);

        cardUnpaidInvoicesAlert = findViewById(R.id.cardUnpaidInvoicesAlert);
        cardPendingFeedbacksAlert = findViewById(R.id.cardPendingFeedbacksAlert);
        btnProfile = findViewById(R.id.btnProfile);

        tvWelcomeManager.setText("Xin chào, " + sessionManager.getFullName());
    }

    private void loadDashboardStats() {
        int total = phongTroDataSource.demTongPhong(managerId);
        int rented = phongTroDataSource.demPhongTheoTrangThai(managerId, "DANG_THUE");
        int empty = phongTroDataSource.demPhongTheoTrangThai(managerId, "TRONG");
        int unpaidInvoices = hoaDonDataSource.demHoaDonChuaThu(managerId);
        int pendingFeedbacks = phanHoiDataSource.demChoXuLy(managerId);

        tvTotalRooms.setText(String.valueOf(total));
        tvRentedRooms.setText(String.valueOf(rented));
        tvEmptyRooms.setText(String.valueOf(empty));
        tvUnpaidInvoices.setText(unpaidInvoices + " hóa đơn");
        tvPendingFeedbacks.setText(pendingFeedbacks + " phản ánh");
    }

    private void setupListeners() {
        btnProfile.setOnClickListener(v -> {
            Intent intent = new Intent(this, HoSoCaNhanActivity.class);
            startActivity(intent);
        });

        cardMenuRooms.setOnClickListener(v -> {
            Intent intent = new Intent(this, DanhSachPhongActivity.class);
            startActivity(intent);
        });

        cardMenuTenants.setOnClickListener(v -> {
            Intent intent = new Intent(this, DanhSachKhachThueActivity.class);
            startActivity(intent);
        });

        cardMenuContracts.setOnClickListener(v -> {
            Intent intent = new Intent(this, DanhSachHopDongActivity.class);
            startActivity(intent);
        });

        cardMenuMeters.setOnClickListener(v -> {
            Intent intent = new Intent(this, GhiChiSoDienNuocActivity.class);
            startActivity(intent);
        });

        cardMenuInvoices.setOnClickListener(v -> {
            Intent intent = new Intent(this, DanhSachHoaDonActivity.class);
            startActivity(intent);
        });

        cardUnpaidInvoicesAlert.setOnClickListener(v -> {
            Intent intent = new Intent(this, DanhSachHoaDonActivity.class);
            startActivity(intent);
        });

        cardMenuFeedback.setOnClickListener(v -> {
            Intent intent = new Intent(this, XuLyPhanHoiActivity.class);
            startActivity(intent);
        });

        cardPendingFeedbacksAlert.setOnClickListener(v -> {
            Intent intent = new Intent(this, XuLyPhanHoiActivity.class);
            startActivity(intent);
        });

        cardMenuReports.setOnClickListener(v -> {
            Intent intent = new Intent(this, ThongKeBaoCaoActivity.class);
            startActivity(intent);
        });
    }
}
