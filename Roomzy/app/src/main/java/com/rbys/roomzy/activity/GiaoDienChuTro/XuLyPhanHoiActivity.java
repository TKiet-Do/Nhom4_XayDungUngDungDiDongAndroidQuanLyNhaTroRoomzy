package com.rbys.roomzy.activity.GiaoDienChuTro;

import android.os.Bundle;
import android.view.View;
import android.widget.ImageButton;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AlertDialog;
import com.rbys.roomzy.activity.BaseActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.chip.ChipGroup;
import com.rbys.roomzy.R;
import com.rbys.roomzy.adapter.PhanHoiAdapter;
import com.rbys.roomzy.dao.PhanHoiDAO;
import com.rbys.roomzy.model.PhanHoi;
import com.rbys.roomzy.utils.SessionManager;

import java.util.ArrayList;
import java.util.List;

public class XuLyPhanHoiActivity extends BaseActivity {

    private RecyclerView rvFeedbacks;
    private TextView tvEmptyState;
    private ChipGroup chipGroupStatus;
    private ImageButton btnBack;

    private PhanHoiDAO phanHoiDAO;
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
        phanHoiDAO = new PhanHoiDAO(this);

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
        List<PhanHoi> all = phanHoiDAO.layTatCaTheoQuanLy(managerId);
        List<PhanHoi> filtered = new ArrayList<>();
        for (PhanHoi ph : all) {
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
        String[] options = {"Chờ xử lý", "Đang sửa chữa", "Đã hoàn tất"};
        int checkedItem = 0;
        if ("DANG_SUA".equals(ph.getTrangThaiXuLy())) checkedItem = 1;
        else if ("HOAN_TAT".equals(ph.getTrangThaiXuLy())) checkedItem = 2;

        new AlertDialog.Builder(this)
                .setTitle("Cập nhật tiến độ: " + ph.getTieuDe())
                .setSingleChoiceItems(options, checkedItem, (dialog, which) -> {
                    String newStatus = "CHO_XU_LY";
                    if (which == 1) newStatus = "DANG_SUA";
                    else if (which == 2) newStatus = "HOAN_TAT";

                    boolean ok = phanHoiDAO.capNhatTrangThai(ph.getId(), newStatus);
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
