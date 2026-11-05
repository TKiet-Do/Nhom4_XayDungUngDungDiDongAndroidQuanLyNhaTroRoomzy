package com.rbys.roomzy.ui.auth;

import com.rbys.roomzy.R;
import com.rbys.roomzy.ui.BaseActivity;
import com.rbys.roomzy.model.*;
import com.rbys.roomzy.data.*;
import com.rbys.roomzy.util.SessionManager;
import com.rbys.roomzy.ui.manager.ManagerDashboardActivity;
import com.rbys.roomzy.ui.tenant.NguoiThueTrangChuActivity;


import android.os.Bundle;
import android.text.TextUtils;
import android.widget.ImageButton;
import android.widget.TextView;
import android.widget.Toast;

import com.google.android.material.button.MaterialButton;
import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;

public class DangKyActivity extends BaseActivity {

    private TextInputEditText etFullName, etPhone, etUsername, etPassword, etConfirmPassword;
    private TextInputLayout tilFullName, tilPhone, tilUsername, tilPassword, tilConfirmPassword;
    private MaterialButton btnRegister;
    private ImageButton btnBack;
    private TextView tvLogin;
    private TaiKhoanDataSource taiKhoanDataSource;
    private KhachThueDataSource khachThueDataSource;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_dang_ky);

        taiKhoanDataSource = new TaiKhoanDataSource(this);
        khachThueDataSource = new KhachThueDataSource(this);

        initViews();
        setupListeners();
    }

    private void initViews() {
        etFullName = findViewById(R.id.etFullName);
        etPhone = findViewById(R.id.etPhone);
        etUsername = findViewById(R.id.etUsername);
        etPassword = findViewById(R.id.etPassword);
        etConfirmPassword = findViewById(R.id.etConfirmPassword);

        tilFullName = findViewById(R.id.tilFullName);
        tilPhone = findViewById(R.id.tilPhone);
        tilUsername = findViewById(R.id.tilUsername);
        tilPassword = findViewById(R.id.tilPassword);
        tilConfirmPassword = findViewById(R.id.tilConfirmPassword);

        btnRegister = findViewById(R.id.btnRegister);
        btnBack = findViewById(R.id.btnBack);
        tvLogin = findViewById(R.id.tvLogin);
    }

    private void setupListeners() {
        btnBack.setOnClickListener(v -> finish());
        tvLogin.setOnClickListener(v -> finish());
        btnRegister.setOnClickListener(v -> handleRegister());
    }

    private void handleRegister() {
        String fullName = etFullName.getText() != null ? etFullName.getText().toString().trim() : "";
        String phone = etPhone.getText() != null ? etPhone.getText().toString().trim() : "";
        String username = etUsername.getText() != null ? etUsername.getText().toString().trim() : "";
        String password = etPassword.getText() != null ? etPassword.getText().toString().trim() : "";
        String confirmPassword = etConfirmPassword.getText() != null ? etConfirmPassword.getText().toString().trim() : "";

        tilFullName.setError(null);
        tilPhone.setError(null);
        tilUsername.setError(null);
        tilPassword.setError(null);
        tilConfirmPassword.setError(null);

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

        if (TextUtils.isEmpty(username) || username.length() < 4) {
            tilUsername.setError("Tên đăng nhập phải có ít nhất 4 ký tự");
            etUsername.requestFocus();
            return;
        }

        if (taiKhoanDataSource.kiemTraTonTai(username)) {
            tilUsername.setError("Tên đăng nhập đã tồn tại trong hệ thống");
            etUsername.requestFocus();
            return;
        }

        if (taiKhoanDataSource.kiemTraSoDienThoaiTonTai(phone)) {
            tilPhone.setError("Số điện thoại này đã được đăng ký tài khoản");
            etPhone.requestFocus();
            return;
        }

        if (TextUtils.isEmpty(password) || password.length() < 8) {
            tilPassword.setError("Mật khẩu phải có ít nhất 8 ký tự");
            etPassword.requestFocus();
            return;
        }

        if (!password.matches("^(?=.*[a-z])(?=.*[A-Z])(?=.*\\d).+$")) {
            tilPassword.setError("Mật khẩu phải chứa ít nhất một chữ hoa, một chữ thường và một chữ số");
            etPassword.requestFocus();
            return;
        }

        if (!password.equals(confirmPassword)) {
            tilConfirmPassword.setError("Mật khẩu xác nhận không khớp");
            etConfirmPassword.requestFocus();
            return;
        }

        int totalAccounts = taiKhoanDataSource.demTongTaiKhoan();
        String vaiTro = (totalAccounts == 0) ? "QUANLY" : "NGUOITHUE";
        TaiKhoan tk = new TaiKhoan(username, password, fullName, phone, vaiTro);

        long result = taiKhoanDataSource.dangKy(tk);
        if (result > 0) {
            if ("NGUOITHUE".equals(vaiTro)) {
                KhachThue existing = khachThueDataSource.layTheoSoDienThoai(phone);
                if (existing != null) {
                    khachThueDataSource.lienKetTaiKhoan(existing.getId(), (int) result);
                } else {
                    KhachThue newKt = new KhachThue();
                    newKt.setIdTaiKhoan((int) result);
                    newKt.setHoVaTen(fullName);
                    newKt.setSoDienThoai(phone);
                    newKt.setSoCccd("079" + String.format(java.util.Locale.getDefault(), "%09d", result));
                    newKt.setQueQuan("Chưa cập nhật");
                    newKt.setNgaySinh("2000-01-01");
                    khachThueDataSource.them(newKt);
                }
            }
            String toastMsg = "QUANLY".equals(vaiTro) ? "Đăng ký tài khoản Quản lý thành công! Vui lòng đăng nhập." : "Đăng ký tài khoản thành công! Vui lòng đăng nhập.";
            Toast.makeText(this, toastMsg, Toast.LENGTH_LONG).show();
            finish();
        } else if (result == -1) {
            tilUsername.setError("Tên đăng nhập đã được sử dụng");
        } else if (result == -2) {
            tilPhone.setError("Số điện thoại đã được đăng ký");
        } else {
            Toast.makeText(this, "Đăng ký thất bại, vui lòng thử lại!", Toast.LENGTH_SHORT).show();
        }
    }
}
