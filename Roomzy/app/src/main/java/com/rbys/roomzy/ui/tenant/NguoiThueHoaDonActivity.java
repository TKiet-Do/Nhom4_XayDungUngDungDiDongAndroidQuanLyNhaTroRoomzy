package com.rbys.roomzy.ui.tenant;

import com.rbys.roomzy.R;
import com.rbys.roomzy.ui.BaseActivity;
import com.rbys.roomzy.model.*;
import com.rbys.roomzy.data.*;
import com.rbys.roomzy.adapter.*;
import com.rbys.roomzy.util.AppFormatUtils;
import com.rbys.roomzy.util.SessionManager;
import com.rbys.roomzy.ui.manager.ChiTietHoaDonActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageButton;
import android.widget.TextView;

import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.button.MaterialButton;
import com.google.android.material.card.MaterialCardView;

import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.List;

public class NguoiThueHoaDonActivity extends BaseActivity {

    private RecyclerView rvInvoices;
    private View tvEmptyState;
    private ImageButton btnBack;
    private MaterialCardView cardHeroInvoice;
    private TextView tvHeroTotal;
    private MaterialButton btnHeroPay;

    private HoaDonDataSource hoaDonDataSource;
    private HopDongDataSource hopDongDataSource;
    private KhachThueDataSource khachThueDataSource;
    private SessionManager sessionManager;
    private HoaDonAdapter adapter;
    private HoaDon latestUnpaidInvoice;
    private final DecimalFormat formatter = new DecimalFormat("#,###");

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
        btnBack.setOnClickListener(v -> finish());
    }

    @Override
    protected void onResume() {
        super.onResume();
        loadInvoices();
    }

    private void initViews() {
        rvInvoices = findViewById(R.id.rvInvoices);
        tvEmptyState = findViewById(R.id.tvEmptyState);
        btnBack = findViewById(R.id.btnBack);
        cardHeroInvoice = findViewById(R.id.cardHeroInvoice);
        tvHeroTotal = findViewById(R.id.tvHeroTotal);
        btnHeroPay = findViewById(R.id.btnHeroPay);

        if (btnHeroPay != null) {
            btnHeroPay.setOnClickListener(v -> {
                if (latestUnpaidInvoice != null) {
                    Intent intent = new Intent(this, ChiTietHoaDonActivity.class);
                    intent.putExtra("invoice_id", latestUnpaidInvoice.getId());
                    startActivity(intent);
                }
            });
        }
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
                if (hd == null) {
                    hd = hopDongDataSource.layHopDongGanNhatTheoKhachThue(kt.getId());
                }
                if (hd != null) contractId = hd.getId();
            }
        }

        List<HoaDon> list = contractId > 0 ? hoaDonDataSource.layTheoHopDong(contractId) : new ArrayList<>();
        adapter.updateData(list);

        latestUnpaidInvoice = null;
        for (HoaDon hd : list) {
            if ("CHUA_THU".equals(hd.getTrangThaiThanhToan()) || "CHUA_THANH_TOAN".equals(hd.getTrangThaiThanhToan())) {
                latestUnpaidInvoice = hd;
                break;
            }
        }

        if (latestUnpaidInvoice != null) {
            if (cardHeroInvoice != null) cardHeroInvoice.setVisibility(View.VISIBLE);
            if (tvHeroTotal != null) tvHeroTotal.setText(AppFormatUtils.formatCurrency(latestUnpaidInvoice.getTongTien()));
        } else if (!list.isEmpty()) {
            if (cardHeroInvoice != null) cardHeroInvoice.setVisibility(View.VISIBLE);
            if (tvHeroTotal != null) tvHeroTotal.setText("0 đ");
            if (btnHeroPay != null) btnHeroPay.setText("Đã hoàn tất thanh toán");
        } else {
            if (cardHeroInvoice != null) cardHeroInvoice.setVisibility(View.GONE);
        }

        if (list.isEmpty()) {
            tvEmptyState.setVisibility(View.VISIBLE);
            rvInvoices.setVisibility(View.GONE);
        } else {
            tvEmptyState.setVisibility(View.GONE);
            rvInvoices.setVisibility(View.VISIBLE);
        }
    }
}
