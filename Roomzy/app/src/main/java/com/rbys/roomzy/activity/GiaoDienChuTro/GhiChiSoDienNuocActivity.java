package com.rbys.roomzy.activity.GiaoDienChuTro;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.ImageButton;
import android.widget.Spinner;
import android.widget.Toast;

import com.rbys.roomzy.activity.BaseActivity;

import com.google.android.material.button.MaterialButton;
import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;
import com.rbys.roomzy.R;
import com.rbys.roomzy.dao.DichVuDAO;
import com.rbys.roomzy.dao.HoaDonDAO;
import com.rbys.roomzy.dao.HopDongDAO;
import com.rbys.roomzy.dao.PhongTroDAO;
import com.rbys.roomzy.model.ChiTietHoaDon;
import com.rbys.roomzy.model.DichVu;
import com.rbys.roomzy.model.HoaDon;
import com.rbys.roomzy.model.HopDong;
import com.rbys.roomzy.model.PhongTro;
import com.rbys.roomzy.utils.SessionManager;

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

    private HopDongDAO hopDongDAO;
    private PhongTroDAO phongTroDAO;
    private DichVuDAO dichVuDAO;
    private HoaDonDAO hoaDonDAO;
    private SessionManager sessionManager;
    private int managerId;

    private List<HopDong> activeContracts = new ArrayList<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_ghi_chi_so_dien_nuoc);

        sessionManager = new SessionManager(this);
        managerId = sessionManager.getUserId();
        hopDongDAO = new HopDongDAO(this);
        phongTroDAO = new PhongTroDAO(this);
        dichVuDAO = new DichVuDAO(this);
        hoaDonDAO = new HoaDonDAO(this);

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
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM", Locale.getDefault());
        etMonth.setText(sdf.format(Calendar.getInstance().getTime()));
    }

    private void setupContractsSpinner() {
        List<HopDong> all = hopDongDAO.layTatCaTheoQuanLy(managerId);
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
        List<HoaDon> invoices = hoaDonDAO.layTheoHopDong(hd.getId());
        if (!invoices.isEmpty()) {
            HoaDon latest = invoices.get(0);
            etOldElectricity.setText(String.valueOf(latest.getChiSoDienMoi()));
            etOldWater.setText(String.valueOf(latest.getChiSoNuocMoi()));
            etNewElectricity.setText(String.valueOf(latest.getChiSoDienMoi()));
            etNewWater.setText(String.valueOf(latest.getChiSoNuocMoi()));
        } else {
            etOldElectricity.setText("0");
            etOldWater.setText("0");
            etNewElectricity.setText("0");
            etNewWater.setText("0");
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
        String month = etMonth.getText() != null ? etMonth.getText().toString().trim() : "";
        String oldElecStr = etOldElectricity.getText() != null ? etOldElectricity.getText().toString().trim() : "";
        String newElecStr = etNewElectricity.getText() != null ? etNewElectricity.getText().toString().trim() : "";
        String oldWaterStr = etOldWater.getText() != null ? etOldWater.getText().toString().trim() : "";
        String newWaterStr = etNewWater.getText() != null ? etNewWater.getText().toString().trim() : "";

        tilMonth.setError(null);
        tilNewElectricity.setError(null);
        tilNewWater.setError(null);

        if (TextUtils.isEmpty(month) || !month.matches("\\d{4}-\\d{2}")) {
            tilMonth.setError("Kỳ cước phải có định dạng YYYY-MM (VD: 2026-10)");
            return;
        }

        if (hoaDonDAO.kiemTraHoaDonTonTai(hd.getId(), month, 0)) {
            tilMonth.setError("Hóa đơn kỳ " + month + " của phòng này đã được tạo trước đó!");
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

        PhongTro room = phongTroDAO.layTheoId(hd.getIdPhong(), managerId);
        double roomPrice = room != null ? room.getGiaThueGoc() : 0;

        List<DichVu> services = dichVuDAO.layTatCa(managerId);
        double elecRate = 3500;
        double waterRate = 15000;
        int elecDvId = 1;
        int waterDvId = 2;

        for (DichVu dv : services) {
            if ("Điện sinh hoạt".equalsIgnoreCase(dv.getTenDichVu()) || dv.getLaDichVuDongHo() == 1 && dv.getDonViTinh().equalsIgnoreCase("kWh")) {
                elecRate = dv.getDonGia();
                elecDvId = dv.getId();
            } else if ("Nước máy".equalsIgnoreCase(dv.getTenDichVu()) || dv.getLaDichVuDongHo() == 1 && dv.getDonViTinh().toLowerCase().contains("khối")) {
                waterRate = dv.getDonGia();
                waterDvId = dv.getId();
            }
        }

        double elecAmount = elecUsage * elecRate;
        double waterAmount = waterUsage * waterRate;
        double total = roomPrice + elecAmount + waterAmount;

        HoaDon invoice = new HoaDon();
        invoice.setIdHopDong(hd.getId());
        invoice.setThangNam(month);
        invoice.setTongTien(total);
        invoice.setTrangThaiThanhToan("CHUA_THU");
        invoice.setChiSoDienCu(oldElec);
        invoice.setChiSoDienMoi(newElec);
        invoice.setChiSoNuocCu(oldWater);
        invoice.setChiSoNuocMoi(newWater);

        long invoiceId = hoaDonDAO.them(invoice);
        if (invoiceId > 0) {
            ChiTietHoaDon ctElec = new ChiTietHoaDon();
            ctElec.setIdHoaDon((int) invoiceId);
            ctElec.setIdDichVu(elecDvId);
            ctElec.setSoLuong(elecUsage);
            ctElec.setThanhTien(elecAmount);
            hoaDonDAO.themChiTiet(ctElec);

            ChiTietHoaDon ctWater = new ChiTietHoaDon();
            ctWater.setIdHoaDon((int) invoiceId);
            ctWater.setIdDichVu(waterDvId);
            ctWater.setSoLuong(waterUsage);
            ctWater.setThanhTien(waterAmount);
            hoaDonDAO.themChiTiet(ctWater);

            Toast.makeText(this, "Tạo hóa đơn tháng " + month + " thành công!", Toast.LENGTH_LONG).show();

            Intent intent = new Intent(this, ChiTietHoaDonActivity.class);
            intent.putExtra("invoice_id", (int) invoiceId);
            startActivity(intent);
            finish();
        } else {
            Toast.makeText(this, "Tạo hóa đơn thất bại! Vui lòng thử lại.", Toast.LENGTH_SHORT).show();
        }
    }
}
