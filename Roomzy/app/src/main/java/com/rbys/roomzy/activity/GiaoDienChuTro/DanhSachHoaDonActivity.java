package com.rbys.roomzy.activity.GiaoDienChuTro;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageButton;
import android.widget.TextView;

import com.rbys.roomzy.activity.BaseActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.chip.ChipGroup;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.rbys.roomzy.R;
import com.rbys.roomzy.adapter.HoaDonAdapter;
import com.rbys.roomzy.dao.HoaDonDAO;
import com.rbys.roomzy.model.HoaDon;
import com.rbys.roomzy.utils.SessionManager;

import java.util.ArrayList;
import java.util.List;

public class DanhSachHoaDonActivity extends BaseActivity {

    private RecyclerView rvInvoices;
    private TextView tvEmptyState;
    private ChipGroup chipGroupStatus;
    private ImageButton btnBack, btnAddInvoice;
    private FloatingActionButton fabAddInvoice;

    private HoaDonDAO hoaDonDAO;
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
        hoaDonDAO = new HoaDonDAO(this);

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
            intent.putExtra("invoice_id", hd.getId());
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
        List<HoaDon> all = hoaDonDAO.layTatCaTheoQuanLy(managerId);
        List<HoaDon> filtered = new ArrayList<>();
        for (HoaDon hd : all) {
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
