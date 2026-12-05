package com.rbys.roomzy.ui.tenant;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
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
import com.google.android.material.card.MaterialCardView;
import com.rbys.roomzy.R;
import com.rbys.roomzy.data.HopDongDataSource;
import com.rbys.roomzy.data.KhachThueDataSource;
import com.rbys.roomzy.data.PhongTroDataSource;
import com.rbys.roomzy.data.TaiKhoanDataSource;
import com.rbys.roomzy.data.YeuCauThueDataSource;
import com.rbys.roomzy.model.HopDong;
import com.rbys.roomzy.model.KhachThue;
import com.rbys.roomzy.model.PhongTro;
import com.rbys.roomzy.model.TaiKhoan;
import com.rbys.roomzy.model.YeuCauThue;
import com.rbys.roomzy.ui.BaseActivity;
import com.rbys.roomzy.util.AppFormatUtils;
import com.rbys.roomzy.util.SessionManager;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Set;

public class DangKyThuePhongActivity extends BaseActivity {

    private ImageButton btnBack;
    private MaterialCardView cardHasContractNotice;
    private LinearLayout llMyRequestsSection, llMyRequestsContainer;
    private TextView tvEmptyAvailableRooms;
    private RecyclerView rvAvailableRooms;

    private SessionManager sessionManager;
    private KhachThueDataSource khachThueDataSource;
    private HopDongDataSource hopDongDataSource;
    private PhongTroDataSource phongTroDataSource;
    private TaiKhoanDataSource taiKhoanDataSource;
    private YeuCauThueDataSource yeuCauThueDataSource;

