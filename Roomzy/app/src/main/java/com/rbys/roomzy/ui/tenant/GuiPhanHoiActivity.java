package com.rbys.roomzy.ui.tenant;

import com.rbys.roomzy.R;
import com.rbys.roomzy.ui.BaseActivity;
import com.rbys.roomzy.model.*;
import com.rbys.roomzy.data.*;
import com.rbys.roomzy.adapter.*;
import com.rbys.roomzy.util.SessionManager;
import com.rbys.roomzy.ui.auth.HoSoCaNhanActivity;
import com.rbys.roomzy.ui.auth.DangNhapActivity;
import com.rbys.roomzy.ui.manager.ChiTietHoaDonActivity;


import android.os.Bundle;
import android.text.TextUtils;
import android.widget.ImageButton;
import android.widget.TextView;
import android.widget.Toast;

import com.google.android.material.button.MaterialButton;
import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

public class GuiPhanHoiActivity extends BaseActivity {

    private ImageButton btnBack;
    private TextView tvRoomInfo;
    private TextInputEditText etTitle, etContent;
    private TextInputLayout tilTitle, tilContent;
    private MaterialButton btnSubmit;

    private PhanHoiDataSource phanHoiDataSource;
    private KhachThueDataSource khachThueDataSource;
    private HopDongDataSource hopDongDataSource;
    private SessionManager sessionManager;

    private int roomId = -1;
    private int tenantId = -1;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_gui_phan_hoi);

        sessionManager = new SessionManager(this);
        phanHoiDataSource = new PhanHoiDataSource(this);
        khachThueDataSource = new KhachThueDataSource(this);
        hopDongDataSource = new HopDongDataSource(this);

        roomId = getIntent().getIntExtra("room_id", -1);
        tenantId = getIntent().getIntExtra("tenant_id", -1);

        initViews();
        loadInfo();
        setupListeners();
    }

    private void initViews() {
        btnBack = findViewById(R.id.btnBack);
        tvRoomInfo = findViewById(R.id.tvRoomInfo);
        etTitle = findViewById(R.id.etTitle);
        etContent = findViewById(R.id.etContent);
        tilTitle = findViewById(R.id.tilTitle);
        tilContent = findViewById(R.id.tilContent);
        btnSubmit = findViewById(R.id.btnSubmit);
    }

    private void loadInfo() {
        if (tenantId <= 0) {
            KhachThue kt = khachThueDataSource.layTheoIdTaiKhoan(sessionManager.getUserId());
            if (kt != null) {
                tenantId = kt.getId();
                HopDong hd = hopDongDataSource.layTheoKhachThue(tenantId);
                if (hd != null) {
                    roomId = hd.getIdPhong();
                    tvRoomInfo.setText("Báo sự cố cho: Phòng " + hd.getTenPhong());
                }
            }
        }
    }

    private void setupListeners() {
        btnBack.setOnClickListener(v -> finish());
        btnSubmit.setOnClickListener(v -> handleSubmit());
    }

    private void handleSubmit() {
        if (roomId <= 0 || tenantId <= 0) {
            Toast.makeText(this, "Không xác định được phòng thuê của bạn để gửi phản ánh!", Toast.LENGTH_SHORT).show();
            return;
        }

        String title = etTitle.getText() != null ? etTitle.getText().toString().trim() : "";
        String content = etContent.getText() != null ? etContent.getText().toString().trim() : "";

        tilTitle.setError(null);
        tilContent.setError(null);

        if (TextUtils.isEmpty(title)) {
            tilTitle.setError("Vui lòng nhập tóm tắt sự cố");
            etTitle.requestFocus();
            return;
        }

        if (TextUtils.isEmpty(content)) {
            tilContent.setError("Vui lòng mô tả chi tiết tình trạng sự cố");
            etContent.requestFocus();
            return;
        }

        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.getDefault());

        PhanHoi ph = new PhanHoi();
        ph.setIdPhong(roomId);
        ph.setIdKhachThue(tenantId);
        ph.setTieuDe(title);
        ph.setNoiDung(content);
        ph.setNgayGui(sdf.format(new Date()));
        ph.setTrangThaiXuLy("CHO_XU_LY");

        long id = phanHoiDataSource.them(ph);
        if (id > 0) {
            Toast.makeText(this, "Đã gửi phiếu báo hỏng tới quản lý thành công!", Toast.LENGTH_LONG).show();
            finish();
        } else {
            Toast.makeText(this, "Gửi thất bại, vui lòng thử lại!", Toast.LENGTH_SHORT).show();
        }
    }
}
