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
import android.view.View;
import android.widget.ImageButton;
import android.widget.TextView;

import com.google.android.material.card.MaterialCardView;

import java.text.DecimalFormat;

public class NguoiThueHopDongActivity extends BaseActivity {

    private ImageButton btnBack;
    private MaterialCardView cardContract;
    private TextView tvContractRoom, tvContractStatus, tvTenantName, tvContractPeriod, tvDeposit, tvPaymentCycle, tvNoContract;

    private HopDongDataSource hopDongDataSource;
    private KhachThueDataSource khachThueDataSource;
    private SessionManager sessionManager;
    private final DecimalFormat formatter = new DecimalFormat("#,###");

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_nguoi_thue_hop_dong);

        sessionManager = new SessionManager(this);
        hopDongDataSource = new HopDongDataSource(this);
        khachThueDataSource = new KhachThueDataSource(this);

        initViews();
        loadContract();
        btnBack.setOnClickListener(v -> finish());
    }

    private void initViews() {
        btnBack = findViewById(R.id.btnBack);
        cardContract = findViewById(R.id.cardContract);
        tvContractRoom = findViewById(R.id.tvContractRoom);
        tvContractStatus = findViewById(R.id.tvContractStatus);
        tvTenantName = findViewById(R.id.tvTenantName);
        tvContractPeriod = findViewById(R.id.tvContractPeriod);
        tvDeposit = findViewById(R.id.tvDeposit);
        tvPaymentCycle = findViewById(R.id.tvPaymentCycle);
        tvNoContract = findViewById(R.id.tvNoContract);
    }

    private void loadContract() {
        int contractId = getIntent().getIntExtra("contract_id", -1);
        HopDong hd = null;
        if (contractId > 0) {
            hd = hopDongDataSource.layTheoId(contractId);
        } else {
            KhachThue kt = khachThueDataSource.layTheoIdTaiKhoan(sessionManager.getUserId());
            if (kt != null) {
                hd = hopDongDataSource.layTheoKhachThue(kt.getId());
            }
        }

        if (hd != null) {
            cardContract.setVisibility(View.VISIBLE);
            tvNoContract.setVisibility(View.GONE);

            tvContractRoom.setText("Phòng " + hd.getTenPhong());
            tvTenantName.setText("Người thuê: " + hd.getTenKhachThue());
            tvContractPeriod.setText("Thời hạn: " + hd.getNgayBatDau() + " ~ " + hd.getNgayKetThuc());
            tvDeposit.setText("Tiền cọc: " + formatter.format(hd.getTienDatCoc()) + " đ");
            tvPaymentCycle.setText("Kỳ thanh toán: " + hd.getKyHanDongTien() + " tháng / lần");

            if ("HIEU_LUC".equals(hd.getTrangThai())) {
                tvContractStatus.setText("HIỆU LỰC");
                tvContractStatus.setBackgroundResource(R.drawable.bg_status_green);
            } else {
                tvContractStatus.setText("THANH LÝ");
                tvContractStatus.setBackgroundResource(R.drawable.bg_status_blue);
            }
        } else {
            cardContract.setVisibility(View.GONE);
            tvNoContract.setVisibility(View.VISIBLE);
        }
    }
}
