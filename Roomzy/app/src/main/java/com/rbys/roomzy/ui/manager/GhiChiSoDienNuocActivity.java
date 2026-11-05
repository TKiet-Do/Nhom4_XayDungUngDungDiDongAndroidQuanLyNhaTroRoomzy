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

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.widget.AdapterView;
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

public class GhiChiSoDienNuocActivity extends BaseActivity {

    private ImageButton btnBack;
    private Spinner spContracts;
    private TextInputEditText etMonth, etOldElectricity, etNewElectricity, etOldWater, etNewWater;
    private TextInputLayout tilMonth, tilOldElectricity, tilNewElectricity, tilOldWater, tilNewWater;
    private MaterialButton btnCreateInvoice;

    private HopDongDataSource hopDongDataSource;
    private PhongTroDataSource phongTroDataSource;
    private DichVuDataSource dichVuDataSource;
    private HoaDonDataSource hoaDonDataSource;
    private SessionManager sessionManager;
    private int managerId;

    private List<HopDong> activeContracts = new ArrayList<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_ghi_chi_so_dien_nuoc);

        sessionManager = new SessionManager(this);
        managerId = sessionManager.getUserId();
        hopDongDataSource = new HopDongDataSource(this);
        phongTroDataSource = new PhongTroDataSource(this);
        dichVuDataSource = new DichVuDataSource(this);
        hoaDonDataSource = new HoaDonDataSource(this);

        initViews();
        setupMonth();
        setupContractsSpinner();
        setupListeners();
    }

    private void initViews() {
        btnBack = findViewById(R.id.btnBack);
        spContracts = findViewById(R.id.spContracts);
        etMonth = findViewById(R.id.etMonth);
        etOldElectricity = findViewById(R.id.etOldElectricity);
        etNewElectricity = findViewById(R.id.etNewElectricity);
        etOldWater = findViewById(R.id.etOldWater);
        etNewWater = findViewById(R.id.etNewWater);

        tilMonth = findViewById(R.id.tilMonth);
        tilOldElectricity = findViewById(R.id.tilOldElectricity);
        tilNewElectricity = findViewById(R.id.tilNewElectricity);
        tilOldWater = findViewById(R.id.tilOldWater);
        tilNewWater = findViewById(R.id.tilNewWater);

        btnCreateInvoice = findViewById(R.id.btnCreateInvoice);
    }

    private void setupMonth() {
        SimpleDateFormat sdf = new SimpleDateFormat("MM/yyyy", Locale.getDefault());
        etMonth.setText(sdf.format(Calendar.getInstance().getTime()));
    }

    private void setupContractsSpinner() {
        List<HopDong> all = hopDongDataSource.layTatCaTheoQuanLy(managerId);
        activeContracts.clear();
        for (HopDong hd : all) {
            if ("HIEU_LUC".equals(hd.getTrangThai())) {
                activeContracts.add(hd);
            }
        }

        List<String> labels = new ArrayList<>();
        for (HopDong hd : activeContracts) {
            labels.add("Phòng " + hd.getTenPhong() + " (" + hd.getTenKhachThue() + ")");
        }
        if (labels.isEmpty()) {
            labels.add("Chưa có phòng nào đang thuê");
        }
        ArrayAdapter<String> adapter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_dropdown_item, labels);
        spContracts.setAdapter(adapter);

        spContracts.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, android.view.View view, int position, long id) {
                if (position >= 0 && position < activeContracts.size()) {
                    loadLastMeters(activeContracts.get(position));
                }
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {}
        });
    }

    private void loadLastMeters(HopDong hd) {
        double[] lastMeters = hoaDonDataSource.layChiSoCuoiCungTheoPhong(hd.getIdPhong());
        etOldElectricity.setText(String.valueOf(lastMeters[0]));
        etOldWater.setText(String.valueOf(lastMeters[1]));
        etNewElectricity.setText(String.valueOf(lastMeters[0]));
        etNewWater.setText(String.valueOf(lastMeters[1]));
    }

    private void setupListeners() {
        btnBack.setOnClickListener(v -> finish());
        btnCreateInvoice.setOnClickListener(v -> handleCreateInvoice());
    }

    private void handleCreateInvoice() {
        if (activeContracts.isEmpty()) {
            Toast.makeText(this, "Không có phòng đang thuê để tạo hóa đơn!", Toast.LENGTH_SHORT).show();
            return;
        }

        int selectedPos = spContracts.getSelectedItemPosition();
        if (selectedPos < 0 || selectedPos >= activeContracts.size()) return;

        HopDong hd = activeContracts.get(selectedPos);
        String month = etMonth.getText() != null ? etMonth.getText().toString().trim() : "";
        String oldElecStr = etOldElectricity.getText() != null ? etOldElectricity.getText().toString().trim() : "";
        String newElecStr = etNewElectricity.getText() != null ? etNewElectricity.getText().toString().trim() : "";
        String oldWaterStr = etOldWater.getText() != null ? etOldWater.getText().toString().trim() : "";
        String newWaterStr = etNewWater.getText() != null ? etNewWater.getText().toString().trim() : "";

        tilMonth.setError(null);
        tilNewElectricity.setError(null);
        tilNewWater.setError(null);

        if (TextUtils.isEmpty(month)) {
            tilMonth.setError("Vui lòng nhập kỳ cước (VD: 10/2026 hoặc 2026-10)");
            return;
        }

        if (month.matches("\\d{2}/\\d{4}")) {
            String[] p = month.split("/");
            month = p[1] + "-" + p[0];
        } else if (!month.matches("\\d{4}-\\d{2}")) {
            tilMonth.setError("Kỳ cước phải có định dạng MM/yyyy hoặc YYYY-MM (VD: 10/2026)");
            return;
        }

        if (hoaDonDataSource.kiemTraHoaDonTonTai(hd.getId(), month, 0)) {
            tilMonth.setError("Hóa đơn " + AppFormatUtils.formatMonth(month) + " của phòng này đã được tạo trước đó!");
            Toast.makeText(this, "Hóa đơn kỳ này đã tồn tại, tránh tạo trùng lặp!", Toast.LENGTH_LONG).show();
            return;
        }

        double oldElec = Double.parseDouble(!oldElecStr.isEmpty() ? oldElecStr : "0");
        double newElec = Double.parseDouble(!newElecStr.isEmpty() ? newElecStr : "0");
        double oldWater = Double.parseDouble(!oldWaterStr.isEmpty() ? oldWaterStr : "0");
        double newWater = Double.parseDouble(!newWaterStr.isEmpty() ? newWaterStr : "0");

        if (newElec < oldElec) {
            tilNewElectricity.setError("Chỉ số điện mới phải lớn hơn hoặc bằng chỉ số cũ");
            return;
        }

        if (newWater < oldWater) {
            tilNewWater.setError("Chỉ số nước mới phải lớn hơn hoặc bằng chỉ số cũ");
            return;
        }

        double elecUsage = newElec - oldElec;
        double waterUsage = newWater - oldWater;

        PhongTro room = phongTroDataSource.layTheoId(hd.getIdPhong(), managerId);
        double roomPrice = room != null ? room.getGiaThueGoc() : 0;

        List<DichVu> services = dichVuDataSource.layTatCa(managerId);
        double elecRate = 3500;
        double waterRate = 15000;
        int elecDvId = -1;
        int waterDvId = -1;
        List<DichVu> fixedServices = new ArrayList<>();

        for (DichVu dv : services) {
            if ("Điện sinh hoạt".equalsIgnoreCase(dv.getTenDichVu()) || (dv.getLaDichVuDongHo() == 1 && dv.getDonViTinh().equalsIgnoreCase("kWh"))) {
                elecRate = dv.getDonGia();
                elecDvId = dv.getId();
            } else if ("Nước máy".equalsIgnoreCase(dv.getTenDichVu()) || "Nước sinh hoạt".equalsIgnoreCase(dv.getTenDichVu()) || (dv.getLaDichVuDongHo() == 1 && dv.getDonViTinh().toLowerCase().contains("khối"))) {
                waterRate = dv.getDonGia();
                waterDvId = dv.getId();
            } else if (dv.getLaDichVuDongHo() == 0) {
                fixedServices.add(dv);
            }
        }

        double elecAmount = elecUsage * elecRate;
        double waterAmount = waterUsage * waterRate;
        double fixedAmount = 0;
        for (DichVu dv : fixedServices) {
            fixedAmount += dv.getDonGia();
        }

        double total = roomPrice + elecAmount + waterAmount + fixedAmount;

        HoaDon invoice = new HoaDon(hd.getId(), month, total, "CHUA_THU", null);

        long invoiceId = hoaDonDataSource.them(invoice);
        if (invoiceId > 0) {
            if (elecDvId > 0) {
                ChiTietHoaDon ctElec = new ChiTietHoaDon((int) invoiceId, elecDvId, elecUsage, elecAmount, elecRate, oldElec, newElec);
                hoaDonDataSource.themChiTiet(ctElec);
            }

            if (waterDvId > 0) {
                ChiTietHoaDon ctWater = new ChiTietHoaDon((int) invoiceId, waterDvId, waterUsage, waterAmount, waterRate, oldWater, newWater);
                hoaDonDataSource.themChiTiet(ctWater);
            }

            for (DichVu dv : fixedServices) {
                ChiTietHoaDon ctFixed = new ChiTietHoaDon((int) invoiceId, dv.getId(), 1, dv.getDonGia(), dv.getDonGia(), 0, 0);
                hoaDonDataSource.themChiTiet(ctFixed);
            }

            Toast.makeText(this, "Tạo hóa đơn " + AppFormatUtils.formatMonth(month) + " thành công!", Toast.LENGTH_LONG).show();

            Intent intent = new Intent(this, ChiTietHoaDonActivity.class);
            Bundle bundle = new Bundle();
            bundle.putInt("invoice_id", (int) invoiceId);
            bundle.putSerializable("hoaDon", invoice);
            intent.putExtras(bundle);
            startActivity(intent);
            finish();
        } else {
            Toast.makeText(this, "Tạo hóa đơn thất bại! Vui lòng thử lại.", Toast.LENGTH_SHORT).show();
        }
    }
}
