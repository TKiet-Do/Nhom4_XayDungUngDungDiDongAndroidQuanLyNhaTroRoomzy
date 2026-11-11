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
import android.view.View;
import android.widget.ImageButton;
import android.widget.TextView;

import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.chip.ChipGroup;
import com.google.android.material.floatingactionbutton.FloatingActionButton;

import java.util.ArrayList;
import java.util.List;

public class DanhSachHoaDonActivity extends BaseActivity {

    private RecyclerView rvInvoices;
    private TextView tvEmptyState;
    private ChipGroup chipGroupStatus;
    private ImageButton btnBack, btnAddInvoice;
    private FloatingActionButton fabAddInvoice;

    private HoaDonDataSource hoaDonDataSource;
    private SessionManager sessionManager;
    private HoaDonAdapter adapter;
    private int managerId;
    private String currentStatusFilter = "ALL";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_danh_sach_hoa_don);

        sessionManager = new SessionManager(this);
        managerId = sessionManager.getUserId();
        hoaDonDataSource = new HoaDonDataSource(this);

        initViews();
        setupRecyclerView();
        setupListeners();
    }

    @Override
    protected void onResume() {
        super.onResume();
        loadInvoices();
    }

    private void initViews() {
        rvInvoices = findViewById(R.id.rvInvoices);
        tvEmptyState = findViewById(R.id.tvEmptyState);
        chipGroupStatus = findViewById(R.id.chipGroupStatus);
        btnBack = findViewById(R.id.btnBack);
        btnAddInvoice = findViewById(R.id.btnAddInvoice);
        fabAddInvoice = findViewById(R.id.fabAddInvoice);
    }

    private void setupRecyclerView() {
        rvInvoices.setLayoutManager(new LinearLayoutManager(this));
        adapter = new HoaDonAdapter(new ArrayList<>(), hd -> {
            Intent intent = new Intent(this, ChiTietHoaDonActivity.class);
            Bundle bundle = new Bundle();
            bundle.putInt("invoice_id", hd.getId());
            bundle.putSerializable("hoaDon", hd);
            intent.putExtras(bundle);
            startActivity(intent);
        });
        rvInvoices.setAdapter(adapter);
    }

    private void setupListeners() {
        btnBack.setOnClickListener(v -> finish());

        View.OnClickListener goAdd = v -> {
            Intent intent = new Intent(this, GhiChiSoDienNuocActivity.class);
            startActivity(intent);
        };
        btnAddInvoice.setOnClickListener(goAdd);
        fabAddInvoice.setOnClickListener(goAdd);

        chipGroupStatus.setOnCheckedStateChangeListener((group, checkedIds) -> {
            if (checkedIds.contains(R.id.chipUnpaid)) {
                currentStatusFilter = "CHUA_THU";
            } else if (checkedIds.contains(R.id.chipPaid)) {
                currentStatusFilter = "DA_THU";
            } else {
                currentStatusFilter = "ALL";
            }
            loadInvoices();
        });
    }

    private void loadInvoices() {
        List<HoaDon> all = hoaDonDataSource.layTatCaTheoQuanLy(managerId);
        if (all == null) all = new ArrayList<>();
        List<HoaDon> filtered = new ArrayList<>();
        for (HoaDon hd : all) {
            if (hd == null) continue;
            if ("ALL".equals(currentStatusFilter) || currentStatusFilter.equals(hd.getTrangThaiThanhToan())) {
                filtered.add(hd);
            }
        }

        adapter.updateData(filtered);
        if (filtered.isEmpty()) {
            tvEmptyState.setVisibility(View.VISIBLE);
            rvInvoices.setVisibility(View.GONE);
        } else {
            tvEmptyState.setVisibility(View.GONE);
            rvInvoices.setVisibility(View.VISIBLE);
        }
    }
}
