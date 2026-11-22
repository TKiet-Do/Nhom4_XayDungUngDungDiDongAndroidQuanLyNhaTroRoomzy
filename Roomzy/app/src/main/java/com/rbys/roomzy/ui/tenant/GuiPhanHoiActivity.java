package com.rbys.roomzy.ui.tenant;

import com.rbys.roomzy.R;
import com.rbys.roomzy.ui.BaseActivity;
import com.rbys.roomzy.model.*;
import com.rbys.roomzy.data.*;
import com.rbys.roomzy.adapter.PhanHoiAdapter;
import com.rbys.roomzy.util.SessionManager;

import android.content.DialogInterface;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageButton;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AlertDialog;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.button.MaterialButton;
import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Locale;

public class GuiPhanHoiActivity extends BaseActivity {

    private ImageButton btnBack;
    private View layoutRoomSelector;
    private TextView tvRoomInfo;
    private TextInputEditText etTitle, etContent;
    private TextInputLayout tilTitle, tilContent;
    private MaterialButton btnSubmit;
    private MaterialButton btnTagElec, btnTagWater, btnTagAC, btnTagWifi, btnTagDoor;
    private RecyclerView rvFeedbackHistory;
    private TextView tvEmptyHistory;

    private PhanHoiDataSource phanHoiDataSource;
    private KhachThueDataSource khachThueDataSource;
    private HopDongDataSource hopDongDataSource;
    private PhongTroDataSource phongTroDataSource;
    private SessionManager sessionManager;
    private PhanHoiAdapter adapter;