    private KhachThue currentTenant;
    private boolean hasActiveContract = false;
    private final Set<Integer> pendingRoomIds = new HashSet<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_dang_ky_thue_phong);

        sessionManager = new SessionManager(this);
        khachThueDataSource = new KhachThueDataSource(this);
        hopDongDataSource = new HopDongDataSource(this);
        phongTroDataSource = new PhongTroDataSource(this);
        taiKhoanDataSource = new TaiKhoanDataSource(this);
        yeuCauThueDataSource = new YeuCauThueDataSource(this);

        initViews();
        btnBack.setOnClickListener(v -> finish());
        loadData();
    }

    private void initViews() {
        btnBack = findViewById(R.id.btnBack);
        cardHasContractNotice = findViewById(R.id.cardHasContractNotice);
        llMyRequestsSection = findViewById(R.id.llMyRequestsSection);
        llMyRequestsContainer = findViewById(R.id.llMyRequestsContainer);
        tvEmptyAvailableRooms = findViewById(R.id.tvEmptyAvailableRooms);
        rvAvailableRooms = findViewById(R.id.rvAvailableRooms);
        rvAvailableRooms.setLayoutManager(new LinearLayoutManager(this));
    }

    private void loadData() {
        int userId = sessionManager.getUserId();
        currentTenant = khachThueDataSource.layTheoIdTaiKhoan(userId);
        if (currentTenant == null) {
            Toast.makeText(this, "Không tìm thấy thông tin khách thuê!", Toast.LENGTH_SHORT).show();
            finish();
            return;
        }

        HopDong activeContract = hopDongDataSource.layTheoKhachThue(currentTenant.getId());
        hasActiveContract = activeContract != null;
        cardHasContractNotice.setVisibility(hasActiveContract ? View.VISIBLE : View.GONE);

        pendingRoomIds.clear();
        List<YeuCauThue> myRequests = yeuCauThueDataSource.layDanhSachCuaKhach(currentTenant.getId());
        renderMyRequests(myRequests);

        List<PhongTro> availableRooms = phongTroDataSource.layTatCaPhongTrong();
        if (availableRooms.isEmpty()) {
            tvEmptyAvailableRooms.setVisibility(View.VISIBLE);
            rvAvailableRooms.setVisibility(View.GONE);
        } else {
            tvEmptyAvailableRooms.setVisibility(View.GONE);
            rvAvailableRooms.setVisibility(View.VISIBLE);
            rvAvailableRooms.setAdapter(new AvailableRoomAdapter(availableRooms));
        }
    }

    private void renderMyRequests(List<YeuCauThue> requests) {
        llMyRequestsContainer.removeAllViews();
        if (requests == null || requests.isEmpty()) {
            llMyRequestsSection.setVisibility(View.GONE);
            return;
        }
        llMyRequestsSection.setVisibility(View.VISIBLE);
        for (YeuCauThue req : requests) {
            if ("CHO_DUYET".equals(req.getTrangThai())) {
                pendingRoomIds.add(req.getIdPhong());
            }
            MaterialCardView card = new MaterialCardView(this);
            LinearLayout.LayoutParams cardParams = new LinearLayout.LayoutParams(
                    LinearLayout.LayoutParams.MATCH_PARENT, LinearLayout.LayoutParams.WRAP_CONTENT);
            cardParams.bottomMargin = 16;
            card.setLayoutParams(cardParams);
            card.setRadius(24f);
            card.setCardElevation(2f);
            card.setCardBackgroundColor(ContextCompat.getColor(this, R.color.surface));
            card.setStrokeColor(ContextCompat.getColor(this, R.color.border));
            card.setStrokeWidth(2);

            LinearLayout content = new LinearLayout(this);
            content.setOrientation(LinearLayout.VERTICAL);
            content.setPadding(32, 24, 32, 24);

            LinearLayout topRow = new LinearLayout(this);
            topRow.setOrientation(LinearLayout.HORIZONTAL);
            topRow.setLayoutParams(new LinearLayout.LayoutParams(
                    LinearLayout.LayoutParams.MATCH_PARENT, LinearLayout.LayoutParams.WRAP_CONTENT));

            TextView tvTitle = new TextView(this);
            tvTitle.setLayoutParams(new LinearLayout.LayoutParams(
                    0, LinearLayout.LayoutParams.WRAP_CONTENT, 1f));
            tvTitle.setText("Phòng " + req.getTenPhong() + " • " + AppFormatUtils.formatCurrency(req.getGiaThuePhong()));
            tvTitle.setTextColor(ContextCompat.getColor(this, R.color.text_primary));
            tvTitle.setTextSize(14f);
            tvTitle.setTypeface(null, android.graphics.Typeface.BOLD);
            topRow.addView(tvTitle);

            TextView tvStatus = new TextView(this);
            tvStatus.setPadding(20, 6, 20, 6);
            tvStatus.setTextSize(11f);
            tvStatus.setTypeface(null, android.graphics.Typeface.BOLD);
            if ("DA_CHAP_NHAN".equals(req.getTrangThai())) {
                tvStatus.setText("ĐÃ CHẤP NHẬN");
                tvStatus.setTextColor(ContextCompat.getColor(this, R.color.status_green_text));
                tvStatus.setBackgroundResource(R.drawable.bg_status_green);
            } else if ("TU_CHOI".equals(req.getTrangThai())) {
                tvStatus.setText("TỪ CHỐI");
                tvStatus.setTextColor(ContextCompat.getColor(this, R.color.status_red));
                tvStatus.setBackgroundResource(R.drawable.bg_status_orange);
            } else {
                tvStatus.setText("CHỜ DUYỆT");
                tvStatus.setTextColor(ContextCompat.getColor(this, R.color.status_orange_text));
                tvStatus.setBackgroundResource(R.drawable.bg_status_orange);
            }
            topRow.addView(tvStatus);
            content.addView(topRow);

            TextView tvDate = new TextView(this);
            tvDate.setText("Ngày gửi: " + AppFormatUtils.formatDateTime(req.getNgayGui()));
            tvDate.setTextColor(ContextCompat.getColor(this, R.color.text_secondary));
            tvDate.setTextSize(12f);
            tvDate.setPadding(0, 6, 0, 0);
            content.addView(tvDate);

            if (req.getGhiChu() != null && !req.getGhiChu().trim().isEmpty()) {
                TextView tvNote = new TextView(this);
                tvNote.setText("Ghi chú: " + req.getGhiChu());
                tvNote.setTextColor(ContextCompat.getColor(this, R.color.text_secondary));
                tvNote.setTextSize(12f);
                tvNote.setPadding(0, 4, 0, 0);
                content.addView(tvNote);
            }

            if ("CHO_DUYET".equals(req.getTrangThai())) {
                MaterialButton btnCancel = new MaterialButton(this, null, com.google.android.material.R.attr.materialButtonOutlinedStyle);
                btnCancel.setText("Hủy yêu cầu");
                btnCancel.setTextSize(12f);
                LinearLayout.LayoutParams btnParams = new LinearLayout.LayoutParams(
                        LinearLayout.LayoutParams.WRAP_CONTENT, LinearLayout.LayoutParams.WRAP_CONTENT);
                btnParams.topMargin = 12;
                btnCancel.setLayoutParams(btnParams);
                btnCancel.setOnClickListener(v -> {
                    if (yeuCauThueDataSource.huyYeuCau(req.getId(), currentTenant.getId())) {
                        Toast.makeText(this, "Đã hủy yêu cầu thuê phòng.", Toast.LENGTH_SHORT).show();
                        loadData();
                    }
                });
                content.addView(btnCancel);
            }

            card.addView(content);
            llMyRequestsContainer.addView(card);
        }
    }

    private void showRequestDialog(PhongTro room) {
        if (hasActiveContract) {
            Toast.makeText(this, "Bạn đã có hợp đồng thuê phòng hiệu lực!", Toast.LENGTH_SHORT).show();
            return;
        }
        EditText etNote = new EditText(this);
        etNote.setHint("Ghi chú cho chủ trọ (VD: ngày dự kiến dọn vào, số người ở...)");
        etNote.setPadding(40, 28, 40, 28);

        new AlertDialog.Builder(this)
                .setTitle("Đăng ký thuê phòng " + room.getSoPhong())
                .setMessage("Giá thuê: " + AppFormatUtils.formatCurrency(room.getGiaThueGoc()) + "/tháng\n"
                        + "Sau khi gửi yêu cầu, quản lý sẽ xem xét và duyệt tạo hợp đồng cho bạn.")
                .setView(etNote)
                .setPositiveButton("Gửi yêu cầu", (dialog, which) -> {
                    String note = etNote.getText() != null ? etNote.getText().toString().trim() : "";
                    String now = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.getDefault()).format(new Date());
                    YeuCauThue yct = new YeuCauThue(room.getId(), currentTenant.getId(), now, note, "CHO_DUYET");
                    long result = yeuCauThueDataSource.gui(yct);
                    if (result > 0) {
                        Toast.makeText(this, "Đã gửi yêu cầu thuê phòng " + room.getSoPhong() + "!", Toast.LENGTH_LONG).show();
                        loadData();
                    } else if (result == -1) {
                        Toast.makeText(this, "Bạn đã gửi yêu cầu cho phòng này rồi.", Toast.LENGTH_SHORT).show();
                    } else if (result == -2) {
                        Toast.makeText(this, "Phòng này hiện không còn trống.", Toast.LENGTH_SHORT).show();
                        loadData();
                    } else {
                        Toast.makeText(this, "Gửi yêu cầu thất bại!", Toast.LENGTH_SHORT).show();
                    }
                })
                .setNegativeButton("Hủy", null)
                .show();
    }

    private class AvailableRoomAdapter extends RecyclerView.Adapter<AvailableRoomAdapter.RoomViewHolder> {

        private final List<PhongTro> rooms;

        AvailableRoomAdapter(List<PhongTro> rooms) {
            this.rooms = rooms != null ? rooms : new ArrayList<>();
        }

        @NonNull
        @Override
        public RoomViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
            View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_phong_de_thue, parent, false);
            return new RoomViewHolder(view);
        }

        @Override
        public void onBindViewHolder(@NonNull RoomViewHolder holder, int position) {
            PhongTro room = rooms.get(position);
            holder.tvRoomNumber.setText("Phòng " + room.getSoPhong());
            holder.tvRoomPrice.setText(AppFormatUtils.formatCurrency(room.getGiaThueGoc()) + "/tháng");
            holder.tvRoomSpecs.setText("Diện tích: " + room.getDienTich() + " m² • Tối đa: " + room.getSucChuaToiDa() + " người");
            String note = room.getGhiChu();
            holder.tvRoomNote.setText("Tiện nghi: " + (note != null && !note.trim().isEmpty() ? note : "Cơ bản"));

            TaiKhoan landlord = taiKhoanDataSource.layTheoId(room.getIdQuanLy());
            if (landlord != null) {
                holder.tvLandlordInfo.setText("Chủ trọ: " + landlord.getHoTen() + " • SĐT: " + landlord.getSoDienThoai());
            } else {
                holder.tvLandlordInfo.setText("Chủ trọ: Đang cập nhật");
            }

            boolean alreadyRequested = pendingRoomIds.contains(room.getId());
            if (hasActiveContract) {
                holder.btnRequestRent.setEnabled(false);
                holder.btnRequestRent.setText("Bạn đã có phòng thuê");
            } else if (alreadyRequested) {
                holder.btnRequestRent.setEnabled(false);
                holder.btnRequestRent.setText("Đã gửi yêu cầu (Chờ duyệt)");
            } else {
                holder.btnRequestRent.setEnabled(true);
                holder.btnRequestRent.setText("Đăng ký thuê phòng này");
                holder.btnRequestRent.setOnClickListener(v -> showRequestDialog(room));
            }
        }

        @Override
        public int getItemCount() {
            return rooms.size();
        }

        class RoomViewHolder extends RecyclerView.ViewHolder {
            TextView tvRoomNumber, tvRoomPrice, tvRoomSpecs, tvRoomNote, tvLandlordInfo;
            MaterialButton btnRequestRent;

            RoomViewHolder(@NonNull View itemView) {
                super(itemView);
                tvRoomNumber = itemView.findViewById(R.id.tvRoomNumber);
                tvRoomPrice = itemView.findViewById(R.id.tvRoomPrice);
                tvRoomSpecs = itemView.findViewById(R.id.tvRoomSpecs);
                tvRoomNote = itemView.findViewById(R.id.tvRoomNote);
                tvLandlordInfo = itemView.findViewById(R.id.tvLandlordInfo);
                btnRequestRent = itemView.findViewById(R.id.btnRequestRent);
            }
        }
    }
}
