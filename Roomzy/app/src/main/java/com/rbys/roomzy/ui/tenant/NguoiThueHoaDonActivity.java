package com.rbys.roomzy.ui.tenant;

import com.rbys.roomzy.R;
import com.rbys.roomzy.ui.BaseActivity;
import com.rbys.roomzy.model.*;
import com.rbys.roomzy.data.*;
import com.rbys.roomzy.adapter.*;
import com.rbys.roomzy.util.SessionManager;
import com.rbys.roomzy.ui.manager.ChiTietHoaDonActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageButton;
import android.widget.TextView;

import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.List;

public class NguoiThueHoaDonActivity extends BaseActivity {

    private RecyclerView rvInvoices;
    private TextView tvEmptyState;
    private ImageButton btnBack;

    private HoaDonDataSource hoaDonDataSource;
    private HopDongDataSource hopDongDataSource;
    private KhachThueDataSource khachThueDataSource;
    private SessionManager sessionManager;
    private HoaDonAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_nguoi_thue_hoa_don);

        sessionManager = new SessionManager(this);
        hoaDonDataSource = new HoaDonDataSource(this);
        hopDongDataSource = new HopDongDataSource(this);
        khachThueDataSource = new KhachThueDataSource(this);

        initViews();
        setupRecyclerView();
        loadInvoices();
        btnBack.setOnClickListener(v -> finish());
    }

    private void initViews() {
        rvInvoices = findViewById(R.id.rvInvoices);
        tvEmptyState = findViewById(R.id.tvEmptyState);
        btnBack = findViewById(R.id.btnBack);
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

    private void loadInvoices() {
        int contractId = getIntent().getIntExtra("contract_id", -1);
        if (contractId <= 0) {
            KhachThue kt = khachThueDataSource.layTheoIdTaiKhoan(sessionManager.getUserId());
            if (kt == null) {
                String phone = sessionManager.getPhone();
                if (phone != null && !phone.isEmpty()) {
                    kt = khachThueDataSource.layTheoSoDienThoai(phone);
                }
            }
            if (kt != null) {
                HopDong hd = hopDongDataSource.layTheoKhachThue(kt.getId());
                if (hd != null) contractId = hd.getId();
            }
        }

        List<HoaDon> list = contractId > 0 ? hoaDonDataSource.layTheoHopDong(contractId) : new ArrayList<>();
        adapter.updateData(list);
        if (list.isEmpty()) {
            tvEmptyState.setVisibility(View.VISIBLE);
            rvInvoices.setVisibility(View.GONE);
        } else {
            tvEmptyState.setVisibility(View.GONE);
            rvInvoices.setVisibility(View.VISIBLE);
        }
    }
}