    private int roomId = -1;
    private int tenantId = -1;
    private List<PhongTro> availableRooms = new ArrayList<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_gui_phan_hoi);

        sessionManager = new SessionManager(this);
        phanHoiDataSource = new PhanHoiDataSource(this);
        khachThueDataSource = new KhachThueDataSource(this);
        hopDongDataSource = new HopDongDataSource(this);
        phongTroDataSource = new PhongTroDataSource(this);

        roomId = getIntent().getIntExtra("room_id", -1);
        tenantId = getIntent().getIntExtra("tenant_id", -1);

        initViews();
        setupRecyclerView();
        loadInfo();
        setupListeners();
    }

    @Override
    protected void onResume() {
        super.onResume();
        loadHistory();
    }

    private void initViews() {
        btnBack = findViewById(R.id.btnBack);
        layoutRoomSelector = findViewById(R.id.layoutRoomSelector);
        tvRoomInfo = findViewById(R.id.tvRoomInfo);
        etTitle = findViewById(R.id.etTitle);
        etContent = findViewById(R.id.etContent);
        tilTitle = findViewById(R.id.tilTitle);
        tilContent = findViewById(R.id.tilContent);
        btnSubmit = findViewById(R.id.btnSubmit);

        btnTagElec = findViewById(R.id.btnTagElec);
        btnTagWater = findViewById(R.id.btnTagWater);
        btnTagAC = findViewById(R.id.btnTagAC);
        btnTagWifi = findViewById(R.id.btnTagWifi);
        btnTagDoor = findViewById(R.id.btnTagDoor);

        rvFeedbackHistory = findViewById(R.id.rvFeedbackHistory);
        tvEmptyHistory = findViewById(R.id.tvEmptyHistory);
    }

    private void setupRecyclerView() {
        if (rvFeedbackHistory != null) {
            rvFeedbackHistory.setLayoutManager(new LinearLayoutManager(this));
            adapter = new PhanHoiAdapter(new ArrayList<>(), null);
            rvFeedbackHistory.setAdapter(adapter);
        }
    }

    private void loadInfo() {
        resolveTenantId();
        resolveRoomId();
        updateRoomDisplay();
        loadHistory();
    }

    private void resolveTenantId() {
        if (tenantId <= 0) {
            KhachThue kt = khachThueDataSource.layTheoIdTaiKhoan(sessionManager.getUserId());
            if (kt == null) {
                String phone = sessionManager.getPhone();
                if (phone != null && !phone.isEmpty()) {
                    kt = khachThueDataSource.layTheoSoDienThoai(phone);
                    if (kt != null) {
                        khachThueDataSource.lienKetTaiKhoan(kt.getId(), sessionManager.getUserId());
                    }
                }
            }

            if (kt == null) {
                KhachThue newKt = new KhachThue();
                newKt.setIdTaiKhoan(sessionManager.getUserId());
                String fullName = sessionManager.getFullName();
                newKt.setHoVaTen(fullName != null && !fullName.isEmpty() ? fullName : "Khách thuê");
                String phone = sessionManager.getPhone();
                newKt.setSoDienThoai(phone != null && !phone.isEmpty() ? phone : "0900000000");
                newKt.setSoCccd("079" + String.format(Locale.getDefault(), "%09d", sessionManager.getUserId()));
                newKt.setQueQuan("Chưa cập nhật");
                newKt.setNgaySinh("2000-01-01");
                long newId = khachThueDataSource.them(newKt);
                if (newId > 0) {
                    newKt.setId((int) newId);
                    kt = newKt;
                }
            }

            if (kt != null) {
                tenantId = kt.getId();
            }
        }
    }

    private void resolveRoomId() {
        if (tenantId > 0) {
            HopDong hd = hopDongDataSource.layTheoKhachThue(tenantId);
            if (hd == null) {
                hd = hopDongDataSource.layHopDongGanNhatTheoKhachThue(tenantId);
            }
            if (hd != null) {
                roomId = hd.getIdPhong();
                return;
            }
        }

        if (roomId <= 0) {
            availableRooms = phongTroDataSource.layTatCaPhong();
            if (!availableRooms.isEmpty()) {
                roomId = availableRooms.get(0).getId();
            }
        }
    }

    private void updateRoomDisplay() {
        if (tvRoomInfo == null) return;
        boolean hasContract = tenantId > 0 && roomId > 0;
        HopDong hd = hasContract ? hopDongDataSource.layTheoKhachThue(tenantId) : null;
        if (hd == null && hasContract) {
            hd = hopDongDataSource.layHopDongGanNhatTheoKhachThue(tenantId);
        }
        boolean roomFromContract = hd != null && hd.getIdPhong() == roomId;
        if (layoutRoomSelector != null) {
            layoutRoomSelector.setClickable(!roomFromContract);
            layoutRoomSelector.setFocusable(!roomFromContract);
        }
        if (roomId > 0) {
            PhongTro pt = phongTroDataSource.layTheoId(roomId);
            if (pt != null) {
                String suffix = roomFromContract ? "" : " (Chạm để đổi)";
                tvRoomInfo.setText("Phòng " + pt.getSoPhong() + suffix);
                return;
            }
        }
        tvRoomInfo.setText("Chạm để chọn phòng gặp sự cố");
    }

    private void showRoomSelectionDialog() {
        if (isFinishing() || isDestroyed()) return;
        availableRooms = phongTroDataSource.layTatCaPhong();
        if (availableRooms == null || availableRooms.isEmpty()) {
            Toast.makeText(this, "Hệ thống chưa có danh sách phòng trọ", Toast.LENGTH_SHORT).show();
            return;
        }

        String[] roomNames = new String[availableRooms.size()];
        int selectedIndex = 0;
        for (int i = 0; i < availableRooms.size(); i++) {
            PhongTro p = availableRooms.get(i);
            roomNames[i] = "Phòng " + p.getSoPhong() + " - " + p.getTrangThai();
            if (p.getId() == roomId) {
                selectedIndex = i;
            }
        }

        new AlertDialog.Builder(this)
                .setTitle("Chọn phòng gặp sự cố")
                .setSingleChoiceItems(roomNames, selectedIndex, (dialog, which) -> {
                    PhongTro selected = availableRooms.get(which);
                    roomId = selected.getId();
                    updateRoomDisplay();
                    dialog.dismiss();
                })
                .setNegativeButton("Đóng", null)
                .show();
    }

    private void loadHistory() {
        if (adapter == null) return;
        if (tenantId > 0) {
            List<PhanHoi> history = phanHoiDataSource.layTheoKhachThue(tenantId);
            if (history != null) {
                adapter.updateData(history);
            }
            if (history == null || history.isEmpty()) {
                if (tvEmptyHistory != null) tvEmptyHistory.setVisibility(View.VISIBLE);
                if (rvFeedbackHistory != null) rvFeedbackHistory.setVisibility(View.GONE);
            } else {
                if (tvEmptyHistory != null) tvEmptyHistory.setVisibility(View.GONE);
                if (rvFeedbackHistory != null) rvFeedbackHistory.setVisibility(View.VISIBLE);
            }
        } else {
            if (tvEmptyHistory != null) tvEmptyHistory.setVisibility(View.VISIBLE);
            if (rvFeedbackHistory != null) rvFeedbackHistory.setVisibility(View.GONE);
        }
    }

    private void setupListeners() {
        if (btnBack != null) btnBack.setOnClickListener(v -> finish());
        if (btnSubmit != null) btnSubmit.setOnClickListener(v -> handleSubmit());

        if (layoutRoomSelector != null) {
            layoutRoomSelector.setOnClickListener(v -> showRoomSelectionDialog());
        }

        if (btnTagElec != null) {
            btnTagElec.setOnClickListener(v -> {
                if (etTitle != null) etTitle.setText("Sự cố hệ thống điện / chập cháy bóng đèn");
                if (etContent != null) etContent.requestFocus();
            });
        }
        if (btnTagWater != null) {
            btnTagWater.setOnClickListener(v -> {
                if (etTitle != null) etTitle.setText("Vòi nước rò rỉ / bồn cầu nghẹt nước");
                if (etContent != null) etContent.requestFocus();
            });
        }
        if (btnTagAC != null) {
            btnTagAC.setOnClickListener(v -> {
                if (etTitle != null) etTitle.setText("Máy lạnh thổi gió không mát / rỉ nước");
                if (etContent != null) etContent.requestFocus();
            });
        }
        if (btnTagWifi != null) {
            btnTagWifi.setOnClickListener(v -> {
                if (etTitle != null) etTitle.setText("Mất kết nối mạng Internet Wifi");
                if (etContent != null) etContent.requestFocus();
            });
        }
        if (btnTagDoor != null) {
            btnTagDoor.setOnClickListener(v -> {
                if (etTitle != null) etTitle.setText("Khóa cửa chính / ổ khóa bị kẹt hỏng");
                if (etContent != null) etContent.requestFocus();
            });
        }
    }

    private void handleSubmit() {
        resolveTenantId();
        if (tenantId <= 0) {
            Toast.makeText(this, "Không xác định được danh tính người thuê. Vui lòng thử lại!", Toast.LENGTH_SHORT).show();
            return;
        }

        if (roomId <= 0) {
            showRoomSelectionDialog();
            Toast.makeText(this, "Vui lòng chọn phòng gặp sự cố!", Toast.LENGTH_SHORT).show();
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
            Toast.makeText(this, "Đã gửi phiếu báo hỏng tới chủ nhà trọ thành công!", Toast.LENGTH_LONG).show();
            etTitle.setText("");
            etContent.setText("");
            loadHistory();
        } else {
            Toast.makeText(this, "Gửi thất bại, vui lòng thử lại!", Toast.LENGTH_SHORT).show();
        }
    }
}
