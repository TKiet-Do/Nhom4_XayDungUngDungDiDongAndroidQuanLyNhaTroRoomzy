package com.rbys.roomzy.ui.manager;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AlertDialog;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.button.MaterialButton;
import com.rbys.roomzy.R;
import com.rbys.roomzy.data.PhongTroDataSource;
import com.rbys.roomzy.data.YeuCauThueDataSource;
import com.rbys.roomzy.model.YeuCauThue;
import com.rbys.roomzy.ui.BaseActivity;
import com.rbys.roomzy.util.AppFormatUtils;
import com.rbys.roomzy.util.SessionManager;

import java.util.ArrayList;
import java.util.List;

public class DuyetYeuCauThueActivity extends BaseActivity {

    private ImageButton btnBack;
    private TextView tvEmptyRequests;
    private RecyclerView rvRentRequests;

    private SessionManager sessionManager;
    private YeuCauThueDataSource yeuCauThueDataSource;
    private PhongTroDataSource phongTroDataSource;
    private int managerId;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_duyet_yeu_cau_thue);

        sessionManager = new SessionManager(this);
        managerId = sessionManager.getUserId();
        yeuCauThueDataSource = new YeuCauThueDataSource(this);
        phongTroDataSource = new PhongTroDataSource(this);

        btnBack = findViewById(R.id.btnBack);
        tvEmptyRequests = findViewById(R.id.tvEmptyRequests);
        rvRentRequests = findViewById(R.id.rvRentRequests);
        rvRentRequests.setLayoutManager(new LinearLayoutManager(this));

        btnBack.setOnClickListener(v -> finish());
    }

    @Override
    protected void onResume() {
        super.onResume();
        loadRequests();
    }

    private void loadRequests() {
        List<YeuCauThue> list = yeuCauThueDataSource.layDanhSachChoQuanLy(managerId);
        if (list.isEmpty()) {
            tvEmptyRequests.setVisibility(View.VISIBLE);
            rvRentRequests.setVisibility(View.GONE);
        } else {
            tvEmptyRequests.setVisibility(View.GONE);
            rvRentRequests.setVisibility(View.VISIBLE);
            rvRentRequests.setAdapter(new RentRequestAdapter(list));
        }
    }

    private void handleApprove(YeuCauThue req) {
        if (phongTroDataSource.coHopDongHieuLuc(req.getIdPhong())) {
            Toast.makeText(this, "Phòng " + req.getTenPhong() + " hiện đã có hợp đồng hiệu lực!", Toast.LENGTH_LONG).show();
            return;
        }
        new AlertDialog.Builder(this)
                .setTitle("Chấp nhận yêu cầu thuê phòng")
                .setMessage("Chấp nhận cho khách " + req.getTenKhachThue() + " thuê phòng " + req.getTenPhong() + " và chuyển đến bước lập hợp đồng?")
                .setPositiveButton("Chấp nhận", (dialog, which) -> {
                    boolean ok = yeuCauThueDataSource.chapNhanYeuCau(req.getId(), req.getIdPhong());
                    if (ok) {
                        Toast.makeText(this, "Đã chấp nhận yêu cầu! Vui lòng hoàn tất lập hợp đồng.", Toast.LENGTH_SHORT).show();
                        Intent intent = new Intent(this, LapHopDongActivity.class);
                        intent.putExtra("room_id", req.getIdPhong());
                        intent.putExtra("tenant_id", req.getIdKhachThue());
                        startActivity(intent);
                    } else {
                        Toast.makeText(this, "Không thể chấp nhận yêu cầu này!", Toast.LENGTH_SHORT).show();
                        loadRequests();
                    }
                })
                .setNegativeButton("Hủy", null)
                .show();
    }

    private void handleReject(YeuCauThue req) {
        new AlertDialog.Builder(this)
                .setTitle("Từ chối yêu cầu")
                .setMessage("Bạn có chắc chắn muốn từ chối yêu cầu thuê phòng " + req.getTenPhong() + " của " + req.getTenKhachThue() + "?")
                .setPositiveButton("Từ chối", (dialog, which) -> {
                    if (yeuCauThueDataSource.capNhatTrangThai(req.getId(), "TU_CHOI")) {
                        Toast.makeText(this, "Đã từ chối yêu cầu.", Toast.LENGTH_SHORT).show();
                        loadRequests();
                    } else {
                        Toast.makeText(this, "Thao tác thất bại!", Toast.LENGTH_SHORT).show();
                    }
                })
                .setNegativeButton("Hủy", null)
                .show();
    }

    private class RentRequestAdapter extends RecyclerView.Adapter<RentRequestAdapter.RequestViewHolder> {

        private final List<YeuCauThue> items;

        RentRequestAdapter(List<YeuCauThue> items) {
            this.items = items != null ? items : new ArrayList<>();
        }

        @NonNull
        @Override
        public RequestViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
            View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_yeu_cau_thue, parent, false);
            return new RequestViewHolder(view);
        }

        @Override
        public void onBindViewHolder(@NonNull RequestViewHolder holder, int position) {
            YeuCauThue req = items.get(position);
            holder.tvRequestTenantName.setText(req.getTenKhachThue() != null ? req.getTenKhachThue() : "--");
            holder.tvRequestTenantPhone.setText("SĐT: " + (req.getSdtKhachThue() != null ? req.getSdtKhachThue() : "--"));
            holder.tvRequestRoomInfo.setText("Phòng " + req.getTenPhong() + " • " + AppFormatUtils.formatCurrency(req.getGiaThuePhong()) + "/tháng");
            holder.tvRequestDate.setText("Ngày gửi: " + AppFormatUtils.formatDateTime(req.getNgayGui()));

            String note = req.getGhiChu();
            if (note != null && !note.trim().isEmpty()) {
                holder.tvRequestNote.setVisibility(View.VISIBLE);
                holder.tvRequestNote.setText("Ghi chú: " + note);
            } else {
                holder.tvRequestNote.setVisibility(View.GONE);
            }

            if ("DA_CHAP_NHAN".equals(req.getTrangThai())) {
                holder.tvRequestStatus.setText("ĐÃ CHẤP NHẬN");
                holder.tvRequestStatus.setTextColor(ContextCompat.getColor(DuyetYeuCauThueActivity.this, R.color.status_green_text));
                holder.tvRequestStatus.setBackgroundResource(R.drawable.bg_status_green);
                holder.llActionButtons.setVisibility(View.GONE);
            } else if ("TU_CHOI".equals(req.getTrangThai())) {
                holder.tvRequestStatus.setText("TỪ CHỐI");
                holder.tvRequestStatus.setTextColor(ContextCompat.getColor(DuyetYeuCauThueActivity.this, R.color.status_red));
                holder.tvRequestStatus.setBackgroundResource(R.drawable.bg_status_orange);
                holder.llActionButtons.setVisibility(View.GONE);
            } else {
                holder.tvRequestStatus.setText("CHỜ DUYỆT");
                holder.tvRequestStatus.setTextColor(ContextCompat.getColor(DuyetYeuCauThueActivity.this, R.color.status_orange_text));
                holder.tvRequestStatus.setBackgroundResource(R.drawable.bg_status_orange);
                holder.llActionButtons.setVisibility(View.VISIBLE);
                holder.btnApproveRequest.setOnClickListener(v -> handleApprove(req));
                holder.btnRejectRequest.setOnClickListener(v -> handleReject(req));
            }
        }

        @Override
        public int getItemCount() {
            return items.size();
        }

        class RequestViewHolder extends RecyclerView.ViewHolder {
            TextView tvRequestTenantName, tvRequestTenantPhone, tvRequestStatus, tvRequestRoomInfo, tvRequestDate, tvRequestNote;
            LinearLayout llActionButtons;
            MaterialButton btnRejectRequest, btnApproveRequest;

            RequestViewHolder(@NonNull View itemView) {
                super(itemView);
                tvRequestTenantName = itemView.findViewById(R.id.tvRequestTenantName);
                tvRequestTenantPhone = itemView.findViewById(R.id.tvRequestTenantPhone);
                tvRequestStatus = itemView.findViewById(R.id.tvRequestStatus);
                tvRequestRoomInfo = itemView.findViewById(R.id.tvRequestRoomInfo);
                tvRequestDate = itemView.findViewById(R.id.tvRequestDate);
                tvRequestNote = itemView.findViewById(R.id.tvRequestNote);
                llActionButtons = itemView.findViewById(R.id.llActionButtons);
                btnRejectRequest = itemView.findViewById(R.id.btnRejectRequest);
                btnApproveRequest = itemView.findViewById(R.id.btnApproveRequest);
            }
        }
    }
}
