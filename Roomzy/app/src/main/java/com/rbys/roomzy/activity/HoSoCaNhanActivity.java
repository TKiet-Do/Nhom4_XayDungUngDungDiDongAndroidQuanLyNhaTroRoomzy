package com.rbys.roomzy.activity;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.widget.ImageButton;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.button.MaterialButton;
import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;
import com.rbys.roomzy.R;
import com.rbys.roomzy.dao.TaiKhoanDAO;
import com.rbys.roomzy.model.TaiKhoan;
import com.rbys.roomzy.utils.SessionManager;

public class HoSoCaNhanActivity extends AppCompatActivity {

    private TextView tvAvatarInitial, tvUserFullName, tvUserRole;
    private TextInputEditText etFullName, etPhone;
    private TextInputLayout tilFullName, tilPhone;
    private MaterialButton btnUpdateProfile, btnChangePassword, btnLogout;
    private ImageButton btnBack;
    private TaiKhoanDAO taiKhoanDAO;
    private SessionManager sessionManager;
    private int userId;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_ho_so_ca_nhan);

        sessionManager = new SessionManager(this);
        taiKhoanDAO = new TaiKhoanDAO(this);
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
        TaiKhoan tk = taiKhoanDAO.layTheoId(userId);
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

        TaiKhoan existing = taiKhoanDAO.layTheoSoDienThoai(phone);
        if (existing != null && existing.getId() != userId) {
            tilPhone.setError("Số điện thoại này đã được sử dụng bởi tài khoản khác");
            etPhone.requestFocus();
            return;
        }

        boolean ok = taiKhoanDAO.capNhatThongTin(userId, fullName, phone);
        if (ok) {
            sessionManager.capNhatThongTin(fullName, phone);
            tvUserFullName.setText(fullName);
            tvAvatarInitial.setText(String.valueOf(fullName.charAt(0)).toUpperCase());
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
