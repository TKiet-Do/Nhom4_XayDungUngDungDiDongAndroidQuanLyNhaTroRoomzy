package com.rbys.roomzy.ui.auth;

import com.rbys.roomzy.R;
import com.rbys.roomzy.ui.BaseActivity;
import com.rbys.roomzy.model.*;
import com.rbys.roomzy.data.*;
import com.rbys.roomzy.util.SessionManager;
import com.rbys.roomzy.ui.manager.ManagerDashboardActivity;
import com.rbys.roomzy.ui.tenant.NguoiThueTrangChuActivity;


import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.widget.ImageButton;
import android.widget.TextView;
import android.widget.Toast;

import com.google.android.material.button.MaterialButton;
import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;

public class HoSoCaNhanActivity extends BaseActivity {

    private TextView tvAvatarInitial, tvUserFullName, tvUserRole;
    private TextInputEditText etFullName, etPhone;
    private TextInputLayout tilFullName, tilPhone;
    private MaterialButton btnUpdateProfile, btnChangePassword, btnLogout;
    private ImageButton btnBack;
    private TaiKhoanDataSource taiKhoanDataSource;
    private SessionManager sessionManager;
    private int userId;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_ho_so_ca_nhan);

        sessionManager = new SessionManager(this);
        taiKhoanDataSource = new TaiKhoanDataSource(this);
        userId = sessionManager.getUserId();

        initViews();
        loadUserData();
        setupListeners();
    }

    private void initViews() {
        tvAvatarInitial = findViewById(R.id.tvAvatarInitial);
        tvUserFullName = findViewById(R.id.tvUserFullName);
        tvUserRole = findViewById(R.id.tvUserRole);
        etFullName = findViewById(R.id.etFullName);
        etPhone = findViewById(R.id.etPhone);
        tilFullName = findViewById(R.id.tilFullName);
        tilPhone = findViewById(R.id.tilPhone);
        btnUpdateProfile = findViewById(R.id.btnUpdateProfile);
        btnChangePassword = findViewById(R.id.btnChangePassword);
        btnLogout = findViewById(R.id.btnLogout);
        btnBack = findViewById(R.id.btnBack);
    }

    private void loadUserData() {
        TaiKhoan tk = taiKhoanDataSource.layTheoId(userId);
        if (tk != null) {
            tvUserFullName.setText(tk.getHoTen());
            tvAvatarInitial.setText(!TextUtils.isEmpty(tk.getHoTen()) ? String.valueOf(tk.getHoTen().charAt(0)).toUpperCase() : "U");
            tvUserRole.setText("QUANLY".equals(tk.getVaiTro()) ? "CHỦ NHÀ TRỌ / QUẢN LÝ" : "KHÁCH THUÊ PHÒNG");
            etFullName.setText(tk.getHoTen());
            etPhone.setText(tk.getSoDienThoai());
        }
    }

    private void setupListeners() {
        btnBack.setOnClickListener(v -> finish());
        btnUpdateProfile.setOnClickListener(v -> handleUpdateProfile());
        btnChangePassword.setOnClickListener(v -> {
            Intent intent = new Intent(this, DoiMatKhauActivity.class);
            startActivity(intent);
        });
        btnLogout.setOnClickListener(v -> handleLogout());
    }

    private void handleUpdateProfile() {
        String fullName = etFullName.getText() != null ? etFullName.getText().toString().trim() : "";
        String phone = etPhone.getText() != null ? etPhone.getText().toString().trim() : "";

        tilFullName.setError(null);
        tilPhone.setError(null);

        if (TextUtils.isEmpty(fullName)) {
            tilFullName.setError("Vui lòng nhập họ và tên");
            etFullName.requestFocus();
            return;
        }

        if (TextUtils.isEmpty(phone) || !phone.matches("0\\d{9}")) {
            tilPhone.setError("Số điện thoại không hợp lệ (gồm 10 số, bắt đầu bằng 0)");
            etPhone.requestFocus();
            return;
        }

        TaiKhoan existing = taiKhoanDataSource.layTheoSoDienThoai(phone);
        if (existing != null && existing.getId() != userId) {
            tilPhone.setError("Số điện thoại này đã được sử dụng bởi tài khoản khác");
            etPhone.requestFocus();
            return;
        }

        boolean ok = taiKhoanDataSource.capNhatThongTin(userId, fullName, phone);
        if (ok) {
            sessionManager.capNhatThongTin(fullName, phone);
            KhachThueDataSource ktDataSource = new KhachThueDataSource(this);
            KhachThue kt = ktDataSource.layTheoIdTaiKhoan(userId);
            if (kt != null) {
                kt.setHoVaTen(fullName);
                kt.setSoDienThoai(phone);
                ktDataSource.capNhat(kt);
            }
            tvUserFullName.setText(fullName);
            tvAvatarInitial.setText(!TextUtils.isEmpty(fullName) ? String.valueOf(fullName.charAt(0)).toUpperCase() : "U");
            Toast.makeText(this, "Cập nhật hồ sơ thành công!", Toast.LENGTH_SHORT).show();
        } else {
            Toast.makeText(this, "Cập nhật thất bại, vui lòng thử lại!", Toast.LENGTH_SHORT).show();
        }
    }

    private void handleLogout() {
        sessionManager.dangXuat();
        Intent intent = new Intent(this, DangNhapActivity.class);
        intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
        startActivity(intent);
        finish();
    }
}
