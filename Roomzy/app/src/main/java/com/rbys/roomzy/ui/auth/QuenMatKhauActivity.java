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
        String input = etPhone.getText() != null ? etPhone.getText().toString().trim() : "";
        tilPhone.setError(null);

        if (TextUtils.isEmpty(input)) {
            tilPhone.setError("Vui lòng nhập Email hoặc Số điện thoại");
            etPhone.requestFocus();
            return;
        }

        TaiKhoan tk = taiKhoanDataSource.layTheoEmailHoacSoDienThoai(input);
        if (tk == null) {
            tilPhone.setError("Không tìm thấy tài khoản với Email hoặc Số điện thoại này");
            etPhone.requestFocus();
            return;
        }

        String recipientEmail = tk.getEmail();
        if (TextUtils.isEmpty(recipientEmail)) {
            if (input.contains("@")) {
                recipientEmail = input;
            } else {
                tilPhone.setError("Tài khoản chưa có Email để nhận OTP. Vui lòng nhập địa chỉ Email!");
                return;
            }
        }

        btnSendOtp.setEnabled(false);
        btnSendOtp.setText("ĐANG GỬI EMAIL...");

        String otp = String.format(Locale.getDefault(), "%06d", new Random().nextInt(1000000));
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.getDefault());
        String currentTime = sdf.format(new Date());

        boolean updated = taiKhoanDataSource.capNhatOtp(tk.getId(), otp, currentTime);
        if (!updated) {
            btnSendOtp.setEnabled(true);
            btnSendOtp.setText("GỬI MÃ XÁC THỰC OTP");
            Toast.makeText(this, "Không thể khởi tạo mã OTP, vui lòng thử lại!", Toast.LENGTH_SHORT).show();
            return;
        }

        final String finalEmail = recipientEmail;
        com.rbys.roomzy.util.EmailHelper.sendOtpEmail(recipientEmail, otp, new com.rbys.roomzy.util.EmailHelper.EmailCallback() {
            @Override
            public void onSuccess() {
                if (isFinishing() || isDestroyed()) return;
                Toast.makeText(QuenMatKhauActivity.this, "Đã gửi mã OTP tới " + finalEmail, Toast.LENGTH_LONG).show();

                Intent intent = new Intent(QuenMatKhauActivity.this, XacThucOtpActivity.class);
                Bundle bundle = new Bundle();
                bundle.putInt("user_id", tk.getId());
                bundle.putString("phone", finalEmail);
                bundle.putSerializable("taiKhoan", tk);
                intent.putExtras(bundle);
                startActivity(intent);
                finish();
            }

            @Override
            public void onError(String errorMessage) {
                if (isFinishing() || isDestroyed()) return;
                btnSendOtp.setEnabled(true);
                btnSendOtp.setText("GỬI MÃ XÁC THỰC OTP");
                Toast.makeText(QuenMatKhauActivity.this, "Gửi mail thất bại: " + errorMessage + ". Mã OTP test: " + otp, Toast.LENGTH_LONG).show();

                Intent intent = new Intent(QuenMatKhauActivity.this, XacThucOtpActivity.class);
                Bundle bundle = new Bundle();
                bundle.putInt("user_id", tk.getId());
                bundle.putString("phone", finalEmail);
                bundle.putSerializable("taiKhoan", tk);
                intent.putExtras(bundle);
                startActivity(intent);
                finish();
            }
        });
    }
}
