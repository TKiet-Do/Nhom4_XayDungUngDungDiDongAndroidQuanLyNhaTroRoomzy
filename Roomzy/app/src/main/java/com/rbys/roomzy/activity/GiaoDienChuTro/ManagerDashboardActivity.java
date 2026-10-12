package com.rbys.roomzy.activity.GiaoDienChuTro;
import com.rbys.roomzy.activity.HoSoCaNhanActivity;

import android.content.Intent;
import android.os.Bundle;
import android.widget.ImageButton;
import android.widget.TextView;

import com.rbys.roomzy.activity.BaseActivity;

import com.google.android.material.card.MaterialCardView;
import com.rbys.roomzy.R;
import com.rbys.roomzy.dao.HoaDonDAO;
import com.rbys.roomzy.dao.PhanHoiDAO;
import com.rbys.roomzy.dao.PhongTroDAO;
import com.rbys.roomzy.utils.SessionManager;

public class ManagerDashboardActivity extends BaseActivity {

    private TextView tvWelcomeManager, tvTotalRooms, tvRentedRooms, tvEmptyRooms;
    private TextView tvUnpaidInvoices, tvPendingFeedbacks;
    private MaterialCardView cardMenuRooms, cardMenuTenants, cardMenuContracts;
    private MaterialCardView cardMenuMeters, cardMenuInvoices, cardMenuFeedback, cardMenuReports;
    private MaterialCardView cardUnpaidInvoicesAlert, cardPendingFeedbacksAlert;
    private ImageButton btnProfile;

    private SessionManager sessionManager;
    private PhongTroDAO phongTroDAO;
    private HoaDonDAO hoaDonDAO;
    private PhanHoiDAO phanHoiDAO;
    private int managerId;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_manager_dashboard);

        sessionManager = new SessionManager(this);
        managerId = sessionManager.getUserId();

        phongTroDAO = new PhongTroDAO(this);
        hoaDonDAO = new HoaDonDAO(this);
        phanHoiDAO = new PhanHoiDAO(this);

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

        cardUnpaidInvoicesAlert = findViewById(R.id.cardUnpaidInvoicesAlert);
        cardPendingFeedbacksAlert = findViewById(R.id.cardPendingFeedbacksAlert);
        btnProfile = findViewById(R.id.btnProfile);

        tvWelcomeManager.setText("Xin chào, " + sessionManager.getFullName());
    }

    private void loadDashboardStats() {
        int total = phongTroDAO.demTongPhong(managerId);
        int rented = phongTroDAO.demPhongTheoTrangThai(managerId, "DANG_THUE");
        int empty = phongTroDAO.demPhongTheoTrangThai(managerId, "TRONG");
        int unpaidInvoices = hoaDonDAO.demHoaDonChuaThu(managerId);
        int pendingFeedbacks = phanHoiDAO.demChoXuLy(managerId);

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
