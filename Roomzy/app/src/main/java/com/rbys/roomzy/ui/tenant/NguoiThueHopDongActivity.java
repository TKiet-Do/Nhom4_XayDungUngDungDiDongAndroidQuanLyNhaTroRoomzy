package com.rbys.roomzy.ui.tenant;

import com.rbys.roomzy.R;
import com.rbys.roomzy.ui.BaseActivity;
import com.rbys.roomzy.model.*;
import com.rbys.roomzy.data.*;
import com.rbys.roomzy.util.AppFormatUtils;
import com.rbys.roomzy.util.SessionManager;

import android.os.Bundle;
import android.view.View;
import android.widget.ImageButton;
import android.widget.TextView;

import com.google.android.material.card.MaterialCardView;

import java.text.DecimalFormat;

public class NguoiThueHopDongActivity extends BaseActivity {

    private ImageButton btnBack;
    private MaterialCardView cardContract;
    private TextView tvContractRoom, tvContractStatus;
    private TextView tvContractPeriod, tvDeposit, tvPaymentCycle;
    private TextView tvRoomDetails, tvRoomAmenities;
    private TextView tvTenantName, tvTenantCccd, tvTenantHometown;
    private TextView tvLandlordInfo;
    private TextView tvNoContract;

    private HopDongDataSource hopDongDataSource;
    private KhachThueDataSource khachThueDataSource;
    private PhongTroDataSource phongTroDataSource;
    private TaiKhoanDataSource taiKhoanDataSource;
    private SessionManager sessionManager;
    private final DecimalFormat formatter = new DecimalFormat("#,###");

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_nguoi_thue_hop_dong);

        sessionManager = new SessionManager(this);
        hopDongDataSource = new HopDongDataSource(this);
        khachThueDataSource = new KhachThueDataSource(this);
        phongTroDataSource = new PhongTroDataSource(this);
        taiKhoanDataSource = new TaiKhoanDataSource(this);

        initViews();
        btnBack.setOnClickListener(v -> finish());
    }

    @Override
    protected void onResume() {
        super.onResume();
        loadContract();
    }

    private void initViews() {
        btnBack = findViewById(R.id.btnBack);
        cardContract = findViewById(R.id.cardContract);
        tvContractRoom = findViewById(R.id.tvContractRoom);
        tvContractStatus = findViewById(R.id.tvContractStatus);
        tvContractPeriod = findViewById(R.id.tvContractPeriod);
        tvDeposit = findViewById(R.id.tvDeposit);
        tvPaymentCycle = findViewById(R.id.tvPaymentCycle);

        tvRoomDetails = findViewById(R.id.tvRoomDetails);
        tvRoomAmenities = findViewById(R.id.tvRoomAmenities);

        tvTenantName = findViewById(R.id.tvTenantName);
        tvTenantCccd = findViewById(R.id.tvTenantCccd);
        tvTenantHometown = findViewById(R.id.tvTenantHometown);

        tvLandlordInfo = findViewById(R.id.tvLandlordInfo);
        tvNoContract = findViewById(R.id.tvNoContract);
    }

    private void loadContract() {
        int contractId = getIntent().getIntExtra("contract_id", -1);
        HopDong hd = null;
        if (contractId > 0) {
            hd = hopDongDataSource.layTheoId(contractId);
        } else {
            KhachThue kt = khachThueDataSource.layTheoIdTaiKhoan(sessionManager.getUserId());
            if (kt == null) {
                String phone = sessionManager.getPhone();
                if (phone != null && !phone.isEmpty()) {
                    kt = khachThueDataSource.layTheoSoDienThoai(phone);
                }
            }
            if (kt != null) {
                hd = hopDongDataSource.layTheoKhachThue(kt.getId());
                if (hd == null) {
                    hd = hopDongDataSource.layHopDongGanNhatTheoKhachThue(kt.getId());
                }
            }
        }

        if (hd != null) {
            cardContract.setVisibility(View.VISIBLE);
            tvNoContract.setVisibility(View.GONE);

            tvContractRoom.setText("Phòng " + hd.getTenPhong());
            tvContractPeriod.setText("Thời hạn: " + AppFormatUtils.formatDateRange(hd.getNgayBatDau(), hd.getNgayKetThuc()));
            tvDeposit.setText("Tiền cọc đảm bảo: " + AppFormatUtils.formatCurrency(hd.getTienDatCoc()));
            tvPaymentCycle.setText("Kỳ thanh toán: " + hd.getKyHanDongTien() + " tháng / lần");

            if ("HIEU_LUC".equals(hd.getTrangThai())) {
                tvContractStatus.setText("HIỆU LỰC");
                tvContractStatus.setTextColor(getColor(R.color.status_green_text));
                tvContractStatus.setBackgroundResource(R.drawable.bg_status_green);
            } else {
                tvContractStatus.setText("THANH LÝ");
                tvContractStatus.setTextColor(getColor(R.color.status_grey_text));
                tvContractStatus.setBackgroundResource(R.drawable.bg_status_grey);
            }

            KhachThue kt = khachThueDataSource.layTheoId(hd.getIdKhachThue());
            if (kt != null) {
                tvTenantName.setText("Họ và tên: " + kt.getHoVaTen());
                tvTenantCccd.setText("Số CCCD: " + kt.getSoCccd() + " • SĐT: " + kt.getSoDienThoai());
                String que = kt.getQueQuan() != null ? kt.getQueQuan() : "Chưa cập nhật";
                String ns = kt.getNgaySinh() != null ? AppFormatUtils.formatDate(kt.getNgaySinh()) : "Chưa cập nhật";
                tvTenantHometown.setText("Quê quán: " + que + " • Ngày sinh: " + ns);
            }

            PhongTro room = phongTroDataSource.layTheoId(hd.getIdPhong());
            if (room != null) {
                tvRoomDetails.setText("Giá thuê: " + AppFormatUtils.formatCurrency(room.getGiaThueGoc()) + "/tháng • Diện tích: " + room.getDienTich() + " m²");
                String note = room.getGhiChu();
                tvRoomAmenities.setText("Tiện nghi: " + (note != null && !note.isEmpty() ? note : "Đang cập nhật"));

                TaiKhoan landlord = taiKhoanDataSource.layTheoId(room.getIdQuanLy());
                if (landlord != null) {
                    tvLandlordInfo.setText("Chủ trọ: " + landlord.getHoTen() + " • SĐT: " + landlord.getSoDienThoai());
                }
            }

        } else {
            cardContract.setVisibility(View.GONE);
            tvNoContract.setVisibility(View.VISIBLE);
        }
    }
}
