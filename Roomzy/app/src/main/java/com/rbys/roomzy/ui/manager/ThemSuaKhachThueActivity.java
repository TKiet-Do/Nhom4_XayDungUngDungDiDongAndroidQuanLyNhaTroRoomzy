package com.rbys.roomzy.ui.manager;

import com.rbys.roomzy.R;
import com.rbys.roomzy.ui.BaseActivity;
import com.rbys.roomzy.model.*;
import com.rbys.roomzy.data.*;
import com.rbys.roomzy.util.AppFormatUtils;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageButton;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AlertDialog;

import com.google.android.material.button.MaterialButton;
import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;

public class ThemSuaKhachThueActivity extends BaseActivity {

    private TextView tvTitle;
    private ImageButton btnBack;
    private TextInputEditText etFullName, etPhone, etCccd, etHometown, etBirthday;
    private TextInputLayout tilFullName, tilPhone, tilCccd;
    private MaterialButton btnSave, btnDelete;

    private KhachThueDataSource khachThueDataSource;
    private int tenantId = -1;
    private KhachThue currentTenant;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_them_sua_khach_thue);

        khachThueDataSource = new KhachThueDataSource(this);

        Bundle bundle = getIntent().getExtras();
        if (bundle != null) {
            tenantId = bundle.getInt("tenant_id", -1);
            if (bundle.containsKey("tenant")) {
                currentTenant = (KhachThue) bundle.getSerializable("tenant");
            }
        } else {
            tenantId = getIntent().getIntExtra("tenant_id", -1);
        }

        initViews();
        if (tenantId > 0 || currentTenant != null) {
            loadTenantData();
        }
        setupListeners();
    }

    private void initViews() {
        tvTitle = findViewById(R.id.tvTitle);
        btnBack = findViewById(R.id.btnBack);
        etFullName = findViewById(R.id.etFullName);
        etPhone = findViewById(R.id.etPhone);
        etCccd = findViewById(R.id.etCccd);
        etHometown = findViewById(R.id.etHometown);
        etBirthday = findViewById(R.id.etBirthday);
        tilFullName = findViewById(R.id.tilFullName);
        tilPhone = findViewById(R.id.tilPhone);
        tilCccd = findViewById(R.id.tilCccd);
        btnSave = findViewById(R.id.btnSave);
        btnDelete = findViewById(R.id.btnDelete);

        if (tenantId > 0 || currentTenant != null) {
            tvTitle.setText("Chỉnh sửa hồ sơ khách thuê");
            btnSave.setText("CẬP NHẬT HỒ SƠ");
            btnDelete.setVisibility(View.VISIBLE);
        } else {
            tvTitle.setText("Thêm khách thuê mới");
            btnSave.setText("LƯU HỒ SƠ MỚI");
            btnDelete.setVisibility(View.GONE);
        }
    }

    private void loadTenantData() {
        if (currentTenant == null && tenantId > 0) {
            currentTenant = khachThueDataSource.layTheoId(tenantId);
        }
        if (currentTenant != null) {
            tenantId = currentTenant.getId();
            etFullName.setText(currentTenant.getHoVaTen());
            etPhone.setText(currentTenant.getSoDienThoai());
            etCccd.setText(currentTenant.getSoCccd());
            etHometown.setText(currentTenant.getQueQuan());
            etBirthday.setText(AppFormatUtils.formatDate(currentTenant.getNgaySinh()));
        } else if (tenantId > 0) {
            Toast.makeText(this, "Không tìm thấy hồ sơ khách thuê!", Toast.LENGTH_SHORT).show();
            finish();
        }
    }

    private void setupListeners() {
        btnBack.setOnClickListener(v -> finish());
        btnSave.setOnClickListener(v -> handleSave());
        btnDelete.setOnClickListener(v -> handleDelete());
    }

    private void handleSave() {
        String fullName = etFullName.getText() != null ? etFullName.getText().toString().trim() : "";
        String phone = etPhone.getText() != null ? etPhone.getText().toString().trim() : "";
        String cccd = etCccd.getText() != null ? etCccd.getText().toString().trim() : "";
        String hometown = etHometown.getText() != null ? etHometown.getText().toString().trim() : "";
        String birthday = etBirthday.getText() != null ? etBirthday.getText().toString().trim() : "";

        tilFullName.setError(null);
        tilPhone.setError(null);
        tilCccd.setError(null);

        if (TextUtils.isEmpty(fullName)) {
            tilFullName.setError("Vui lòng nhập họ và tên khách thuê");
            etFullName.requestFocus();
            return;
        }

        if (TextUtils.isEmpty(phone) || !phone.matches("0\\d{9}")) {
            tilPhone.setError("Số điện thoại không hợp lệ (10 số, bắt đầu bằng 0)");
            etPhone.requestFocus();
            return;
        }

        if (TextUtils.isEmpty(cccd) || !cccd.matches("\\d{12}")) {
            tilCccd.setError("Số CCCD phải gồm đúng 12 chữ số");
            etCccd.requestFocus();
            return;
        }

        if (khachThueDataSource.kiemTraCccdTonTai(cccd, tenantId)) {
            tilCccd.setError("Số CCCD này đã tồn tại trong hệ thống!");
            etCccd.requestFocus();
            return;
        }

        birthday = AppFormatUtils.toIsoDate(birthday);

        if (tenantId > 0) {
            if (currentTenant == null) {
                currentTenant = khachThueDataSource.layTheoId(tenantId);
            }
            if (currentTenant == null) {
                Toast.makeText(this, "Hồ sơ khách thuê không tồn tại!", Toast.LENGTH_SHORT).show();
                finish();
                return;
            }

            currentTenant.setHoVaTen(fullName);
            currentTenant.setSoDienThoai(phone);
            currentTenant.setSoCccd(cccd);
            currentTenant.setQueQuan(hometown);
            currentTenant.setNgaySinh(birthday);

            boolean ok = khachThueDataSource.capNhat(currentTenant);
            if (ok) {
                Toast.makeText(this, "Cập nhật hồ sơ thành công!", Toast.LENGTH_SHORT).show();
                finish();
            } else {
                Toast.makeText(this, "Cập nhật thất bại, vui lòng kiểm tra lại!", Toast.LENGTH_SHORT).show();
            }
        } else {
            KhachThue kt = new KhachThue(0, fullName, phone, cccd, hometown, birthday);
            long id = khachThueDataSource.them(kt);
            if (id > 0) {
                Toast.makeText(this, "Thêm khách thuê thành công!", Toast.LENGTH_SHORT).show();
                finish();
            } else {
                tilCccd.setError("Số CCCD đã tồn tại trong hệ thống!");
            }
        }
    }

    private void handleDelete() {
        if (isFinishing() || isDestroyed()) return;
        if (tenantId <= 0) return;

        if (khachThueDataSource.coHopDongHieuLuc(tenantId)) {
            new AlertDialog.Builder(this)
                    .setTitle("Không thể xóa khách thuê")
                    .setMessage("Khách thuê này đang đứng tên hợp đồng có hiệu lực. Bạn phải thanh lý hợp đồng trước khi xóa hồ sơ!")
                    .setPositiveButton("Đã hiểu", null)
                    .show();
            return;
        }

        new AlertDialog.Builder(this)
                .setTitle("Xác nhận xóa")
                .setMessage("Bạn có chắc chắn muốn xóa hồ sơ khách thuê này?")
                .setPositiveButton("Xóa", (dialog, which) -> {
                    boolean ok = khachThueDataSource.xoa(tenantId);
                    if (ok) {
                        Toast.makeText(this, "Đã xóa hồ sơ khách thuê!", Toast.LENGTH_SHORT).show();
                        finish();
                    } else {
                        Toast.makeText(this, "Không thể xóa do ràng buộc dữ liệu!", Toast.LENGTH_SHORT).show();
                    }
                })
                .setNegativeButton("Hủy", null)
                .show();
    }
}
