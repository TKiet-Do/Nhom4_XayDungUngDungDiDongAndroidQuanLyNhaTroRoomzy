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
import android.graphics.Typeface;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.Gravity;
import android.view.View;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AlertDialog;
import androidx.core.content.ContextCompat;

import com.google.android.material.button.MaterialButton;

import java.text.DecimalFormat;
import java.util.List;

public class ChiTietHoaDonActivity extends BaseActivity {

    private ImageButton btnBack;
    private TextView tvRoomAndMonth, tvPaymentStatus, tvTenantName, tvPaymentDate;
    private TextView tvRentLabel, tvRentAmount;
    private TextView tvElecLabel, tvElecAmount, tvWaterLabel, tvWaterAmount, tvTotalAmount;
    private LinearLayout llOtherServicesSection, llOtherServicesContainer;
    private MaterialButton btnConfirmPayment, btnShareInvoice;

    private HoaDonDataSource hoaDonDataSource;
    private PhongTroDataSource phongTroDataSource;
    private HopDongDataSource hopDongDataSource;
    private SessionManager sessionManager;
    private int invoiceId;
    private HoaDon invoice;
    private final DecimalFormat formatter = new DecimalFormat("#,###");

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_chi_tiet_hoa_don);

        sessionManager = new SessionManager(this);
        hoaDonDataSource = new HoaDonDataSource(this);
        phongTroDataSource = new PhongTroDataSource(this);
        hopDongDataSource = new HopDongDataSource(this);

        Bundle bundle = getIntent().getExtras();
        if (bundle != null) {
            invoiceId = bundle.getInt("invoice_id", -1);
            if (bundle.containsKey("hoaDon")) {
                invoice = (HoaDon) bundle.getSerializable("hoaDon");
            }
        } else {
            invoiceId = getIntent().getIntExtra("invoice_id", -1);
        }

        initViews();
        loadInvoiceData();
        setupListeners();
    }

    private void initViews() {
        btnBack = findViewById(R.id.btnBack);
        tvRoomAndMonth = findViewById(R.id.tvRoomAndMonth);
        tvPaymentStatus = findViewById(R.id.tvPaymentStatus);
        tvTenantName = findViewById(R.id.tvTenantName);
        tvPaymentDate = findViewById(R.id.tvPaymentDate);
        tvRentLabel = findViewById(R.id.tvRentLabel);
        tvRentAmount = findViewById(R.id.tvRentAmount);
        tvElecLabel = findViewById(R.id.tvElecLabel);
        tvElecAmount = findViewById(R.id.tvElecAmount);
        tvWaterLabel = findViewById(R.id.tvWaterLabel);
        tvWaterAmount = findViewById(R.id.tvWaterAmount);
        llOtherServicesSection = findViewById(R.id.llOtherServicesSection);
        llOtherServicesContainer = findViewById(R.id.llOtherServicesContainer);
        tvTotalAmount = findViewById(R.id.tvTotalAmount);
        btnConfirmPayment = findViewById(R.id.btnConfirmPayment);
        btnShareInvoice = findViewById(R.id.btnShareInvoice);
    }

    private void loadInvoiceData() {
        if (invoice == null && invoiceId > 0) {
            invoice = hoaDonDataSource.layTheoId(invoiceId);
        } else if (invoiceId > 0) {
            invoice = hoaDonDataSource.layTheoId(invoiceId);
        }

        if (invoice == null) {
            Toast.makeText(this, "Không tìm thấy dữ liệu hóa đơn!", Toast.LENGTH_SHORT).show();
            finish();
            return;
        }

        invoiceId = invoice.getId();
        tvRoomAndMonth.setText("Phòng " + invoice.getTenPhong() + " • " + AppFormatUtils.formatMonth(invoice.getThangNam()));
        tvTenantName.setText("Khách thuê: " + (invoice.getTenKhachThue() != null ? invoice.getTenKhachThue() : "--"));

        List<ChiTietHoaDon> details = hoaDonDataSource.layChiTiet(invoiceId);
        double elecUsage = 0, waterUsage = 0;
        double elecOld = 0, elecNew = 0, waterOld = 0, waterNew = 0;
        double elecMoney = 0, waterMoney = 0;
        List<ChiTietHoaDon> otherServices = new java.util.ArrayList<>();

        for (ChiTietHoaDon ct : details) {
            if (ct.getTenDichVu() != null && ct.getTenDichVu().contains("Điện")) {
                elecOld = ct.getChiSoCu();
                elecNew = ct.getChiSoMoi();
                elecUsage = ct.getSoLuong();
                elecMoney = ct.getThanhTien();
            } else if (ct.getTenDichVu() != null && ct.getTenDichVu().contains("Nước")) {
                waterOld = ct.getChiSoCu();
                waterNew = ct.getChiSoMoi();
                waterUsage = ct.getSoLuong();
                waterMoney = ct.getThanhTien();
            } else {
                otherServices.add(ct);
            }
        }

        renderOtherServices(otherServices);

        HopDong hopDong = hopDongDataSource.layTheoId(invoice.getIdHopDong());
        double giaThuePhong = 0;
        if (hopDong != null) {
            PhongTro phong = phongTroDataSource.layTheoId(hopDong.getIdPhong());
            if (phong != null) {
                giaThuePhong = phong.getGiaThueGoc();
            }
        }
        if (tvRentLabel != null) {
            tvRentLabel.setText("Tiền thuê phòng " + (invoice.getTenPhong() != null ? "(" + invoice.getTenPhong() + ")" : "") + " × 1 tháng");
        }
        if (tvRentAmount != null) {
            tvRentAmount.setText(AppFormatUtils.formatCurrency(giaThuePhong));
        }

        tvElecLabel.setText("Điện: " + (long) elecOld + " -> " + (long) elecNew + " (" + (long) elecUsage + " kWh)");
        tvWaterLabel.setText("Nước: " + (long) waterOld + " -> " + (long) waterNew + " (" + (long) waterUsage + " m³)");

        tvElecAmount.setText(AppFormatUtils.formatCurrency(elecMoney));
        tvWaterAmount.setText(AppFormatUtils.formatCurrency(waterMoney));
        tvTotalAmount.setText(AppFormatUtils.formatCurrency(invoice.getTongTien()));

        if ("DA_THU".equals(invoice.getTrangThaiThanhToan())) {
            tvPaymentStatus.setText("ĐÃ THU");
            tvPaymentStatus.setTextColor(ContextCompat.getColor(this, R.color.status_green_text));
            tvPaymentStatus.setBackgroundResource(R.drawable.bg_status_green);
            tvPaymentDate.setText("Ngày thanh toán: " + (invoice.getNgayThanhToan() != null ? AppFormatUtils.formatDateTime(invoice.getNgayThanhToan()) : "Đã xác nhận"));
            btnConfirmPayment.setVisibility(View.GONE);
        } else {
            tvPaymentStatus.setText("CHƯA THU");
            tvPaymentStatus.setTextColor(ContextCompat.getColor(this, R.color.status_orange_text));
            tvPaymentStatus.setBackgroundResource(R.drawable.bg_status_orange);
            tvPaymentDate.setText("Ngày thanh toán: Chưa thanh toán");
            btnConfirmPayment.setVisibility(View.VISIBLE);
            if (sessionManager != null && !sessionManager.laQuanLy()) {
                btnConfirmPayment.setText("HƯỚNG DẪN CHUYỂN KHOẢN");
            } else {
                btnConfirmPayment.setText("XÁC NHẬN ĐÃ THU TIỀN");
            }
        }
    }

    private void renderOtherServices(List<ChiTietHoaDon> otherServices) {
        if (llOtherServicesSection == null || llOtherServicesContainer == null) return;
        llOtherServicesContainer.removeAllViews();
        if (otherServices == null || otherServices.isEmpty()) {
            llOtherServicesSection.setVisibility(View.GONE);
            return;
        }
        llOtherServicesSection.setVisibility(View.VISIBLE);
        int marginBottom = (int) TypedValue.applyDimension(TypedValue.COMPLEX_UNIT_DIP, 8, getResources().getDisplayMetrics());
        int iconSize = (int) TypedValue.applyDimension(TypedValue.COMPLEX_UNIT_DIP, 16, getResources().getDisplayMetrics());
        int iconMargin = (int) TypedValue.applyDimension(TypedValue.COMPLEX_UNIT_DIP, 6, getResources().getDisplayMetrics());

        for (ChiTietHoaDon ct : otherServices) {
            LinearLayout row = new LinearLayout(this);
            row.setOrientation(LinearLayout.HORIZONTAL);
            row.setGravity(Gravity.CENTER_VERTICAL);
            LinearLayout.LayoutParams rowParams = new LinearLayout.LayoutParams(
                    LinearLayout.LayoutParams.MATCH_PARENT, LinearLayout.LayoutParams.WRAP_CONTENT);
            rowParams.bottomMargin = marginBottom;
            row.setLayoutParams(rowParams);

            ImageView iv = new ImageView(this);
            LinearLayout.LayoutParams ivParams = new LinearLayout.LayoutParams(iconSize, iconSize);
            iv.setLayoutParams(ivParams);
            iv.setImageResource(R.drawable.ic_services);
            iv.setColorFilter(ContextCompat.getColor(this, R.color.primary));
            row.addView(iv);

            TextView tvName = new TextView(this);
            LinearLayout.LayoutParams nameParams = new LinearLayout.LayoutParams(
                    0, LinearLayout.LayoutParams.WRAP_CONTENT, 1f);
            nameParams.setMarginStart(iconMargin);
            tvName.setLayoutParams(nameParams);
            String tenDv = ct.getTenDichVu() != null ? ct.getTenDichVu() : "Dịch vụ khác";
            String unit = ct.getDonViTinh() != null && !ct.getDonViTinh().isEmpty() ? " (" + (long) ct.getSoLuong() + " " + ct.getDonViTinh() + ")" : "";
            tvName.setText(tenDv + unit);
            tvName.setTextColor(ContextCompat.getColor(this, R.color.text_primary));
            tvName.setTextSize(TypedValue.COMPLEX_UNIT_SP, 13);
            row.addView(tvName);

            TextView tvAmount = new TextView(this);
            tvAmount.setLayoutParams(new LinearLayout.LayoutParams(
                    LinearLayout.LayoutParams.WRAP_CONTENT, LinearLayout.LayoutParams.WRAP_CONTENT));
            tvAmount.setText(AppFormatUtils.formatCurrency(ct.getThanhTien()));
            tvAmount.setTextColor(ContextCompat.getColor(this, R.color.text_primary));
            tvAmount.setTextSize(TypedValue.COMPLEX_UNIT_SP, 13);
            tvAmount.setTypeface(null, Typeface.BOLD);
            row.addView(tvAmount);

            llOtherServicesContainer.addView(row);
        }
    }

    private void setupListeners() {
        if (btnBack != null) btnBack.setOnClickListener(v -> finish());

        if (btnConfirmPayment != null) btnConfirmPayment.setOnClickListener(v -> {
            if (isFinishing() || isDestroyed()) return;
            if (invoice == null) return;
            if (sessionManager != null && !sessionManager.laQuanLy()) {
                new AlertDialog.Builder(this)
                        .setTitle("Hướng dẫn thanh toán chuyển khoản")
                        .setMessage("Quý khách vui lòng chuyển khoản số tiền: " + AppFormatUtils.formatCurrencyVnd(invoice.getTongTien()) + "\n\n"
                                + "• Nội dung chuyển khoản: TT Phong " + invoice.getTenPhong() + " " + AppFormatUtils.formatMonthShort(invoice.getThangNam()) + "\n"
                                + "• Sau khi chuyển khoản thành công, chủ trọ sẽ kiểm tra và xác nhận hóa đơn cho bạn.")
                        .setPositiveButton("Đã hiểu", null)
                        .show();
                return;
            }

            new AlertDialog.Builder(this)
                    .setTitle("Xác nhận thu tiền")
                    .setMessage("Bạn có chắc chắn đã nhận đủ số tiền " + AppFormatUtils.formatCurrency(invoice.getTongTien()) + " cho phòng " + invoice.getTenPhong() + "?")
                    .setPositiveButton("Xác nhận đã thu", (dialog, which) -> {
                        boolean ok = hoaDonDataSource.xacNhanThanhToan(invoiceId);
                        if (ok) {
                            Toast.makeText(this, "Đã cập nhật trạng thái Đã thu tiền!", Toast.LENGTH_SHORT).show();
                            loadInvoiceData();
                        } else {
                            Toast.makeText(this, "Cập nhật thất bại!", Toast.LENGTH_SHORT).show();
                        }
                    })
                    .setNegativeButton("Hủy", null)
                    .show();
        });

        if (btnShareInvoice != null) btnShareInvoice.setOnClickListener(v -> {
            if (invoice == null) return;
            String shareBody = "THÔNG BÁO TIỀN PHÒNG ROOMZY\n"
                    + "Phòng: " + invoice.getTenPhong() + "\n"
                    + "Khách thuê: " + invoice.getTenKhachThue() + "\n"
                    + "Kỳ cước: " + AppFormatUtils.formatMonth(invoice.getThangNam()) + "\n"
                    + "Tổng tiền phải thanh toán: " + AppFormatUtils.formatCurrencyVnd(invoice.getTongTien()) + "\n"
                    + "Trạng thái: " + ("DA_THU".equals(invoice.getTrangThaiThanhToan()) ? "Đã thanh toán" : "Chưa thanh toán");

            try {
                Intent shareIntent = new Intent(Intent.ACTION_SEND);
                shareIntent.setType("text/plain");
                shareIntent.putExtra(Intent.EXTRA_SUBJECT, "Hóa đơn tiền phòng " + invoice.getTenPhong());
                shareIntent.putExtra(Intent.EXTRA_TEXT, shareBody);
                startActivity(Intent.createChooser(shareIntent, "Chia sẻ hóa đơn qua"));
            } catch (Exception e) {
                Toast.makeText(this, "Không thể chia sẻ hóa đơn", Toast.LENGTH_SHORT).show();
            }
        });
    }
}
