package com.rbys.roomzy.activity.GiaoDienChuTro;

import android.os.Bundle;
import android.widget.ImageButton;
import android.widget.ProgressBar;
import android.widget.TextView;

import com.rbys.roomzy.activity.BaseActivity;

import com.rbys.roomzy.R;
import com.rbys.roomzy.dao.HoaDonDAO;
import com.rbys.roomzy.dao.PhongTroDAO;
import com.rbys.roomzy.model.HoaDon;
import com.rbys.roomzy.utils.SessionManager;

import java.text.DecimalFormat;
import java.util.List;

public class ThongKeBaoCaoActivity extends BaseActivity {

    private ImageButton btnBack;
    private TextView tvCollectedRevenue, tvPendingRevenue, tvOccupancyRate, tvOccupancyDetail;
    private ProgressBar pbOccupancy;

    private HoaDonDAO hoaDonDAO;
    private PhongTroDAO phongTroDAO;
    private SessionManager sessionManager;
    private int managerId;
    private final DecimalFormat formatter = new DecimalFormat("#,###");

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_thong_ke_bao_cao);

        sessionManager = new SessionManager(this);
        managerId = sessionManager.getUserId();
        hoaDonDAO = new HoaDonDAO(this);
        phongTroDAO = new PhongTroDAO(this);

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
        List<HoaDon> invoices = hoaDonDAO.layTatCaTheoQuanLy(managerId);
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

        int totalRooms = phongTroDAO.demTongPhong(managerId);
        int rentedRooms = phongTroDAO.demPhongTheoTrangThai(managerId, "DANG_THUE");

        int percent = totalRooms > 0 ? (int) Math.round((double) rentedRooms / totalRooms * 100) : 0;
        tvOccupancyRate.setText(percent + " %");
        tvOccupancyDetail.setText(rentedRooms + " / " + totalRooms + " phòng đang thuê");
        pbOccupancy.setProgress(percent);
    }

    private void setupListeners() {
        btnBack.setOnClickListener(v -> finish());
    }
}
