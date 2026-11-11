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
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.widget.ImageButton;
import android.widget.TextView;

import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.google.android.material.textfield.TextInputEditText;

import java.util.ArrayList;
import java.util.List;

public class DanhSachKhachThueActivity extends BaseActivity {

    private RecyclerView rvTenants;
    private TextView tvEmptyState;
    private TextInputEditText etSearch;
    private ImageButton btnBack, btnAddTenant;
    private FloatingActionButton fabAddTenant;

    private KhachThueDataSource khachThueDataSource;
    private SessionManager sessionManager;
    private KhachThueAdapter adapter;
    private List<KhachThue> allTenants = new ArrayList<>();
    private int managerId;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_danh_sach_khach_thue);

        sessionManager = new SessionManager(this);
        managerId = sessionManager.getUserId();
        khachThueDataSource = new KhachThueDataSource(this);

        initViews();
        setupRecyclerView();
        setupListeners();
    }

    @Override
    protected void onResume() {
        super.onResume();
        loadTenants();
    }

    private void initViews() {
        rvTenants = findViewById(R.id.rvTenants);
        tvEmptyState = findViewById(R.id.tvEmptyState);
        etSearch = findViewById(R.id.etSearch);
        btnBack = findViewById(R.id.btnBack);
        btnAddTenant = findViewById(R.id.btnAddTenant);
        fabAddTenant = findViewById(R.id.fabAddTenant);
    }

    private void setupRecyclerView() {
        rvTenants.setLayoutManager(new LinearLayoutManager(this));
        adapter = new KhachThueAdapter(new ArrayList<>(), kt -> {
            Intent intent = new Intent(this, ThemSuaKhachThueActivity.class);
            Bundle bundle = new Bundle();
            bundle.putInt("tenant_id", kt.getId());
            bundle.putSerializable("tenant", kt);
            intent.putExtras(bundle);
            startActivity(intent);
        });
        rvTenants.setAdapter(adapter);
    }

    private void setupListeners() {
        btnBack.setOnClickListener(v -> finish());

        View.OnClickListener goAdd = v -> {
            Intent intent = new Intent(this, ThemSuaKhachThueActivity.class);
            startActivity(intent);
        };
        btnAddTenant.setOnClickListener(goAdd);
        fabAddTenant.setOnClickListener(goAdd);

        etSearch.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {}

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                filterTenants();
            }

            @Override
            public void afterTextChanged(Editable s) {}
        });
    }

    private void loadTenants() {
        allTenants = khachThueDataSource.layTatCaTheoQuanLy(managerId);
        if (allTenants == null) allTenants = new ArrayList<>();
        filterTenants();
    }

    private void filterTenants() {
        String keyword = etSearch.getText() != null ? etSearch.getText().toString().trim().toLowerCase() : "";
        List<KhachThue> filtered = new ArrayList<>();

        for (KhachThue kt : allTenants) {
            boolean matches = keyword.isEmpty()
                    || (kt.getHoVaTen() != null && kt.getHoVaTen().toLowerCase().contains(keyword))
                    || (kt.getSoDienThoai() != null && kt.getSoDienThoai().contains(keyword))
                    || (kt.getSoCccd() != null && kt.getSoCccd().contains(keyword));

            if (matches) {
                filtered.add(kt);
            }
        }

        adapter.updateData(filtered);
        if (filtered.isEmpty()) {
            tvEmptyState.setVisibility(View.VISIBLE);
            rvTenants.setVisibility(View.GONE);
        } else {
            tvEmptyState.setVisibility(View.GONE);
            rvTenants.setVisibility(View.VISIBLE);
        }
    }
}
