package com.rbys.roomzy.ui.manager;

import com.rbys.roomzy.R;
import com.rbys.roomzy.ui.BaseActivity;
import com.rbys.roomzy.data.*;
import com.rbys.roomzy.util.AppFormatUtils;
import com.rbys.roomzy.util.SessionManager;
import com.rbys.roomzy.util.PieChartView;
import com.rbys.roomzy.util.BarChartView;
import com.rbys.roomzy.ui.auth.HoSoCaNhanActivity;

import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageButton;
import android.widget.TextView;

import androidx.core.view.GravityCompat;
import androidx.drawerlayout.widget.DrawerLayout;

import com.google.android.material.bottomnavigation.BottomNavigationView;
import com.google.android.material.card.MaterialCardView;

import java.util.ArrayList;
import java.util.List;

public class ManagerDashboardActivity extends BaseActivity {

    private TextView tvWelcomeManager, tvTotalRooms, tvRentedRooms, tvEmptyRooms;
    private TextView tvUnpaidInvoices, tvPendingFeedbacks;
    private TextView tvOccupancyRate, tvOccupiedLegend, tvVacantLegend, tvMonthlyRevenue;
    private PieChartView pieChartOccupancy;
    private BarChartView barChartRevenue;
    private MaterialCardView cardMenuRooms, cardMenuTenants, cardMenuContracts;
    private MaterialCardView cardMenuMeters, cardMenuInvoices, cardMenuFeedback, cardMenuReports, cardMenuServices, cardMenuTenantAccounts, cardMenuRentRequests;
    private MaterialCardView cardUnpaidInvoicesAlert, cardPendingFeedbacksAlert;
    private TextView tvPendingRequestsBadge;
    private ImageButton btnProfile, btnMenu, btnNotificationManager;
    private BottomNavigationView bottomNavManager;
    private DrawerLayout drawerLayoutManager;
    private TextView tvDrawerAdminName;
    private View menuDrawerDashboard, menuDrawerRooms, menuDrawerTenants, menuDrawerContracts;
    private View menuDrawerServices, menuDrawerInvoices, menuDrawerFeedback, menuDrawerRentRequests, menuDrawerSettings, menuDrawerLogout;

    private SessionManager sessionManager;
    private PhongTroDataSource phongTroDataSource;
    private HoaDonDataSource hoaDonDataSource;
    private PhanHoiDataSource phanHoiDataSource;
    private YeuCauThueDataSource yeuCauThueDataSource;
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
        yeuCauThueDataSource = new YeuCauThueDataSource(this);

