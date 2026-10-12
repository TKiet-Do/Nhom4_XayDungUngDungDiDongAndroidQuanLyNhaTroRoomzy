package com.rbys.roomzy.activity;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.widget.TextView;
import android.widget.Toast;



import com.google.android.material.button.MaterialButton;
import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;
import com.rbys.roomzy.R;
import com.rbys.roomzy.dao.TaiKhoanDAO;
import com.rbys.roomzy.model.TaiKhoan;
import com.rbys.roomzy.utils.SessionManager;
import com.rbys.roomzy.activity.GiaoDienChuTro.ManagerDashboardActivity;
import com.rbys.roomzy.activity.GiaoDienNguoiThue.NguoiThueTrangChuActivity;

public class DangNhapActivity extends BaseActivity {

    private TextInputEditText etUsername, etPassword;
    private TextInputLayout tilUsername, tilPassword;
    private MaterialButton btnLogin;
    private TextView tvForgotPassword, tvRegister;
    private TaiKhoanDAO taiKhoanDAO;
    private SessionManager sessionManager;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_dang_nhap);

        sessionManager = new SessionManager(this);
        taiKhoanDAO = new TaiKhoanDAO(this);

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

        TaiKhoan tk = taiKhoanDAO.dangNhap(username, password);
        if (tk == null && username.matches("\\d{10}")) {
            TaiKhoan tkPhone = taiKhoanDAO.layTheoSoDienThoai(username);
            if (tkPhone != null) {
                tk = taiKhoanDAO.dangNhap(tkPhone.getTenDangNhap(), password);
            }
        }

        if (tk == null) {
            Toast.makeText(this, "Tên đăng nhập hoặc mật khẩu không chính xác", Toast.LENGTH_SHORT).show();
            return;
        }

        sessionManager.luuPhienDangNhap(tk.getId(), tk.getTenDangNhap(), tk.getHoTen(), tk.getVaiTro(), tk.getSoDienThoai());

        Toast.makeText(this, "Đăng nhập thành công! Xin chào " + tk.getHoTen(), Toast.LENGTH_SHORT).show();

        Intent intent;
        if (sessionManager.laQuanLy()) {
            intent = new Intent(this, ManagerDashboardActivity.class);
        } else {
            intent = new Intent(this, NguoiThueTrangChuActivity.class);
        }
        intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
        startActivity(intent);
        finish();
    }
}
