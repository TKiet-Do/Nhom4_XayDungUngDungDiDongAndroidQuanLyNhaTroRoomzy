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
import android.widget.Toast;

import androidx.appcompat.app.AlertDialog;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.chip.ChipGroup;
import com.google.android.material.floatingactionbutton.FloatingActionButton;

import java.util.ArrayList;
import java.util.List;

public class DanhSachHopDongActivity extends BaseActivity {

    private RecyclerView rvContracts;
    private TextView tvEmptyState;
    private ChipGroup chipGroupStatus;
    private ImageButton btnBack, btnAddContract;
    private FloatingActionButton fabAddContract;

    private HopDongDataSource hopDongDataSource;
    private SessionManager sessionManager;
    private HopDongAdapter adapter;
    private int managerId;
    private int currentFilter = 0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_danh_sach_hop_dong);

        sessionManager = new SessionManager(this);
        managerId = sessionManager.getUserId();
        hopDongDataSource = new HopDongDataSource(this);

        initViews();
        setupRecyclerView();
        setupListeners();
    }

    @Override
    protected void onResume() {
        super.onResume();
        loadContracts();
    }

    private void initViews() {
        rvContracts = findViewById(R.id.rvContracts);
        tvEmptyState = findViewById(R.id.tvEmptyState);
        chipGroupStatus = findViewById(R.id.chipGroupStatus);
        btnBack = findViewById(R.id.btnBack);
        btnAddContract = findViewById(R.id.btnAddContract);
        fabAddContract = findViewById(R.id.fabAddContract);
    }

    private void setupRecyclerView() {
        rvContracts.setLayoutManager(new LinearLayoutManager(this));
        adapter = new HopDongAdapter(new ArrayList<>(), new HopDongAdapter.OnHopDongListener() {
            @Override
            public void onItemClick(HopDong hd) {}

            @Override
            public void onLiquidateClick(HopDong hd) {
                confirmLiquidate(hd);
            }
        });
        rvContracts.setAdapter(adapter);
    }

    private void setupListeners() {
        btnBack.setOnClickListener(v -> finish());

        View.OnClickListener goAdd = v -> {
            Intent intent = new Intent(this, LapHopDongActivity.class);
            startActivity(intent);
        };
        btnAddContract.setOnClickListener(goAdd);
        fabAddContract.setOnClickListener(goAdd);

        chipGroupStatus.setOnCheckedStateChangeListener((group, checkedIds) -> {
            if (checkedIds.contains(R.id.chipActive)) {
                currentFilter = 1;
            } else if (checkedIds.contains(R.id.chipExpiring)) {
                currentFilter = 2;
            } else if (checkedIds.contains(R.id.chipLiquidated)) {
                currentFilter = 3;
            } else {
                currentFilter = 0;
            }
            loadContracts();
        });
    }

    private void loadContracts() {
        List<HopDong> list;
        if (currentFilter == 2) {
            list = hopDongDataSource.layHopDongSapHetHan(managerId, 30);
        } else {
            List<HopDong> all = hopDongDataSource.layTatCaTheoQuanLy(managerId);
            list = new ArrayList<>();
            if (all != null) {
                for (HopDong hd : all) {
                    if (hd == null) continue;
                    if (currentFilter == 1 && "HIEU_LUC".equals(hd.getTrangThai())) {
                        list.add(hd);
                    } else if (currentFilter == 3 && "THANH_LY".equals(hd.getTrangThai())) {
                        list.add(hd);
                    } else if (currentFilter == 0) {
                        list.add(hd);
                    }
                }
            }
        }
        if (list == null) list = new ArrayList<>();

        adapter.updateData(list);
        if (list.isEmpty()) {
            tvEmptyState.setVisibility(View.VISIBLE);
            rvContracts.setVisibility(View.GONE);
        } else {
            tvEmptyState.setVisibility(View.GONE);
            rvContracts.setVisibility(View.VISIBLE);
        }
    }

    private void confirmLiquidate(HopDong hd) {
        if (isFinishing() || isDestroyed() || hd == null) return;
        new AlertDialog.Builder(this)
                .setTitle("Thanh lý hợp đồng")
                .setMessage("Bạn có chắc chắn muốn thanh lý hợp đồng phòng " + hd.getTenPhong() + "? Phòng sẽ tự động chuyển về trạng thái 'TRỐNG'.")
                .setPositiveButton("Thanh lý", (dialog, which) -> {
                    boolean ok = hopDongDataSource.thanhLy(hd.getId());
                    if (ok) {
                        Toast.makeText(this, "Đã thanh lý hợp đồng và cập nhật phòng về trạng thái Trống!", Toast.LENGTH_SHORT).show();
                        loadContracts();
                    } else {
                        Toast.makeText(this, "Thanh lý hợp đồng thất bại!", Toast.LENGTH_SHORT).show();
                    }
                })
                .setNegativeButton("Hủy", null)
                .show();
    }
}
