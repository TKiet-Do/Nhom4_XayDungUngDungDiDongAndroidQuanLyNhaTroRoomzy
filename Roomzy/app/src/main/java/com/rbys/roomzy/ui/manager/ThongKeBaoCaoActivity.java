package com.rbys.roomzy.ui.manager;

import com.rbys.roomzy.R;
import com.rbys.roomzy.ui.BaseActivity;
import com.rbys.roomzy.model.*;
import com.rbys.roomzy.data.*;
import com.rbys.roomzy.util.AppFormatUtils;
import com.rbys.roomzy.util.PieChartView;
import com.rbys.roomzy.util.SessionManager;

import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.ImageButton;
import android.widget.Spinner;
import android.widget.TextView;

import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class ThongKeBaoCaoActivity extends BaseActivity {

    private ImageButton btnBack;
    private Spinner spFilterMonth;
    private PieChartView pieChartRevenue, pieChartRooms;
    private TextView tvCollectedRevenue, tvPendingRevenue;
    private TextView tvOccupancyRate, tvOccupancyDetail, tvEmptyDetail, tvRepairDetail;
    private TextView tvTotalDeposits, tvExpiringContracts;

    private HoaDonDataSource hoaDonDataSource;
    private PhongTroDataSource phongTroDataSource;
    private HopDongDataSource hopDongDataSource;
    private SessionManager sessionManager;
    private int managerId;
    private final DecimalFormat formatter = new DecimalFormat("#,###");

    private List<String> monthList = new ArrayList<>();
    private List<String> rawMonthList = new ArrayList<>();
    private List<HoaDon> allInvoices = new ArrayList<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_thong_ke_bao_cao);

        sessionManager = new SessionManager(this);
        managerId = sessionManager.getUserId();
        hoaDonDataSource = new HoaDonDataSource(this);
        phongTroDataSource = new PhongTroDataSource(this);
        hopDongDataSource = new HopDongDataSource(this);

        initViews();
        setupFilterSpinner();
        setupListeners();
    }

    private void initViews() {
        btnBack = findViewById(R.id.btnBack);
        spFilterMonth = findViewById(R.id.spFilterMonth);
        pieChartRevenue = findViewById(R.id.pieChartRevenue);
        pieChartRooms = findViewById(R.id.pieChartRooms);
        tvCollectedRevenue = findViewById(R.id.tvCollectedRevenue);
        tvPendingRevenue = findViewById(R.id.tvPendingRevenue);
        tvOccupancyRate = findViewById(R.id.tvOccupancyRate);
        tvOccupancyDetail = findViewById(R.id.tvOccupancyDetail);
        tvEmptyDetail = findViewById(R.id.tvEmptyDetail);
        tvRepairDetail = findViewById(R.id.tvRepairDetail);
        tvTotalDeposits = findViewById(R.id.tvTotalDeposits);
        tvExpiringContracts = findViewById(R.id.tvExpiringContracts);
    }

    private void setupFilterSpinner() {
        allInvoices = hoaDonDataSource.layTatCaTheoQuanLy(managerId);
        if (allInvoices == null) allInvoices = new ArrayList<>();
        monthList.clear();
        rawMonthList.clear();

        monthList.add("Tất cả thời gian");
        rawMonthList.add("ALL");

        Set<String> distinctMonths = new HashSet<>();
        for (HoaDon hd : allInvoices) {
            if (hd.getThangNam() != null && !hd.getThangNam().isEmpty()) {
                distinctMonths.add(hd.getThangNam());
            }
        }
        List<String> sortedMonths = new ArrayList<>(distinctMonths);
        java.util.Collections.sort(sortedMonths, java.util.Collections.reverseOrder());
        for (String m : sortedMonths) {
            rawMonthList.add(m);
            monthList.add(AppFormatUtils.formatMonth(m));
        }

        ArrayAdapter<String> adapter = new ArrayAdapter<>(this,
                android.R.layout.simple_spinner_dropdown_item, monthList);
        spFilterMonth.setAdapter(adapter);

        spFilterMonth.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                applyStats();
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {}
        });
    }

    private void applyStats() {
        int pos = spFilterMonth.getSelectedItemPosition();
        String selectedRaw = (pos >= 0 && pos < rawMonthList.size()) ? rawMonthList.get(pos) : "ALL";
        boolean isAll = "ALL".equals(selectedRaw);

        double collected = 0;
        double pending = 0;
        for (HoaDon hd : allInvoices) {
            if (isAll || selectedRaw.equals(hd.getThangNam())) {
                if ("DA_THU".equals(hd.getTrangThaiThanhToan())) {
                    collected += hd.getTongTien();
                } else {
                    pending += hd.getTongTien();
                }
            }
        }

        tvCollectedRevenue.setText(AppFormatUtils.formatCurrency(collected));
        tvPendingRevenue.setText(AppFormatUtils.formatCurrency(pending));

        double totalRevenue = collected + pending;
        int collectedPercent = totalRevenue > 0 ? (int) Math.round((collected / totalRevenue) * 100) : 0;

        List<PieChartView.Slice> revenueSlices = new ArrayList<>();
        if (totalRevenue > 0) {
            revenueSlices.add(new PieChartView.Slice("Đã thu", (float) collected, Color.parseColor("#4CAF50")));
            revenueSlices.add(new PieChartView.Slice("Chưa thu", (float) pending, Color.parseColor("#FFA726")));
        } else {
            revenueSlices.add(new PieChartView.Slice("Trống", 1f, Color.parseColor("#E0E0E0")));
        }
        pieChartRevenue.setData(revenueSlices, collectedPercent + "%", "Đã thu");

        int rentedRooms = phongTroDataSource.demPhongTheoTrangThai(managerId, "DANG_THUE");
        int emptyRooms = phongTroDataSource.demPhongTheoTrangThai(managerId, "TRONG");
        int repairRooms = phongTroDataSource.demPhongTheoTrangThai(managerId, "SUA_CHUA");
        int totalRooms = rentedRooms + emptyRooms + repairRooms;

        tvOccupancyDetail.setText(rentedRooms + " phòng");
        tvEmptyDetail.setText(emptyRooms + " phòng");
        tvRepairDetail.setText(repairRooms + " phòng");

        int occupancyPercent = totalRooms > 0 ? (int) Math.round(((double) rentedRooms / totalRooms) * 100) : 0;
        tvOccupancyRate.setText(occupancyPercent + " %");

        List<PieChartView.Slice> roomSlices = new ArrayList<>();
        if (totalRooms > 0) {
            roomSlices.add(new PieChartView.Slice("Đang thuê", (float) rentedRooms, Color.parseColor("#2E7D32")));
            roomSlices.add(new PieChartView.Slice("Phòng trống", (float) emptyRooms, Color.parseColor("#1976D2")));
            roomSlices.add(new PieChartView.Slice("Sửa chữa", (float) repairRooms, Color.parseColor("#D32F2F")));
        } else {
            roomSlices.add(new PieChartView.Slice("Trống", 1f, Color.parseColor("#E0E0E0")));
        }
        pieChartRooms.setData(roomSlices, occupancyPercent + "%", "Lấp đầy");

        List<HopDong> contracts = hopDongDataSource.layTatCaTheoQuanLy(managerId);
        double totalDeposits = 0;
        if (contracts != null) {
            for (HopDong hd : contracts) {
                if (hd != null && "HIEU_LUC".equals(hd.getTrangThai())) {
                    totalDeposits += hd.getTienDatCoc();
                }
            }
        }
        tvTotalDeposits.setText(AppFormatUtils.formatCurrency(totalDeposits));

        int expiringCount = hopDongDataSource.demHopDongSapHetHan(managerId, 30);
        tvExpiringContracts.setText(expiringCount + " hợp đồng");
    }

    private void setupListeners() {
        btnBack.setOnClickListener(v -> finish());
    }
}
