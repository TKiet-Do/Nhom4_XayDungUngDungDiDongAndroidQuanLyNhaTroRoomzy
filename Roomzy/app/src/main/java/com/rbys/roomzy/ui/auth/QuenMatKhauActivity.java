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
import android.widget.Toast;

import com.google.android.material.button.MaterialButton;
import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import java.util.Random;

public class QuenMatKhauActivity extends BaseActivity {

    private TextInputEditText etPhone;
    private TextInputLayout tilPhone;
    private MaterialButton btnSendOtp;
    private ImageButton btnBack;
    private TaiKhoanDataSource taiKhoanDataSource;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_quen_mat_khau);

        taiKhoanDataSource = new TaiKhoanDataSource(this);

        initViews();
        setupListeners();
    }

    private void initViews() {
        etPhone = findViewById(R.id.etPhone);
        tilPhone = findViewById(R.id.tilPhone);
        btnSendOtp = findViewById(R.id.btnSendOtp);
        btnBack = findViewById(R.id.btnBack);
    }

    private void setupListeners() {
        btnBack.setOnClickListener(v -> finish());
        btnSendOtp.setOnClickListener(v -> handleSendOtp());
    }

    private void handleSendOtp() {
        String phone = etPhone.getText() != null ? etPhone.getText().toString().trim() : "";
        tilPhone.setError(null);

        if (TextUtils.isEmpty(phone)) {
            tilPhone.setError("Vui lòng nhập số điện thoại");
            etPhone.requestFocus();
            return;
        }

        TaiKhoan tk = taiKhoanDataSource.layTheoSoDienThoai(phone);
        if (tk == null) {
            tilPhone.setError("Số điện thoại chưa được đăng ký trong hệ thống");
            etPhone.requestFocus();
            return;
        }

        String otp = String.format(Locale.getDefault(), "%06d", new Random().nextInt(1000000));
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.getDefault());
        String currentTime = sdf.format(new Date());

        boolean updated = taiKhoanDataSource.capNhatOtp(tk.getId(), otp, currentTime);
        if (updated) {
            Toast.makeText(this, "Mã OTP thử nghiệm của bạn là: " + otp, Toast.LENGTH_LONG).show();

            Intent intent = new Intent(this, XacThucOtpActivity.class);
            Bundle bundle = new Bundle();
            bundle.putInt("user_id", tk.getId());
            bundle.putString("phone", phone);
            bundle.putSerializable("taiKhoan", tk);
            intent.putExtras(bundle);
            startActivity(intent);
            finish();
        } else {
            Toast.makeText(this, "Không thể khởi tạo mã OTP, vui lòng thử lại!", Toast.LENGTH_SHORT).show();
        }
    }
}
