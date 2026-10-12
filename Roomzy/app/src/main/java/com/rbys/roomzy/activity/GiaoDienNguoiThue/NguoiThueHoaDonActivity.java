package com.rbys.roomzy.activity.GiaoDienNguoiThue;
import com.rbys.roomzy.activity.GiaoDienChuTro.ChiTietHoaDonActivity;


import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageButton;
import android.widget.TextView;

import com.rbys.roomzy.activity.BaseActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.rbys.roomzy.R;
import com.rbys.roomzy.adapter.HoaDonAdapter;
import com.rbys.roomzy.dao.HoaDonDAO;
import com.rbys.roomzy.dao.HopDongDAO;
import com.rbys.roomzy.dao.KhachThueDAO;
import com.rbys.roomzy.model.HoaDon;
import com.rbys.roomzy.model.HopDong;
import com.rbys.roomzy.model.KhachThue;
import com.rbys.roomzy.utils.SessionManager;

import java.util.ArrayList;
import java.util.List;

public class NguoiThueHoaDonActivity extends BaseActivity {

    private RecyclerView rvInvoices;
    private TextView tvEmptyState;
    private ImageButton btnBack;

    private HoaDonDAO hoaDonDAO;
    private HopDongDAO hopDongDAO;
    private KhachThueDAO khachThueDAO;
    private SessionManager sessionManager;
    private HoaDonAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_nguoi_thue_hoa_don);

        sessionManager = new SessionManager(this);
        hoaDonDAO = new HoaDonDAO(this);
        hopDongDAO = new HopDongDAO(this);
        khachThueDAO = new KhachThueDAO(this);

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
            KhachThue kt = khachThueDAO.layTheoIdTaiKhoan(sessionManager.getUserId());
            if (kt != null) {
                HopDong hd = hopDongDAO.layTheoKhachThue(kt.getId());
                if (hd != null) contractId = hd.getId();
            }
        }

        List<HoaDon> list = contractId > 0 ? hoaDonDAO.layTheoHopDong(contractId) : new ArrayList<>();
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
