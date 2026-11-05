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
import android.widget.TextView;
import android.widget.Toast;

import com.google.android.material.button.MaterialButton;
import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;

public class DangNhapActivity extends BaseActivity {

    private TextInputEditText etUsername, etPassword;
    private TextInputLayout tilUsername, tilPassword;
    private MaterialButton btnLogin;
    private TextView tvForgotPassword, tvRegister;
    private TaiKhoanDataSource taiKhoanDataSource;
    private SessionManager sessionManager;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_dang_nhap);

        sessionManager = new SessionManager(this);
        taiKhoanDataSource = new TaiKhoanDataSource(this);

        initViews();
        setupListeners();
    }

    private void initViews() {
        etUsername = findViewById(R.id.etUsername);
        etPassword = findViewById(R.id.etPassword);
        tilUsername = findViewById(R.id.tilUsername);
        tilPassword = findViewById(R.id.tilPassword);
        btnLogin = findViewById(R.id.btnLogin);
        tvForgotPassword = findViewById(R.id.tvForgotPassword);
        tvRegister = findViewById(R.id.tvRegister);
    }

    private void setupListeners() {
        btnLogin.setOnClickListener(v -> handleLogin());
        tvRegister.setOnClickListener(v -> {
            Intent intent = new Intent(DangNhapActivity.this, DangKyActivity.class);
            startActivity(intent);
        });
        tvForgotPassword.setOnClickListener(v -> {
            Intent intent = new Intent(DangNhapActivity.this, QuenMatKhauActivity.class);
            startActivity(intent);
        });
    }

    private void handleLogin() {
        String username = etUsername.getText() != null ? etUsername.getText().toString().trim() : "";
        String password = etPassword.getText() != null ? etPassword.getText().toString().trim() : "";

        tilUsername.setError(null);
        tilPassword.setError(null);

        if (TextUtils.isEmpty(username)) {
            tilUsername.setError("Vui lòng nhập tên đăng nhập hoặc số điện thoại");
            etUsername.requestFocus();
            return;
        }

        if (TextUtils.isEmpty(password)) {
            tilPassword.setError("Vui lòng nhập mật khẩu");
            etPassword.requestFocus();
            return;
        }

        TaiKhoan tk = taiKhoanDataSource.dangNhap(username, password);
        if (tk == null && username.matches("\\d{10}")) {
            TaiKhoan tkPhone = taiKhoanDataSource.layTheoSoDienThoai(username);
            if (tkPhone != null) {
                tk = taiKhoanDataSource.dangNhap(tkPhone.getTenDangNhap(), password);
            }
        }

        if (tk == null) {
            Toast.makeText(this, "Tên đăng nhập hoặc mật khẩu không chính xác", Toast.LENGTH_SHORT).show();
            return;
        }

        sessionManager.luuPhienDangNhap(tk.getId(), tk.getTenDangNhap(), tk.getHoTen(), tk.getVaiTro(), tk.getSoDienThoai());

        if (!"QUANLY".equals(tk.getVaiTro())) {
            KhachThueDataSource khachThueDataSource = new KhachThueDataSource(this);
            KhachThue kt = khachThueDataSource.layTheoIdTaiKhoan(tk.getId());
            if (kt == null && tk.getSoDienThoai() != null && !tk.getSoDienThoai().isEmpty()) {
                kt = khachThueDataSource.layTheoSoDienThoai(tk.getSoDienThoai());
                if (kt != null) {
                    khachThueDataSource.lienKetTaiKhoan(kt.getId(), tk.getId());
                }
            }
            if (kt == null) {
                KhachThue newKt = new KhachThue();
                newKt.setIdTaiKhoan(tk.getId());
                newKt.setHoVaTen(tk.getHoTen());
                newKt.setSoDienThoai(tk.getSoDienThoai() != null ? tk.getSoDienThoai() : "0900000000");
                newKt.setSoCccd("079" + String.format(java.util.Locale.getDefault(), "%09d", tk.getId()));
                newKt.setQueQuan("Chưa cập nhật");
                newKt.setNgaySinh("2000-01-01");
                khachThueDataSource.them(newKt);
            }
        }

        Toast.makeText(this, "Đăng nhập thành công! Xin chào " + tk.getHoTen(), Toast.LENGTH_SHORT).show();

        Intent intent;
        Bundle bundle = new Bundle();
        bundle.putSerializable("taiKhoan", tk);

        if (sessionManager.laQuanLy()) {
            intent = new Intent(this, ManagerDashboardActivity.class);
        } else {
            intent = new Intent(this, NguoiThueTrangChuActivity.class);
        }
        intent.putExtras(bundle);
        intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
        startActivity(intent);
        finish();
    }
}