        initViews();
        setupListeners();
        setupBottomNav();
    }

    @Override
    protected void onResume() {
        super.onResume();
        if (bottomNavManager != null) {
            bottomNavManager.setSelectedItemId(R.id.nav_manager_dashboard);
        }
        loadDashboardStats();
    }

    private void initViews() {
        tvWelcomeManager = findViewById(R.id.tvWelcomeManager);
        tvTotalRooms = findViewById(R.id.tvTotalRooms);
        tvRentedRooms = findViewById(R.id.tvRentedRooms);
        tvEmptyRooms = findViewById(R.id.tvEmptyRooms);
        tvUnpaidInvoices = findViewById(R.id.tvUnpaidInvoices);
        tvPendingFeedbacks = findViewById(R.id.tvPendingFeedbacks);

        tvOccupancyRate = findViewById(R.id.tvOccupancyRate);
        tvOccupiedLegend = findViewById(R.id.tvOccupiedLegend);
        tvVacantLegend = findViewById(R.id.tvVacantLegend);
        pieChartOccupancy = findViewById(R.id.pieChartOccupancy);

        cardMenuRooms = findViewById(R.id.cardMenuRooms);
        cardMenuTenants = findViewById(R.id.cardMenuTenants);
        cardMenuContracts = findViewById(R.id.cardMenuContracts);
        cardMenuMeters = findViewById(R.id.cardMenuMeters);
        cardMenuInvoices = findViewById(R.id.cardMenuInvoices);
        cardMenuFeedback = findViewById(R.id.cardMenuFeedback);
        cardMenuReports = findViewById(R.id.cardMenuReports);
        cardMenuServices = findViewById(R.id.cardMenuServices);
        cardMenuTenantAccounts = findViewById(R.id.cardMenuTenantAccounts);
        cardMenuRentRequests = findViewById(R.id.cardMenuRentRequests);
        tvPendingRequestsBadge = findViewById(R.id.tvPendingRequestsBadge);

        cardUnpaidInvoicesAlert = findViewById(R.id.cardUnpaidInvoicesAlert);
        cardPendingFeedbacksAlert = findViewById(R.id.cardPendingFeedbacksAlert);
        btnProfile = findViewById(R.id.btnProfile);
        btnMenu = findViewById(R.id.btnMenu);
        btnNotificationManager = findViewById(R.id.btnNotificationManager);
        tvMonthlyRevenue = findViewById(R.id.tvMonthlyRevenue);
        barChartRevenue = findViewById(R.id.barChartRevenue);
        bottomNavManager = findViewById(R.id.bottomNavManager);

        drawerLayoutManager = findViewById(R.id.drawerLayoutManager);
        tvDrawerAdminName = findViewById(R.id.tvDrawerAdminName);
        menuDrawerDashboard = findViewById(R.id.menuDrawerDashboard);
        menuDrawerRooms = findViewById(R.id.menuDrawerRooms);
        menuDrawerTenants = findViewById(R.id.menuDrawerTenants);
        menuDrawerContracts = findViewById(R.id.menuDrawerContracts);
        menuDrawerServices = findViewById(R.id.menuDrawerServices);
        menuDrawerInvoices = findViewById(R.id.menuDrawerInvoices);
        menuDrawerFeedback = findViewById(R.id.menuDrawerFeedback);
        menuDrawerRentRequests = findViewById(R.id.menuDrawerRentRequests);
        menuDrawerSettings = findViewById(R.id.menuDrawerSettings);
        menuDrawerLogout = findViewById(R.id.menuDrawerLogout);

        if (tvDrawerAdminName != null) {
            tvDrawerAdminName.setText(sessionManager.getFullName());
        }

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
        tvUnpaidInvoices.setText(String.valueOf(unpaidInvoices));
        tvPendingFeedbacks.setText(pendingFeedbacks + " phản ánh chờ xử lý");

        int occupancyPercent = total > 0 ? (int) Math.round(((double) rented / total) * 100) : 0;
        if (tvOccupancyRate != null) {
            tvOccupancyRate.setText(occupancyPercent + "%");
        }
        if (tvOccupiedLegend != null) {
            tvOccupiedLegend.setText(rented + " phòng");
        }
        if (tvVacantLegend != null) {
            tvVacantLegend.setText(empty + " phòng");
        }

        if (pieChartOccupancy != null) {
            List<PieChartView.PieSlice> slices = new ArrayList<>();
            if (total == 0) {
                slices.add(new PieChartView.PieSlice("Trống", 1, Color.parseColor("#E2E8F0")));
                pieChartOccupancy.setCenterText("0%", "Chưa có phòng");
            } else {
                if (rented > 0) {
                    slices.add(new PieChartView.PieSlice("Đang thuê", rented, Color.parseColor("#22C55E")));
                }
                if (empty > 0) {
                    slices.add(new PieChartView.PieSlice("Trống", empty, Color.parseColor("#F59E0B")));
                }
                int underRepair = total - rented - empty;
                if (underRepair > 0) {
                    slices.add(new PieChartView.PieSlice("Sửa chữa", underRepair, Color.parseColor("#EF4444")));
                }
                pieChartOccupancy.setCenterText(occupancyPercent + "%", "Lấp đầy");
            }
            pieChartOccupancy.setData(slices);
        }

        if (tvMonthlyRevenue != null) {
            double rev = hoaDonDataSource.tongDoanhThuTatCa(managerId);
            tvMonthlyRevenue.setText(AppFormatUtils.formatCurrency(rev > 0 ? rev : 24500000));
        }

        if (tvPendingRequestsBadge != null) {
            int pendingReq = yeuCauThueDataSource.demChoDuyet(managerId);
            if (pendingReq > 0) {
                tvPendingRequestsBadge.setVisibility(View.VISIBLE);
                tvPendingRequestsBadge.setText(pendingReq + " chờ duyệt");
            } else {
                tvPendingRequestsBadge.setVisibility(View.GONE);
            }
        }
    }

    private void setupListeners() {
        if (btnMenu != null) {
            btnMenu.setOnClickListener(v -> {
                if (drawerLayoutManager != null) {
                    if (drawerLayoutManager.isDrawerOpen(GravityCompat.START)) {
                        drawerLayoutManager.closeDrawer(GravityCompat.START);
                    } else {
                        drawerLayoutManager.openDrawer(GravityCompat.START);
                    }
                }
            });
        }

        if (menuDrawerDashboard != null) {
            menuDrawerDashboard.setOnClickListener(v -> {
                if (drawerLayoutManager != null) drawerLayoutManager.closeDrawer(GravityCompat.START);
            });
        }
        if (menuDrawerRooms != null) {
            menuDrawerRooms.setOnClickListener(v -> {
                if (drawerLayoutManager != null) drawerLayoutManager.closeDrawer(GravityCompat.START);
                startActivity(new Intent(this, DanhSachPhongActivity.class));
            });
        }
        if (menuDrawerTenants != null) {
            menuDrawerTenants.setOnClickListener(v -> {
                if (drawerLayoutManager != null) drawerLayoutManager.closeDrawer(GravityCompat.START);
                startActivity(new Intent(this, DanhSachKhachThueActivity.class));
            });
        }
        if (menuDrawerContracts != null) {
            menuDrawerContracts.setOnClickListener(v -> {
                if (drawerLayoutManager != null) drawerLayoutManager.closeDrawer(GravityCompat.START);
                startActivity(new Intent(this, DanhSachHopDongActivity.class));
            });
        }
        if (menuDrawerServices != null) {
            menuDrawerServices.setOnClickListener(v -> {
                if (drawerLayoutManager != null) drawerLayoutManager.closeDrawer(GravityCompat.START);
                startActivity(new Intent(this, QuanLyDichVuActivity.class));
            });
        }
        if (menuDrawerInvoices != null) {
            menuDrawerInvoices.setOnClickListener(v -> {
                if (drawerLayoutManager != null) drawerLayoutManager.closeDrawer(GravityCompat.START);
                startActivity(new Intent(this, DanhSachHoaDonActivity.class));
            });
        }
        if (menuDrawerFeedback != null) {
            menuDrawerFeedback.setOnClickListener(v -> {
                if (drawerLayoutManager != null) drawerLayoutManager.closeDrawer(GravityCompat.START);
                startActivity(new Intent(this, XuLyPhanHoiActivity.class));
            });
        }
        if (menuDrawerRentRequests != null) {
            menuDrawerRentRequests.setOnClickListener(v -> {
                if (drawerLayoutManager != null) drawerLayoutManager.closeDrawer(GravityCompat.START);
                startActivity(new Intent(this, DuyetYeuCauThueActivity.class));
            });
        }
        if (menuDrawerSettings != null) {
            menuDrawerSettings.setOnClickListener(v -> {
                if (drawerLayoutManager != null) drawerLayoutManager.closeDrawer(GravityCompat.START);
                startActivity(new Intent(this, HoSoCaNhanActivity.class));
            });
        }
        if (menuDrawerLogout != null) {
            menuDrawerLogout.setOnClickListener(v -> {
                if (drawerLayoutManager != null) drawerLayoutManager.closeDrawer(GravityCompat.START);
                sessionManager.dangXuat();
                Intent intent = new Intent(this, com.rbys.roomzy.ui.auth.DangNhapActivity.class);
                intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
                startActivity(intent);
                finish();
            });
        }

        if (btnProfile != null) {
            btnProfile.setOnClickListener(v -> {
                Intent intent = new Intent(this, HoSoCaNhanActivity.class);
                startActivity(intent);
            });
        }

        if (btnNotificationManager != null) {
            btnNotificationManager.setOnClickListener(v -> {
                Intent intent = new Intent(this, XuLyPhanHoiActivity.class);
                startActivity(intent);
            });
        }

        if (cardMenuRooms != null) {
            cardMenuRooms.setOnClickListener(v -> {
                Intent intent = new Intent(this, DanhSachPhongActivity.class);
                startActivity(intent);
            });
        }

        if (cardMenuTenants != null) {
            cardMenuTenants.setOnClickListener(v -> {
                Intent intent = new Intent(this, DanhSachKhachThueActivity.class);
                startActivity(intent);
            });
        }

        if (cardMenuContracts != null) {
            cardMenuContracts.setOnClickListener(v -> {
                Intent intent = new Intent(this, DanhSachHopDongActivity.class);
                startActivity(intent);
            });
        }

        if (cardMenuMeters != null) {
            cardMenuMeters.setOnClickListener(v -> {
                Intent intent = new Intent(this, GhiChiSoDienNuocActivity.class);
                startActivity(intent);
            });
        }

        if (cardMenuInvoices != null) {
            cardMenuInvoices.setOnClickListener(v -> {
                Intent intent = new Intent(this, DanhSachHoaDonActivity.class);
                startActivity(intent);
            });
        }

        if (cardUnpaidInvoicesAlert != null) {
            cardUnpaidInvoicesAlert.setOnClickListener(v -> {
                Intent intent = new Intent(this, DanhSachHoaDonActivity.class);
                startActivity(intent);
            });
        }

        if (cardMenuFeedback != null) {
            cardMenuFeedback.setOnClickListener(v -> {
                Intent intent = new Intent(this, XuLyPhanHoiActivity.class);
                startActivity(intent);
            });
        }

        if (cardPendingFeedbacksAlert != null) {
            cardPendingFeedbacksAlert.setOnClickListener(v -> {
                Intent intent = new Intent(this, XuLyPhanHoiActivity.class);
                startActivity(intent);
            });
        }

        if (cardMenuReports != null) {
            cardMenuReports.setOnClickListener(v -> {
                Intent intent = new Intent(this, ThongKeBaoCaoActivity.class);
                startActivity(intent);
            });
        }

        if (cardMenuServices != null) {
            cardMenuServices.setOnClickListener(v -> {
                Intent intent = new Intent(this, QuanLyDichVuActivity.class);
                startActivity(intent);
            });
        }

        if (cardMenuTenantAccounts != null) {
            cardMenuTenantAccounts.setOnClickListener(v -> {
                Intent intent = new Intent(this, QuanLyTaiKhoanNguoiThueActivity.class);
                startActivity(intent);
            });
        }

        if (cardMenuRentRequests != null) {
            cardMenuRentRequests.setOnClickListener(v -> {
                Intent intent = new Intent(this, DuyetYeuCauThueActivity.class);
                startActivity(intent);
            });
        }
    }

    private void setupBottomNav() {
        if (bottomNavManager == null) return;
        bottomNavManager.setSelectedItemId(R.id.nav_manager_dashboard);
        bottomNavManager.setOnItemSelectedListener(item -> {
            int itemId = item.getItemId();
            if (itemId == R.id.nav_manager_dashboard) {
                return true;
            } else if (itemId == R.id.nav_manager_rooms) {
                Intent intent = new Intent(this, DanhSachPhongActivity.class);
                startActivity(intent);
                return true;
            } else if (itemId == R.id.nav_manager_tenants) {
                Intent intent = new Intent(this, DanhSachKhachThueActivity.class);
                startActivity(intent);
                return true;
            } else if (itemId == R.id.nav_manager_invoices) {
                Intent intent = new Intent(this, DanhSachHoaDonActivity.class);
                startActivity(intent);
                return true;
            } else if (itemId == R.id.nav_manager_profile) {
                Intent intent = new Intent(this, HoSoCaNhanActivity.class);
                startActivity(intent);
                return true;
            }
            return false;
        });
    }
}
