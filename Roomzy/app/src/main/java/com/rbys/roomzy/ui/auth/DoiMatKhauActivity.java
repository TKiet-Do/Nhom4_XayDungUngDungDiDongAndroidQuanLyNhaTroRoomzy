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
import android.widget.Toast;

import com.google.android.material.button.MaterialButton;
import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;

public class DoiMatKhauActivity extends BaseActivity {

    private TextInputEditText etOldPassword, etNewPassword, etConfirmPassword;
    private TextInputLayout tilOldPassword, tilNewPassword, tilConfirmPassword;
    private MaterialButton btnChangePassword;
    private ImageButton btnBack;
    private TaiKhoanDataSource taiKhoanDataSource;
    private SessionManager sessionManager;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_doi_mat_khau);

        taiKhoanDataSource = new TaiKhoanDataSource(this);
        sessionManager = new SessionManager(this);

        initViews();
        setupListeners();
    }

    private void initViews() {
        etOldPassword = findViewById(R.id.etOldPassword);
        etNewPassword = findViewById(R.id.etNewPassword);
        etConfirmPassword = findViewById(R.id.etConfirmPassword);
        tilOldPassword = findViewById(R.id.tilOldPassword);
        tilNewPassword = findViewById(R.id.tilNewPassword);
        tilConfirmPassword = findViewById(R.id.tilConfirmPassword);
        btnChangePassword = findViewById(R.id.btnChangePassword);
        btnBack = findViewById(R.id.btnBack);
    }

    private void setupListeners() {
        btnBack.setOnClickListener(v -> finish());
        btnChangePassword.setOnClickListener(v -> handleChangePassword());
    }

    private void handleChangePassword() {
        String oldPassword = etOldPassword.getText() != null ? etOldPassword.getText().toString().trim() : "";
        String newPassword = etNewPassword.getText() != null ? etNewPassword.getText().toString().trim() : "";
        String confirmPassword = etConfirmPassword.getText() != null ? etConfirmPassword.getText().toString().trim() : "";

        tilOldPassword.setError(null);
        tilNewPassword.setError(null);
        tilConfirmPassword.setError(null);

        if (TextUtils.isEmpty(oldPassword)) {
            tilOldPassword.setError("Vui lòng nhập mật khẩu hiện tại");
            etOldPassword.requestFocus();
            return;
        }

        if (TextUtils.isEmpty(newPassword) || newPassword.length() < 8) {
            tilNewPassword.setError("Mật khẩu mới phải có ít nhất 8 ký tự");
            etNewPassword.requestFocus();
            return;
        }

        if (!newPassword.matches("^(?=.*[a-z])(?=.*[A-Z])(?=.*\\d).+$")) {
            tilNewPassword.setError("Mật khẩu phải chứa ít nhất một chữ hoa, một chữ thường và một chữ số");
            etNewPassword.requestFocus();
            return;
        }

        if (!newPassword.equals(confirmPassword)) {
            tilConfirmPassword.setError("Mật khẩu xác nhận không khớp");
            etConfirmPassword.requestFocus();
            return;
        }

        int userId = sessionManager.getUserId();
        boolean success = taiKhoanDataSource.doiMatKhau(userId, oldPassword, newPassword);
        if (success) {
            Toast.makeText(this, "Đổi mật khẩu thành công!", Toast.LENGTH_SHORT).show();
            finish();
        } else {
            tilOldPassword.setError("Mật khẩu hiện tại không đúng");
            etOldPassword.requestFocus();
        }
    }
}
