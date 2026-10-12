package com.rbys.roomzy.activity.GiaoDienChuTro;

import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.widget.ImageButton;
import android.widget.TextView;

import com.rbys.roomzy.activity.BaseActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.chip.ChipGroup;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.google.android.material.textfield.TextInputEditText;
import com.rbys.roomzy.R;
import com.rbys.roomzy.adapter.PhongTroAdapter;
import com.rbys.roomzy.dao.PhongTroDAO;
import com.rbys.roomzy.model.PhongTro;
import com.rbys.roomzy.utils.SessionManager;

import java.util.ArrayList;
import java.util.List;

public class DanhSachPhongActivity extends BaseActivity {

    private RecyclerView rvRooms;
    private TextView tvEmptyState;
    private TextInputEditText etSearch;
    private ChipGroup chipGroupStatus;
    private ImageButton btnBack, btnAddRoom;
    private FloatingActionButton fabAddRoom;

    private PhongTroDAO phongTroDAO;
    private SessionManager sessionManager;
    private PhongTroAdapter adapter;
    private List<PhongTro> allRooms = new ArrayList<>();
    private int managerId;
    private String currentStatusFilter = "ALL";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_danh_sach_phong);

        sessionManager = new SessionManager(this);
        managerId = sessionManager.getUserId();
        phongTroDAO = new PhongTroDAO(this);

        initViews();
        setupRecyclerView();
        setupListeners();
    }

    @Override
    protected void onResume() {
        super.onResume();
        loadRooms();
    }

    private void initViews() {
        rvRooms = findViewById(R.id.rvRooms);
        tvEmptyState = findViewById(R.id.tvEmptyState);
        etSearch = findViewById(R.id.etSearch);
        chipGroupStatus = findViewById(R.id.chipGroupStatus);
        btnBack = findViewById(R.id.btnBack);
        btnAddRoom = findViewById(R.id.btnAddRoom);
        fabAddRoom = findViewById(R.id.fabAddRoom);
    }

    private void setupRecyclerView() {
        rvRooms.setLayoutManager(new LinearLayoutManager(this));
        adapter = new PhongTroAdapter(new ArrayList<>(), pt -> {
            Intent intent = new Intent(this, ChiTietPhongActivity.class);
            intent.putExtra("room_id", pt.getId());
            startActivity(intent);
        });
        rvRooms.setAdapter(adapter);
    }

    private void setupListeners() {
        btnBack.setOnClickListener(v -> finish());

        View.OnClickListener goAddRoom = v -> {
            Intent intent = new Intent(this, ThemSuaPhongActivity.class);
            startActivity(intent);
        };
        btnAddRoom.setOnClickListener(goAddRoom);
        fabAddRoom.setOnClickListener(goAddRoom);

        chipGroupStatus.setOnCheckedStateChangeListener((group, checkedIds) -> {
            if (checkedIds.contains(R.id.chipEmpty)) {
                currentStatusFilter = "TRONG";
            } else if (checkedIds.contains(R.id.chipRented)) {
                currentStatusFilter = "DANG_THUE";
            } else if (checkedIds.contains(R.id.chipRepair)) {
                currentStatusFilter = "SUA_CHUA";
            } else {
                currentStatusFilter = "ALL";
            }
            filterRooms();
        });

        etSearch.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {}

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                filterRooms();
            }

            @Override
            public void afterTextChanged(Editable s) {}
        });
    }

    private void loadRooms() {
        allRooms = phongTroDAO.layTatCa(managerId);
        filterRooms();
    }

    private void filterRooms() {
        String keyword = etSearch.getText() != null ? etSearch.getText().toString().trim().toLowerCase() : "";
        List<PhongTro> filtered = new ArrayList<>();

        for (PhongTro pt : allRooms) {
            boolean matchesStatus = "ALL".equals(currentStatusFilter) || currentStatusFilter.equals(pt.getTrangThai());
            boolean matchesKeyword = keyword.isEmpty()
                    || (pt.getSoPhong() != null && pt.getSoPhong().toLowerCase().contains(keyword))
                    || (pt.getGhiChu() != null && pt.getGhiChu().toLowerCase().contains(keyword));

            if (matchesStatus && matchesKeyword) {
                filtered.add(pt);
            }
        }

        adapter.updateData(filtered);
        if (filtered.isEmpty()) {
            tvEmptyState.setVisibility(View.VISIBLE);
            rvRooms.setVisibility(View.GONE);
        } else {
            tvEmptyState.setVisibility(View.GONE);
            rvRooms.setVisibility(View.VISIBLE);
        }
    }
}
