package com.rbys.roomzy.ui.manager;

import com.rbys.roomzy.R;
import com.rbys.roomzy.ui.BaseActivity;
import com.rbys.roomzy.model.*;
import com.rbys.roomzy.data.*;
import com.rbys.roomzy.adapter.*;
import com.rbys.roomzy.util.AppFormatUtils;
import com.rbys.roomzy.util.SessionManager;
import com.rbys.roomzy.ui.auth.HoSoCaNhanActivity;
import com.rbys.roomzy.ui.auth.DangNhapActivity;


import android.os.Bundle;
import android.text.TextUtils;
import android.widget.ArrayAdapter;
import android.widget.ImageButton;
import android.widget.Spinner;
import android.widget.Toast;

import com.google.android.material.button.MaterialButton;
import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;
import java.util.Locale;

public class LapHopDongActivity extends BaseActivity {

    private ImageButton btnBack;
    private Spinner spRooms, spTenants, spCycle;
    private TextInputEditText etStartDate, etEndDate, etDeposit;
    private TextInputLayout tilStartDate, tilEndDate, tilDeposit;
    private MaterialButton btnSaveContract;

    private PhongTroDataSource phongTroDataSource;
    private KhachThueDataSource khachThueDataSource;
    private HopDongDataSource hopDongDataSource;
    private SessionManager sessionManager;
    private int managerId;
    private int preselectedRoomId = -1;
    private int preselectedTenantId = -1;

