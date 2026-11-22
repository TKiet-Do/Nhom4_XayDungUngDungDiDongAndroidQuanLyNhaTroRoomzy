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
import android.view.View;
import android.widget.ImageButton;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AlertDialog;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.chip.ChipGroup;

import java.util.ArrayList;
import java.util.List;

public class XuLyPhanHoiActivity extends BaseActivity {

    private RecyclerView rvFeedbacks;
    private TextView tvEmptyState;
    private ChipGroup chipGroupStatus;
    private ImageButton btnBack;

    private PhanHoiDataSource phanHoiDataSource;
    private SessionManager sessionManager;
    private PhanHoiAdapter adapter;
    private int managerId;
    private String currentStatusFilter = "ALL";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_xu_ly_phan_hoi);

        sessionManager = new SessionManager(this);
        managerId = sessionManager.getUserId();
        phanHoiDataSource = new PhanHoiDataSource(this);

        initViews();
        setupRecyclerView();
        setupListeners();
    }

    @Override
    protected void onResume() {
        super.onResume();
        loadFeedbacks();
    }

    private void initViews() {
        rvFeedbacks = findViewById(R.id.rvFeedbacks);
        tvEmptyState = findViewById(R.id.tvEmptyState);
        chipGroupStatus = findViewById(R.id.chipGroupStatus);
        btnBack = findViewById(R.id.btnBack);
    }

    private void setupRecyclerView() {
        rvFeedbacks.setLayoutManager(new LinearLayoutManager(this));
        adapter = new PhanHoiAdapter(new ArrayList<>(), ph -> showStatusUpdateDialog(ph));
        rvFeedbacks.setAdapter(adapter);
    }

    private void setupListeners() {
        btnBack.setOnClickListener(v -> finish());

        chipGroupStatus.setOnCheckedStateChangeListener((group, checkedIds) -> {
            if (checkedIds.contains(R.id.chipPending)) {
                currentStatusFilter = "CHO_XU_LY";
            } else if (checkedIds.contains(R.id.chipFixing)) {
                currentStatusFilter = "DANG_SUA";
            } else if (checkedIds.contains(R.id.chipDone)) {
                currentStatusFilter = "HOAN_TAT";
            } else {
                currentStatusFilter = "ALL";
            }
            loadFeedbacks();
        });
    }

    private void loadFeedbacks() {
        List<PhanHoi> all = phanHoiDataSource.layTatCaTheoQuanLy(managerId);
        if (all == null) all = new ArrayList<>();
        List<PhanHoi> filtered = new ArrayList<>();
        for (PhanHoi ph : all) {
            if (ph == null) continue;
            if ("ALL".equals(currentStatusFilter) || currentStatusFilter.equals(ph.getTrangThaiXuLy())) {
                filtered.add(ph);
            }
        }

        adapter.updateData(filtered);
        if (filtered.isEmpty()) {
            tvEmptyState.setVisibility(View.VISIBLE);
            rvFeedbacks.setVisibility(View.GONE);
        } else {
            tvEmptyState.setVisibility(View.GONE);
            rvFeedbacks.setVisibility(View.VISIBLE);
        }
    }

    private void showStatusUpdateDialog(PhanHoi ph) {
        if (isFinishing() || isDestroyed() || ph == null) return;
        if ("HOAN_TAT".equals(ph.getTrangThaiXuLy())) {
            Toast.makeText(this, "Phản hồi đã hoàn tất, không thể thay đổi trạng thái!", Toast.LENGTH_SHORT).show();
            return;
        }
        String[] options = {"Chờ xử lý", "Đang sửa chữa", "Đã hoàn tất"};
        int checkedItem = 0;
        if ("DANG_SUA".equals(ph.getTrangThaiXuLy())) checkedItem = 1;

        new AlertDialog.Builder(this)
                .setTitle("Cập nhật tiến độ: " + ph.getTieuDe())
                .setSingleChoiceItems(options, checkedItem, (dialog, which) -> {
                    String newStatus = "CHO_XU_LY";
                    if (which == 1) newStatus = "DANG_SUA";
                    else if (which == 2) newStatus = "HOAN_TAT";

                    boolean ok = phanHoiDataSource.capNhatTrangThai(ph.getId(), newStatus);
                    if (ok) {
                        Toast.makeText(this, "Đã cập nhật trạng thái sự cố!", Toast.LENGTH_SHORT).show();
                        loadFeedbacks();
                    } else {
                        Toast.makeText(this, "Cập nhật thất bại!", Toast.LENGTH_SHORT).show();
                    }
                    dialog.dismiss();
                })
                .setNegativeButton("Đóng", null)
                .show();
    }
}
