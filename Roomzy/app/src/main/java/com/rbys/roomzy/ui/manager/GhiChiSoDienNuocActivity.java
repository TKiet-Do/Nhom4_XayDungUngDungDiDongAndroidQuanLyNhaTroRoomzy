package com.rbys.roomzy.ui.manager;

import com.rbys.roomzy.R;
import com.rbys.roomzy.ui.BaseActivity;
import com.rbys.roomzy.model.*;
import com.rbys.roomzy.data.*;
import com.rbys.roomzy.util.AppFormatUtils;
import com.rbys.roomzy.util.SessionManager;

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
    private PhongTroDichVuDataSource phongTroDichVuDataSource;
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
        phongTroDichVuDataSource = new PhongTroDichVuDataSource(this);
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
            String roomName = hd.getTenPhong() != null ? hd.getTenPhong() : "";
            String tenantName = hd.getTenKhachThue() != null ? hd.getTenKhachThue() : "";
            labels.add("Phòng " + roomName + " (" + tenantName + ")");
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
        if (hd == null) return;
        double[] lastMeters = hoaDonDataSource.layChiSoCuoiCungTheoPhong(hd.getIdPhong());
        if (lastMeters != null && lastMeters.length >= 2) {
            etOldElectricity.setText(String.valueOf(lastMeters[0]));
            etOldWater.setText(String.valueOf(lastMeters[1]));
            etNewElectricity.setText(String.valueOf(lastMeters[0]));
            etNewWater.setText(String.valueOf(lastMeters[1]));
        }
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
        if (hd == null) return;

        String month = etMonth.getText() != null ? etMonth.getText().toString().trim() : "";
        String oldElecStr = etOldElectricity.getText() != null ? etOldElectricity.getText().toString().trim() : "";
        String newElecStr = etNewElectricity.getText() != null ? etNewElectricity.getText().toString().trim() : "";
        String oldWaterStr = etOldWater.getText() != null ? etOldWater.getText().toString().trim() : "";
        String newWaterStr = etNewWater.getText() != null ? etNewWater.getText().toString().trim() : "";

        tilMonth.setError(null);
        tilOldElectricity.setError(null);
        tilNewElectricity.setError(null);
        tilOldWater.setError(null);
        tilNewWater.setError(null);

        if (TextUtils.isEmpty(month)) {
            tilMonth.setError("Vui lòng nhập kỳ cước (VD: 10/2026 hoặc 2026-10)");
            return;
        }

        if (month.matches("\\d{2}/\\d{4}")) {
            String[] p = month.split("/");
            int monthNum = Integer.parseInt(p[0]);
            if (monthNum < 1 || monthNum > 12) {
                tilMonth.setError("Tháng phải từ 01 đến 12");
                return;
            }
            month = p[1] + "-" + p[0];
        } else if (month.matches("\\d{4}-\\d{2}")) {
            String[] p = month.split("-");
            int monthNum = Integer.parseInt(p[1]);
            if (monthNum < 1 || monthNum > 12) {
                tilMonth.setError("Tháng phải từ 01 đến 12");
                return;
            }
        } else {
            tilMonth.setError("Kỳ cước phải có định dạng MM/yyyy hoặc YYYY-MM (VD: 10/2026)");
            return;
        }

        // Kiểm tra không được tạo hóa đơn tháng trong quá khứ
        Calendar now = Calendar.getInstance();
        int currentYear = now.get(Calendar.YEAR);
        int currentMonth = now.get(Calendar.MONTH) + 1;
        String[] monthParts = month.split("-");
        int invoiceYear = Integer.parseInt(monthParts[0]);
        int invoiceMonth = Integer.parseInt(monthParts[1]);
        if (invoiceYear < currentYear || (invoiceYear == currentYear && invoiceMonth < currentMonth)) {
            tilMonth.setError("Không được tạo hóa đơn cho tháng trong quá khứ (tháng hiện tại: "
                    + String.format(Locale.getDefault(), "%02d/%d", currentMonth, currentYear) + ")");
            return;
        }

        if (hoaDonDataSource.kiemTraHoaDonTonTai(hd.getId(), month, 0)) {
            tilMonth.setError("Hóa đơn " + AppFormatUtils.formatMonth(month) + " của phòng này đã được tạo trước đó!");
            Toast.makeText(this, "Hóa đơn kỳ này đã tồn tại, tránh tạo trùng lặp!", Toast.LENGTH_LONG).show();
            return;
        }

        double oldElec = 0;
        double newElec = 0;
        double oldWater = 0;
        double newWater = 0;

        try {
            oldElec = Double.parseDouble(!oldElecStr.isEmpty() ? oldElecStr.replace(",", ".") : "0");
            if (oldElec < 0) {
                tilOldElectricity.setError("Chỉ số không được là số âm");
                return;
            }
        } catch (NumberFormatException e) {
            tilOldElectricity.setError("Chỉ số điện cũ không hợp lệ");
            return;
        }

        try {
            newElec = Double.parseDouble(!newElecStr.isEmpty() ? newElecStr.replace(",", ".") : "0");
            if (newElec < 0) {
                tilNewElectricity.setError("Chỉ số không được là số âm");
                return;
            }
        } catch (NumberFormatException e) {
            tilNewElectricity.setError("Chỉ số điện mới không hợp lệ");
            return;
        }

        try {
            oldWater = Double.parseDouble(!oldWaterStr.isEmpty() ? oldWaterStr.replace(",", ".") : "0");
            if (oldWater < 0) {
                tilOldWater.setError("Chỉ số không được là số âm");
                return;
            }
        } catch (NumberFormatException e) {
            tilOldWater.setError("Chỉ số nước cũ không hợp lệ");
            return;
        }

        try {
            newWater = Double.parseDouble(!newWaterStr.isEmpty() ? newWaterStr.replace(",", ".") : "0");
            if (newWater < 0) {
                tilNewWater.setError("Chỉ số không được là số âm");
                return;
            }
        } catch (NumberFormatException e) {
            tilNewWater.setError("Chỉ số nước mới không hợp lệ");
            return;
        }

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

        List<PhongTroDichVu> roomAppliedServices = phongTroDichVuDataSource.layTheoPhong(hd.getIdPhong());

        double elecRate = 3500;
        double waterRate = 15000;
        int elecDvId = -1;
        int waterDvId = -1;

        List<ChiTietHoaDon> fixedItems = new ArrayList<>();

        if (roomAppliedServices != null && !roomAppliedServices.isEmpty()) {
            for (PhongTroDichVu ptdv : roomAppliedServices) {
                if (ptdv.getLaDichVuDongHo() == 1) {
                    String name = ptdv.getTenDichVu() != null ? ptdv.getTenDichVu().toLowerCase() : "";
                    String unit = ptdv.getDonViTinh() != null ? ptdv.getDonViTinh().toLowerCase() : "";
                    if (name.contains("điện") || unit.contains("kwh")) {
                        elecRate = ptdv.getDonGia();
                        elecDvId = ptdv.getIdDichVu();
                    } else if (name.contains("nước") || unit.contains("khối")) {
                        waterRate = ptdv.getDonGia();
                        waterDvId = ptdv.getIdDichVu();
                    }
                } else {
                    double qty = ptdv.getSoLuong() > 0 ? ptdv.getSoLuong() : 1.0;
                    double rate = ptdv.getDonGia();
                    double amount = qty * rate;
                    fixedItems.add(new ChiTietHoaDon(0, ptdv.getIdDichVu(), qty, amount, rate, 0, 0));
                }
            }
        }

        if (elecDvId <= 0 || waterDvId <= 0 || (roomAppliedServices == null || roomAppliedServices.isEmpty())) {
            List<DichVu> allServices = dichVuDataSource.layTatCa(managerId);
            for (DichVu dv : allServices) {
                if (elecDvId <= 0 && ("Điện sinh hoạt".equalsIgnoreCase(dv.getTenDichVu()) || (dv.getLaDichVuDongHo() == 1 && dv.getDonViTinh().equalsIgnoreCase("kWh")))) {
                    elecRate = dv.getDonGia();
                    elecDvId = dv.getId();
                } else if (waterDvId <= 0 && ("Nước máy".equalsIgnoreCase(dv.getTenDichVu()) || "Nước sinh hoạt".equalsIgnoreCase(dv.getTenDichVu()) || (dv.getLaDichVuDongHo() == 1 && dv.getDonViTinh().toLowerCase().contains("khối")))) {
                    waterRate = dv.getDonGia();
                    waterDvId = dv.getId();
                } else if ((roomAppliedServices == null || roomAppliedServices.isEmpty()) && dv.getLaDichVuDongHo() == 0) {
                    fixedItems.add(new ChiTietHoaDon(0, dv.getId(), 1, dv.getDonGia(), dv.getDonGia(), 0, 0));
                }
            }
        }

        double elecAmount = elecUsage * elecRate;
        double waterAmount = waterUsage * waterRate;
        double fixedAmount = 0;
        for (ChiTietHoaDon item : fixedItems) {
            fixedAmount += item.getThanhTien();
        }

        double total = roomPrice + elecAmount + waterAmount + fixedAmount;

        HoaDon invoice = new HoaDon(hd.getId(), month, total, "CHUA_THU", null);

        long invoiceId = hoaDonDataSource.them(invoice);
        if (invoiceId > 0) {
            invoice.setId((int) invoiceId);
            if (room != null) invoice.setTenPhong(room.getSoPhong());
            invoice.setTenKhachThue(hd.getTenKhachThue());

            if (elecDvId > 0) {
                ChiTietHoaDon ctElec = new ChiTietHoaDon((int) invoiceId, elecDvId, elecUsage, elecAmount, elecRate, oldElec, newElec);
                hoaDonDataSource.themChiTiet(ctElec);
            }

            if (waterDvId > 0) {
                ChiTietHoaDon ctWater = new ChiTietHoaDon((int) invoiceId, waterDvId, waterUsage, waterAmount, waterRate, oldWater, newWater);
                hoaDonDataSource.themChiTiet(ctWater);
            }

            for (ChiTietHoaDon item : fixedItems) {
                item.setIdHoaDon((int) invoiceId);
                hoaDonDataSource.themChiTiet(item);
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
