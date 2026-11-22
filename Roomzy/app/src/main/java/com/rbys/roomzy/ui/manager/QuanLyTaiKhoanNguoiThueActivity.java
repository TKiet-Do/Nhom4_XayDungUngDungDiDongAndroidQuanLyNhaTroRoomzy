package com.rbys.roomzy.ui.manager;

import com.rbys.roomzy.R;
import com.rbys.roomzy.ui.BaseActivity;
import com.rbys.roomzy.model.TaiKhoan;
import com.rbys.roomzy.model.KhachThue;
import com.rbys.roomzy.model.HopDong;
import com.rbys.roomzy.data.TaiKhoanDataSource;
import com.rbys.roomzy.data.KhachThueDataSource;
import com.rbys.roomzy.data.HopDongDataSource;
import com.rbys.roomzy.util.SessionManager;

import android.app.AlertDialog;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.button.MaterialButton;
import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;

import java.util.ArrayList;
import java.util.List;

public class QuanLyTaiKhoanNguoiThueActivity extends BaseActivity {

    private ImageButton btnBack;
    private MaterialButton btnCapTaiKhoan;
    private RecyclerView rvTaiKhoan;
    private TextView tvEmpty, tvAccountCount;

    private TaiKhoanDataSource taiKhoanDataSource;
    private KhachThueDataSource khachThueDataSource;
    private HopDongDataSource hopDongDataSource;
    private SessionManager sessionManager;
    private TenantAccountAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_quan_ly_tai_khoan_nguoi_thue);

        sessionManager = new SessionManager(this);
        taiKhoanDataSource = new TaiKhoanDataSource(this);
        khachThueDataSource = new KhachThueDataSource(this);
        hopDongDataSource = new HopDongDataSource(this);

        initViews();
        setupRecyclerView();
        setupListeners();
    }

    @Override
    protected void onResume() {
        super.onResume();
        loadAccounts();
    }

    private void initViews() {
        btnBack = findViewById(R.id.btnBack);
        btnCapTaiKhoan = findViewById(R.id.btnCapTaiKhoan);
        rvTaiKhoan = findViewById(R.id.rvTaiKhoan);
        tvEmpty = findViewById(R.id.tvEmpty);
        tvAccountCount = findViewById(R.id.tvAccountCount);
    }

    private void setupRecyclerView() {
        rvTaiKhoan.setLayoutManager(new LinearLayoutManager(this));
        adapter = new TenantAccountAdapter(new ArrayList<>(), new TenantAccountAdapter.OnActionListener() {
            @Override
            public void onToggleStatus(TaiKhoan tk) {
                if (isFinishing() || isDestroyed() || tk == null) return;
                String newStatus = "HOAT_DONG".equals(tk.getTrangThai()) ? "BI_KHOA" : "HOAT_DONG";
                String action = "HOAT_DONG".equals(newStatus) ? "mở khóa" : "khóa";
                new AlertDialog.Builder(QuanLyTaiKhoanNguoiThueActivity.this)
                        .setTitle("Xác nhận " + action)
                        .setMessage("Bạn có chắc muốn " + action + " tài khoản của " + tk.getHoTen() + "?")
                        .setPositiveButton("Xác nhận", (d, w) -> {
                            boolean ok = taiKhoanDataSource.capNhatTrangThai(tk.getId(), newStatus);
                            if (ok) {
                                Toast.makeText(QuanLyTaiKhoanNguoiThueActivity.this,
                                        "Đã " + action + " tài khoản " + tk.getHoTen(), Toast.LENGTH_SHORT).show();
                                loadAccounts();
                            }
                        })
                        .setNegativeButton("Hủy", null).show();
            }
        });
        rvTaiKhoan.setAdapter(adapter);
    }

    private void setupListeners() {
        btnBack.setOnClickListener(v -> finish());
        btnCapTaiKhoan.setOnClickListener(v -> showCapTaiKhoanDialog());
    }

    private void loadAccounts() {
        List<TaiKhoan> list = taiKhoanDataSource.layTatCaNguoiThue();
        if (list == null) list = new ArrayList<>();
        if (adapter != null) adapter.updateData(list, khachThueDataSource, hopDongDataSource);
        if (tvEmpty != null && rvTaiKhoan != null) {
            if (list.isEmpty()) {
                tvEmpty.setVisibility(View.VISIBLE);
                rvTaiKhoan.setVisibility(View.GONE);
            } else {
                tvEmpty.setVisibility(View.GONE);
                rvTaiKhoan.setVisibility(View.VISIBLE);
            }
        }
        if (tvAccountCount != null) {
            tvAccountCount.setText(list.size() + " tài khoản người thuê");
        }
    }

    private void showCapTaiKhoanDialog() {
        if (isFinishing() || isDestroyed()) return;
        View dialogView = LayoutInflater.from(this).inflate(R.layout.dialog_cap_tai_khoan, null);
        TextInputEditText etHoTen = dialogView.findViewById(R.id.etHoTen);
        TextInputEditText etSdt = dialogView.findViewById(R.id.etSoDienThoai);
        TextInputEditText etUsername = dialogView.findViewById(R.id.etTenDangNhap);
        TextInputEditText etPassword = dialogView.findViewById(R.id.etMatKhau);
        TextInputLayout tilHoTen = dialogView.findViewById(R.id.tilHoTen);
        TextInputLayout tilSdt = dialogView.findViewById(R.id.tilSoDienThoai);
        TextInputLayout tilUsername = dialogView.findViewById(R.id.tilTenDangNhap);
        TextInputLayout tilPassword = dialogView.findViewById(R.id.tilMatKhau);

        AlertDialog dialog = new AlertDialog.Builder(this)
                .setTitle("Cấp tài khoản người thuê")
                .setView(dialogView)
                .setPositiveButton("Cấp tài khoản", null)
                .setNegativeButton("Hủy", null)
                .create();

        dialog.setOnShowListener(d -> {
            dialog.getButton(AlertDialog.BUTTON_POSITIVE).setOnClickListener(v -> {
                String hoTen = etHoTen.getText() != null ? etHoTen.getText().toString().trim() : "";
                String sdt = etSdt.getText() != null ? etSdt.getText().toString().trim() : "";
                String username = etUsername.getText() != null ? etUsername.getText().toString().trim() : "";
                String password = etPassword.getText() != null ? etPassword.getText().toString().trim() : "";

                tilHoTen.setError(null);
                tilSdt.setError(null);
                tilUsername.setError(null);
                tilPassword.setError(null);

                if (TextUtils.isEmpty(hoTen)) { tilHoTen.setError("Nhập họ và tên"); return; }
                if (TextUtils.isEmpty(sdt) || !sdt.matches("0\\d{9}")) { tilSdt.setError("SĐT không hợp lệ"); return; }
                if (TextUtils.isEmpty(username) || username.length() < 4) { tilUsername.setError("Tối thiểu 4 ký tự"); return; }
                if (TextUtils.isEmpty(password) || password.length() < 8) { tilPassword.setError("Tối thiểu 8 ký tự"); return; }

                TaiKhoan newTk = new TaiKhoan(username, password, hoTen, sdt, "NGUOITHUE");
                long result = taiKhoanDataSource.dangKyNguoiThue(newTk);

                if (result > 0) {
                    KhachThue existing = khachThueDataSource.layTheoSoDienThoai(sdt);
                    if (existing != null) {
                        khachThueDataSource.lienKetTaiKhoan(existing.getId(), (int) result);
                    } else {
                        KhachThue newKt = new KhachThue();
                        newKt.setIdTaiKhoan((int) result);
                        newKt.setHoVaTen(hoTen);
                        newKt.setSoDienThoai(sdt);
                        newKt.setSoCccd("079" + String.format(java.util.Locale.getDefault(), "%09d", result));
                        newKt.setQueQuan("Chưa cập nhật");
                        newKt.setNgaySinh("2000-01-01");
                        khachThueDataSource.them(newKt);
                    }

                    Toast.makeText(this, "Đã cấp tài khoản cho " + hoTen + " thành công!\n"
                            + "Username: " + username + " | Mật khẩu: " + password,
                            Toast.LENGTH_LONG).show();
                    loadAccounts();
                    dialog.dismiss();
                } else if (result == -1) {
                    tilUsername.setError("Tên đăng nhập đã tồn tại");
                } else if (result == -2) {
                    tilSdt.setError("Số điện thoại đã được đăng ký");
                } else {
                    Toast.makeText(this, "Cấp tài khoản thất bại!", Toast.LENGTH_SHORT).show();
                }
            });
        });

        dialog.show();
    }

    static class TenantAccountAdapter extends RecyclerView.Adapter<TenantAccountAdapter.VH> {

        interface OnActionListener {
            void onToggleStatus(TaiKhoan tk);
        }

        private List<TaiKhoan> data;
        private List<String> roomInfos;
        private final OnActionListener listener;

        TenantAccountAdapter(List<TaiKhoan> data, OnActionListener listener) {
            this.data = data;
            this.listener = listener;
            this.roomInfos = new ArrayList<>();
        }

        void updateData(List<TaiKhoan> newData, KhachThueDataSource khachThueDs, HopDongDataSource hopDongDs) {
            this.data = newData;
            this.roomInfos = new ArrayList<>();
            for (TaiKhoan tk : newData) {
                KhachThue kt = khachThueDs.layTheoIdTaiKhoan(tk.getId());
                String roomInfo = "Chưa có phòng";
                if (kt != null) {
                    HopDong hd = hopDongDs.layTheoKhachThue(kt.getId());
                    if (hd == null) {
                        hd = hopDongDs.layHopDongGanNhatTheoKhachThue(kt.getId());
                    }
                    if (hd != null && hd.getTenPhong() != null) {
                        roomInfo = "Phòng: " + hd.getTenPhong();
                    }
                }
                roomInfos.add(roomInfo);
            }
            notifyDataSetChanged();
        }

        @NonNull
        @Override
        public VH onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
            View v = LayoutInflater.from(parent.getContext())
                    .inflate(R.layout.item_tai_khoan_nguoi_thue, parent, false);
            return new VH(v);
        }

        @Override
        public void onBindViewHolder(@NonNull VH h, int pos) {
            TaiKhoan tk = data.get(pos);
            h.tvHoTen.setText(tk.getHoTen());
            h.tvUsername.setText("@" + tk.getTenDangNhap() + " • " + tk.getSoDienThoai());
            String roomInfo = pos < roomInfos.size() ? roomInfos.get(pos) : "";
            h.tvRoom.setText(roomInfo);
            boolean hasRoom = roomInfo.startsWith("Phòng:");
            if (hasRoom) {
                h.tvRoom.setTextColor(h.itemView.getContext().getColor(R.color.primary));
                h.tvRoom.setTypeface(null, android.graphics.Typeface.BOLD);
            } else {
                h.tvRoom.setTextColor(h.itemView.getContext().getColor(R.color.text_secondary));
                h.tvRoom.setTypeface(null, android.graphics.Typeface.ITALIC);
            }
            boolean active = "HOAT_DONG".equals(tk.getTrangThai());
            h.tvStatus.setText(active ? "Hoạt động" : "Bị khóa");
            h.tvStatus.setTextColor(h.itemView.getContext().getColor(active ? R.color.status_green_text : R.color.status_red_text));
            h.tvStatus.setBackgroundResource(active ? R.drawable.bg_status_green : R.drawable.bg_status_red);
            h.btnToggle.setText(active ? "Khóa TK" : "Mở khóa");
            h.btnToggle.setBackgroundTintList(android.content.res.ColorStateList.valueOf(
                    h.itemView.getContext().getColor(active ? R.color.status_red : R.color.status_green)));
            h.btnToggle.setOnClickListener(v -> listener.onToggleStatus(tk));
        }

        @Override
        public int getItemCount() { return data == null ? 0 : data.size(); }

        static class VH extends RecyclerView.ViewHolder {
            TextView tvHoTen, tvUsername, tvRoom, tvStatus;
            MaterialButton btnToggle;
            VH(View v) {
                super(v);
                tvHoTen = v.findViewById(R.id.tvHoTen);
                tvUsername = v.findViewById(R.id.tvUsername);
                tvRoom = v.findViewById(R.id.tvRoom);
                tvStatus = v.findViewById(R.id.tvStatus);
                btnToggle = v.findViewById(R.id.btnToggle);
            }
        }
    }
}