    private List<PhongTro> roomList = new ArrayList<>();
    private List<KhachThue> tenantList = new ArrayList<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_lap_hop_dong);

        sessionManager = new SessionManager(this);
        managerId = sessionManager.getUserId();
        phongTroDataSource = new PhongTroDataSource(this);
        khachThueDataSource = new KhachThueDataSource(this);
        hopDongDataSource = new HopDongDataSource(this);

        Bundle bundle = getIntent().getExtras();
        if (bundle != null) {
            preselectedRoomId = bundle.getInt("room_id", -1);
            preselectedTenantId = bundle.getInt("tenant_id", -1);
        } else {
            preselectedRoomId = getIntent().getIntExtra("room_id", -1);
            preselectedTenantId = getIntent().getIntExtra("tenant_id", -1);
        }

        initViews();
        setupSpinners();
        setupDefaultDates();
        setupListeners();
    }

    @Override
    protected void onResume() {
        super.onResume();
        setupSpinners();
    }

    private void initViews() {
        btnBack = findViewById(R.id.btnBack);
        spRooms = findViewById(R.id.spRooms);
        spTenants = findViewById(R.id.spTenants);
        spCycle = findViewById(R.id.spCycle);
        etStartDate = findViewById(R.id.etStartDate);
        etEndDate = findViewById(R.id.etEndDate);
        etDeposit = findViewById(R.id.etDeposit);
        tilStartDate = findViewById(R.id.tilStartDate);
        tilEndDate = findViewById(R.id.tilEndDate);
        tilDeposit = findViewById(R.id.tilDeposit);
        btnSaveContract = findViewById(R.id.btnSaveContract);
    }

    private void setupSpinners() {
        roomList = phongTroDataSource.layTheoTrangThai(managerId, "TRONG");
        if (preselectedRoomId > 0) {
            PhongTro selected = phongTroDataSource.layTheoId(preselectedRoomId, managerId);
            if (selected != null) {
                boolean exists = false;
                for (PhongTro p : roomList) {
                    if (p.getId() == selected.getId()) {
                        exists = true;
                        break;
                    }
                }
                if (!exists) {
                    roomList.add(0, selected);
                }
            }
        }

        List<String> roomLabels = new ArrayList<>();
        int selectedIndex = 0;
        for (int i = 0; i < roomList.size(); i++) {
            PhongTro pt = roomList.get(i);
            roomLabels.add("Phòng " + pt.getSoPhong() + " (" + AppFormatUtils.formatCurrency(pt.getGiaThueGoc()) + ")");
            if (pt.getId() == preselectedRoomId) {
                selectedIndex = i;
            }
        }
        if (roomLabels.isEmpty()) {
            roomLabels.add("Không có phòng trống nào");
        }
        ArrayAdapter<String> roomAdapter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_dropdown_item, roomLabels);
        spRooms.setAdapter(roomAdapter);
        if (!roomList.isEmpty()) spRooms.setSelection(selectedIndex);

        tenantList = khachThueDataSource.layTatCaTheoQuanLy(managerId);
        if (preselectedTenantId > 0) {
            boolean tenantExists = false;
            for (KhachThue kt : tenantList) {
                if (kt.getId() == preselectedTenantId) {
                    tenantExists = true;
                    break;
                }
            }
            if (!tenantExists) {
                KhachThue selectedTenant = khachThueDataSource.layTheoId(preselectedTenantId);
                if (selectedTenant != null) {
                    tenantList.add(0, selectedTenant);
                }
            }
        }
        List<String> tenantLabels = new ArrayList<>();
        int selectedTenantIndex = 0;
        for (int i = 0; i < tenantList.size(); i++) {
            KhachThue kt = tenantList.get(i);
            tenantLabels.add(kt.getHoVaTen() + " - " + kt.getSoDienThoai());
            if (kt.getId() == preselectedTenantId) {
                selectedTenantIndex = i;
            }
        }
        if (tenantLabels.isEmpty()) {
            tenantLabels.add("Chưa có khách thuê nào (Hãy thêm khách trước)");
        }
        ArrayAdapter<String> tenantAdapter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_dropdown_item, tenantLabels);
        spTenants.setAdapter(tenantAdapter);
        if (!tenantList.isEmpty()) spTenants.setSelection(selectedTenantIndex);

        String[] cycles = {"1 tháng / lần", "3 tháng / lần", "6 tháng / lần", "12 tháng / lần"};
        ArrayAdapter<String> cycleAdapter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_dropdown_item, cycles);
        spCycle.setAdapter(cycleAdapter);
    }

    private void setupDefaultDates() {
        SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy", Locale.getDefault());
        Calendar cal = Calendar.getInstance();
        etStartDate.setText(sdf.format(cal.getTime()));
        cal.add(Calendar.YEAR, 1);
        etEndDate.setText(sdf.format(cal.getTime()));
        etDeposit.setText("2000000");
    }

    private void setupListeners() {
        btnBack.setOnClickListener(v -> finish());
        btnSaveContract.setOnClickListener(v -> handleSave());
    }

    private void handleSave() {
        if (roomList.isEmpty()) {
            Toast.makeText(this, "Không có phòng trống để tạo hợp đồng!", Toast.LENGTH_SHORT).show();
            return;
        }

        if (tenantList.isEmpty()) {
            Toast.makeText(this, "Vui lòng thêm khách thuê trước khi lập hợp đồng!", Toast.LENGTH_SHORT).show();
            return;
        }

        int selectedRoomPos = spRooms.getSelectedItemPosition();
        int selectedTenantPos = spTenants.getSelectedItemPosition();

        if (selectedRoomPos < 0 || selectedRoomPos >= roomList.size()) return;
        if (selectedTenantPos < 0 || selectedTenantPos >= tenantList.size()) return;

        PhongTro chosenRoom = roomList.get(selectedRoomPos);
        KhachThue chosenTenant = tenantList.get(selectedTenantPos);

        String startDate = etStartDate.getText() != null ? etStartDate.getText().toString().trim() : "";
        String endDate = etEndDate.getText() != null ? etEndDate.getText().toString().trim() : "";
        String depositStr = etDeposit.getText() != null ? etDeposit.getText().toString().trim() : "";

        tilStartDate.setError(null);
        tilEndDate.setError(null);
        tilDeposit.setError(null);

        if (TextUtils.isEmpty(startDate)) {
            tilStartDate.setError("Vui lòng nhập ngày bắt đầu");
            return;
        }

        if (TextUtils.isEmpty(endDate)) {
            tilEndDate.setError("Vui lòng nhập ngày kết thúc");
            return;
        }

        double deposit = 0;
        if (!TextUtils.isEmpty(depositStr)) {
            String sanitized = depositStr.replace(",", "").replace(".", "").replace(" ", "");
            try {
                deposit = Double.parseDouble(sanitized);
                if (deposit < 0) {
                    tilDeposit.setError("Số tiền cọc không được âm");
                    return;
                }
            } catch (NumberFormatException e) {
                tilDeposit.setError("Số tiền cọc không hợp lệ");
                return;
            }
        }

        int cyclePos = spCycle.getSelectedItemPosition();
        int cycleMonths = 1;
        if (cyclePos == 1) cycleMonths = 3;
        else if (cyclePos == 2) cycleMonths = 6;
        else if (cyclePos == 3) cycleMonths = 12;

        String isoStart = AppFormatUtils.toIsoDate(startDate);
        String isoEnd = AppFormatUtils.toIsoDate(endDate);

        HopDong hd = new HopDong(chosenRoom.getId(), chosenTenant.getId(), isoStart, isoEnd, deposit, cycleMonths, "HIEU_LUC");

        long id = hopDongDataSource.them(hd);
        if (id > 0) {
            Toast.makeText(this, "Lập hợp đồng thành công! Phòng đã chuyển sang trạng thái Đang thuê.", Toast.LENGTH_LONG).show();
            finish();
        } else {
            Toast.makeText(this, "Lập hợp đồng thất bại! Phòng này có thể đang có hợp đồng hiệu lực khác.", Toast.LENGTH_LONG).show();
        }
    }
}
