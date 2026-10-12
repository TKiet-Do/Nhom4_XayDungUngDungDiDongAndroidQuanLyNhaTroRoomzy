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

public class XacThucOtpActivity extends AppCompatActivity {

    private TextInputEditText etOtp;
    private TextInputLayout tilOtp;
    private MaterialButton btnVerify;
    private ImageButton btnBack;
    private TextView tvPhoneInfo;
    private TaiKhoanDAO taiKhoanDAO;
    private int userId;
    private String phone;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_xac_thuc_otp);

        taiKhoanDAO = new TaiKhoanDAO(this);
        userId = getIntent().getIntExtra("user_id", -1);
        phone = getIntent().getStringExtra("phone");

        initViews();
        setupListeners();
    }

    private void initViews() {
        etOtp = findViewById(R.id.etOtp);
        tilOtp = findViewById(R.id.tilOtp);
        btnVerify = findViewById(R.id.btnVerify);
        btnBack = findViewById(R.id.btnBack);
        tvPhoneInfo = findViewById(R.id.tvPhoneInfo);

        if (!TextUtils.isEmpty(phone)) {
            tvPhoneInfo.setText("Mã xác thực đã được gửi tới số " + phone + ". Mã có hiệu lực trong 5 phút.");
        }
    }

    private void setupListeners() {
        btnBack.setOnClickListener(v -> finish());
        btnVerify.setOnClickListener(v -> handleVerify());
    }

    private void handleVerify() {
        String otp = etOtp.getText() != null ? etOtp.getText().toString().trim() : "";
        tilOtp.setError(null);

        if (TextUtils.isEmpty(otp) || otp.length() != 6) {
            tilOtp.setError("Vui lòng nhập đúng mã OTP gồm 6 chữ số");
            etOtp.requestFocus();
            return;
        }

        boolean isValid = taiKhoanDAO.xacThucOtp(userId, otp);
        if (isValid) {
            Toast.makeText(this, "Xác minh OTP thành công!", Toast.LENGTH_SHORT).show();

            Intent intent = new Intent(this, DatLaiMatKhauActivity.class);
            intent.putExtra("user_id", userId);
            startActivity(intent);
            finish();
        } else {
            tilOtp.setError("Mã OTP không chính xác hoặc đã hết thời hạn hiệu lực (5 phút)");
            etOtp.requestFocus();
        }
    }
}
