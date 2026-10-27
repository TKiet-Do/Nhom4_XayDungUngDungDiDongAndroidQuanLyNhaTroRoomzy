package com.rbys.roomzy.ui.manager;

import com.rbys.roomzy.R;
import com.rbys.roomzy.ui.BaseActivity;
import com.rbys.roomzy.model.*;
import com.rbys.roomzy.data.*;
import com.rbys.roomzy.adapter.*;
import com.rbys.roomzy.util.SessionManager;
import com.rbys.roomzy.ui.auth.HoSoCaNhanActivity;
import com.rbys.roomzy.ui.auth.DangNhapActivity;


import android.os.Bundle;
import android.widget.ImageButton;
import android.widget.ProgressBar;
import android.widget.TextView;

import java.text.DecimalFormat;
import java.util.List;

public class ThongKeBaoCaoActivity extends BaseActivity {

    private ImageButton btnBack;
    private TextView tvCollectedRevenue, tvPendingRevenue, tvOccupancyRate, tvOccupancyDetail;
    private ProgressBar pbOccupancy;

    private HoaDonDataSource hoaDonDataSource;
    private PhongTroDataSource phongTroDataSource;
    private SessionManager sessionManager;
    private int managerId;
    private final DecimalFormat formatter = new DecimalFormat("#,###");

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_thong_ke_bao_cao);

        sessionManager = new SessionManager(this);
        managerId = sessionManager.getUserId();
        hoaDonDataSource = new HoaDonDataSource(this);
        phongTroDataSource = new PhongTroDataSource(this);

        initViews();
        loadStats();
        setupListeners();
    }

    private void initViews() {
        btnBack = findViewById(R.id.btnBack);
        tvCollectedRevenue = findViewById(R.id.tvCollectedRevenue);
        tvPendingRevenue = findViewById(R.id.tvPendingRevenue);
        tvOccupancyRate = findViewById(R.id.tvOccupancyRate);
        tvOccupancyDetail = findViewById(R.id.tvOccupancyDetail);
        pbOccupancy = findViewById(R.id.pbOccupancy);
    }

    private void loadStats() {
        List<HoaDon> invoices = hoaDonDataSource.layTatCaTheoQuanLy(managerId);
        double collected = 0;
        double pending = 0;
        for (HoaDon hd : invoices) {
            if ("DA_THU".equals(hd.getTrangThaiThanhToan())) {
                collected += hd.getTongTien();
            } else {
                pending += hd.getTongTien();
            }
        }

        tvCollectedRevenue.setText(formatter.format(collected) + " đ");
        tvPendingRevenue.setText(formatter.format(pending) + " đ");

        int totalRooms = phongTroDataSource.demTongPhong(managerId);
        int rentedRooms = phongTroDataSource.demPhongTheoTrangThai(managerId, "DANG_THUE");

        int percent = totalRooms > 0 ? (int) Math.round((double) rentedRooms / totalRooms * 100) : 0;
        tvOccupancyRate.setText(percent + " %");
        tvOccupancyDetail.setText(rentedRooms + " / " + totalRooms + " phòng đang thuê");
        pbOccupancy.setProgress(percent);
    }

    private void setupListeners() {
        btnBack.setOnClickListener(v -> finish());
    }
}
