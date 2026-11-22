package com.rbys.roomzy.ui.manager;

import com.rbys.roomzy.R;
import com.rbys.roomzy.ui.BaseActivity;
import com.rbys.roomzy.model.*;
import com.rbys.roomzy.data.*;
import com.rbys.roomzy.util.SessionManager;

import android.os.Bundle;
import android.text.TextUtils;
import android.widget.ImageButton;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;
import android.widget.Toast;

import com.google.android.material.button.MaterialButton;
import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;

public class ThemSuaPhongActivity extends BaseActivity {

    private TextView tvTitle;
    private ImageButton btnBack;
    private TextInputEditText etRoomNumber, etPrice, etArea, etCapacity, etNote;
    private TextInputLayout tilRoomNumber, tilPrice;
    private RadioGroup rgStatus;
    private RadioButton rbEmpty, rbRented, rbRepair;
    private MaterialButton btnSave;

    private PhongTroDataSource phongTroDataSource;
    private SessionManager sessionManager;
    private int managerId;
    private int roomId = -1;
    private PhongTro currentRoom;
    private boolean hasActiveContract = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_them_sua_phong);

        sessionManager = new SessionManager(this);
        managerId = sessionManager.getUserId();
        phongTroDataSource = new PhongTroDataSource(this);

        Bundle bundle = getIntent().getExtras();
        if (bundle != null) {
            roomId = bundle.getInt("room_id", -1);
            if (bundle.containsKey("room")) {
                currentRoom = (PhongTro) bundle.getSerializable("room");
            }
        } else {
            roomId = getIntent().getIntExtra("room_id", -1);
        }

        initViews();
        if (roomId > 0 || currentRoom != null) {
            loadRoomData();
        }
        setupListeners();
    }

    private void initViews() {
        tvTitle = findViewById(R.id.tvTitle);
        btnBack = findViewById(R.id.btnBack);
        etRoomNumber = findViewById(R.id.etRoomNumber);
        etPrice = findViewById(R.id.etPrice);
        etArea = findViewById(R.id.etArea);
        etCapacity = findViewById(R.id.etCapacity);
        etNote = findViewById(R.id.etNote);
        tilRoomNumber = findViewById(R.id.tilRoomNumber);
        tilPrice = findViewById(R.id.tilPrice);
        rgStatus = findViewById(R.id.rgStatus);
        rbEmpty = findViewById(R.id.rbEmpty);
        rbRented = findViewById(R.id.rbRented);
        rbRepair = findViewById(R.id.rbRepair);
        btnSave = findViewById(R.id.btnSave);

        if (roomId > 0 || currentRoom != null) {
            tvTitle.setText("Chỉnh sửa phòng trọ");
            btnSave.setText("CẬP NHẬT PHÒNG");
        } else {
            tvTitle.setText("Thêm phòng trọ mới");
            btnSave.setText("LƯU PHÒNG MỚI");
            // Khi tạo phòng mới, chỉ cho phép trạng thái Trống
            if (rbRented != null) { rbRented.setEnabled(false); rbRented.setAlpha(0.4f); }
            if (rbRepair != null) { rbRepair.setEnabled(false); rbRepair.setAlpha(0.4f); }
        }
    }

    private void loadRoomData() {
        if (currentRoom == null && roomId > 0) {
            currentRoom = phongTroDataSource.layTheoId(roomId, managerId);
        }
        if (currentRoom != null) {
            roomId = currentRoom.getId();
            etRoomNumber.setText(currentRoom.getSoPhong());
            etPrice.setText(String.valueOf((long) currentRoom.getGiaThueGoc()));
            if (currentRoom.getDienTich() > 0) etArea.setText(String.valueOf(currentRoom.getDienTich()));
            etCapacity.setText(String.valueOf(currentRoom.getSucChuaToiDa()));
            etNote.setText(currentRoom.getGhiChu());

            // Kiểm tra phòng có hợp đồng hiệu lực không
            hasActiveContract = phongTroDataSource.coHopDongHieuLuc(roomId);

            String status = currentRoom.getTrangThai();
            if ("DANG_THUE".equals(status)) {
                rbRented.setChecked(true);
            } else if ("SUA_CHUA".equals(status)) {
                rbRepair.setChecked(true);
            } else {
                rbEmpty.setChecked(true);
            }

            // Nếu có hợp đồng hiệu lực, disable lựa chọn trạng thái "Trống"
            if (hasActiveContract) {
                rbEmpty.setEnabled(false);
                rbEmpty.setAlpha(0.4f);
            }
        } else if (roomId > 0) {
            Toast.makeText(this, "Không tìm thấy dữ liệu phòng cần sửa!", Toast.LENGTH_SHORT).show();
            finish();
        }
    }

    private void setupListeners() {
        btnBack.setOnClickListener(v -> finish());
        btnSave.setOnClickListener(v -> handleSave());
    }

    private void handleSave() {
        String roomNumber = etRoomNumber.getText() != null ? etRoomNumber.getText().toString().trim() : "";
        String priceStr = etPrice.getText() != null ? etPrice.getText().toString().trim().replace(".", "").replace(",", "") : "";
        String areaStr = etArea.getText() != null ? etArea.getText().toString().trim().replace(",", ".") : "";
        String capacityStr = etCapacity.getText() != null ? etCapacity.getText().toString().trim() : "";
        String note = etNote.getText() != null ? etNote.getText().toString().trim() : "";

        tilRoomNumber.setError(null);
        tilPrice.setError(null);

        if (TextUtils.isEmpty(roomNumber)) {
            tilRoomNumber.setError("Vui lòng nhập số phòng");
            etRoomNumber.requestFocus();
            return;
        }

        if (phongTroDataSource.kiemTraSoPhongTonTai(managerId, roomNumber, roomId)) {
            tilRoomNumber.setError("Số phòng này đã tồn tại trong danh mục của bạn!");
            etRoomNumber.requestFocus();
            return;
        }

        if (TextUtils.isEmpty(priceStr)) {
            tilPrice.setError("Vui lòng nhập giá thuê");
            etPrice.requestFocus();
            return;
        }

        double price;
        try {
            price = Double.parseDouble(priceStr);
            if (price <= 0) {
                tilPrice.setError("Giá thuê phải lớn hơn 0");
                etPrice.requestFocus();
                return;
            }
        } catch (NumberFormatException e) {
            tilPrice.setError("Giá thuê không hợp lệ");
            etPrice.requestFocus();
            return;
        }

        double area = 0;
        if (!TextUtils.isEmpty(areaStr)) {
            try {
                area = Double.parseDouble(areaStr);
            } catch (NumberFormatException ignored) {}
        }

        int capacity = 2;
        if (!TextUtils.isEmpty(capacityStr)) {
            try {
                capacity = Integer.parseInt(capacityStr);
            } catch (NumberFormatException ignored) {}
        }

        String status = "TRONG";
        int checkedId = rgStatus.getCheckedRadioButtonId();
        if (checkedId == R.id.rbRented) {
            status = "DANG_THUE";
        } else if (checkedId == R.id.rbRepair) {
            status = "SUA_CHUA";
        }

        if (roomId > 0) {
            // Kiểm tra nếu phòng có hợp đồng hiệu lực, không được chuyển sang trạng thái trống
            boolean activeContract = phongTroDataSource.coHopDongHieuLuc(roomId);
            if (activeContract && "TRONG".equals(status)) {
                Toast.makeText(this, "Phòng đang có người thuê. Chỉ được cập nhật sang trạng thái 'Đang thuê' hoặc 'Sửa chữa'. Trạng thái 'Trống' chỉ tự động cập nhật khi thanh lý hợp đồng!", Toast.LENGTH_LONG).show();
                return;
            }
            if (currentRoom == null) {
                currentRoom = phongTroDataSource.layTheoId(roomId, managerId);
            }
            if (currentRoom == null) {
                Toast.makeText(this, "Không thể cập nhật do phòng không tồn tại!", Toast.LENGTH_SHORT).show();
                finish();
                return;
            }

            currentRoom.setSoPhong(roomNumber);
            currentRoom.setGiaThueGoc(price);
            currentRoom.setDienTich(area);
            currentRoom.setSucChuaToiDa(capacity);
            currentRoom.setTrangThai(status);
            currentRoom.setGhiChu(note);

            boolean success = phongTroDataSource.capNhat(currentRoom);
            if (success) {
                Toast.makeText(this, "Cập nhật phòng thành công!", Toast.LENGTH_SHORT).show();
                finish();
            } else {
                Toast.makeText(this, "Cập nhật thất bại, vui lòng kiểm tra lại!", Toast.LENGTH_SHORT).show();
            }
        } else {
            PhongTro pt = new PhongTro(managerId, roomNumber, price, area, capacity, status, note);
            long id = phongTroDataSource.them(pt);
            if (id > 0) {
                Toast.makeText(this, "Thêm phòng mới thành công!", Toast.LENGTH_SHORT).show();
                finish();
            } else {
                tilRoomNumber.setError("Số phòng đã tồn tại hoặc có lỗi khi thêm!");
            }
        }
    }
}
