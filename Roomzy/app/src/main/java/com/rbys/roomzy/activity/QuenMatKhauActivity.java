package com.rbys.roomzy.activity;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.widget.ImageButton;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.button.MaterialButton;
import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;
import com.rbys.roomzy.R;
import com.rbys.roomzy.dao.TaiKhoanDAO;
import com.rbys.roomzy.model.TaiKhoan;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import java.util.Random;

public class QuenMatKhauActivity extends AppCompatActivity {

    private TextInputEditText etPhone;
    private TextInputLayout tilPhone;
    private MaterialButton btnSendOtp;
    private ImageButton btnBack;
    private TaiKhoanDAO taiKhoanDAO;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_quen_mat_khau);

        taiKhoanDAO = new TaiKhoanDAO(this);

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

        TaiKhoan tk = taiKhoanDAO.layTheoSoDienThoai(phone);
        if (tk == null) {
            tilPhone.setError("Số điện thoại chưa được đăng ký trong hệ thống");
            etPhone.requestFocus();
            return;
        }

        String otp = String.format(Locale.getDefault(), "%06d", new Random().nextInt(1000000));
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.getDefault());
        String currentTime = sdf.format(new Date());

        boolean updated = taiKhoanDAO.capNhatOtp(tk.getId(), otp, currentTime);
        if (updated) {
            Toast.makeText(this, "Mã OTP thử nghiệm của bạn là: " + otp, Toast.LENGTH_LONG).show();

            Intent intent = new Intent(this, XacThucOtpActivity.class);
            intent.putExtra("user_id", tk.getId());
            intent.putExtra("phone", phone);
            startActivity(intent);
            finish();
        } else {
            Toast.makeText(this, "Không thể khởi tạo mã OTP, vui lòng thử lại!", Toast.LENGTH_SHORT).show();
        }
    }
}
