package com.rbys.roomzy.ui.manager;

import com.rbys.roomzy.R;
import com.rbys.roomzy.ui.BaseActivity;
import com.rbys.roomzy.model.DichVu;
import com.rbys.roomzy.model.PhongTro;
import com.rbys.roomzy.data.DichVuDataSource;
import com.rbys.roomzy.data.PhongTroDataSource;
import com.rbys.roomzy.data.PhongTroDichVuDataSource;
import com.rbys.roomzy.adapter.DichVuAdapter;
import com.rbys.roomzy.util.AppFormatUtils;
import com.rbys.roomzy.util.SessionManager;

import android.app.AlertDialog;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.CheckBox;
import android.widget.ImageButton;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.button.MaterialButton;
import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class QuanLyDichVuActivity extends BaseActivity {

    private ImageButton btnBack;
    private MaterialButton btnAddService, btnInitDefault;
    private RecyclerView rvDichVu;
    private TextView tvEmpty, tvServiceCount;

    private DichVuDataSource dichVuDataSource;
    private PhongTroDataSource phongTroDataSource;
    private PhongTroDichVuDataSource phongTroDichVuDataSource;
    private SessionManager sessionManager;
    private DichVuAdapter adapter;
    private int managerId;

    private static final String[] DON_VI_OPTIONS = {"kWh", "Khối", "Phòng", "Xe", "Người", "Tháng"};

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_quan_ly_dich_vu);

        sessionManager = new SessionManager(this);
        managerId = sessionManager.getUserId();
        dichVuDataSource = new DichVuDataSource(this);
        phongTroDataSource = new PhongTroDataSource(this);
        phongTroDichVuDataSource = new PhongTroDichVuDataSource(this);

        initViews();
        setupRecyclerView();
        setupListeners();
    }

    @Override
    protected void onResume() {
        super.onResume();
        loadServices();
    }

    private void initViews() {
        btnBack = findViewById(R.id.btnBack);
        btnAddService = findViewById(R.id.btnAddService);
        btnInitDefault = findViewById(R.id.btnInitDefault);
        rvDichVu = findViewById(R.id.rvDichVu);
        tvEmpty = findViewById(R.id.tvEmpty);
        tvServiceCount = findViewById(R.id.tvServiceCount);
    }

    private void setupRecyclerView() {
        rvDichVu.setLayoutManager(new LinearLayoutManager(this));
        adapter = new DichVuAdapter(new ArrayList<>(), new DichVuAdapter.OnActionListener() {
            @Override
            public void onEdit(DichVu dv) {
                showDichVuDialog(dv);
            }

            @Override
            public void onDelete(DichVu dv) {
                confirmDelete(dv);
            }

            @Override
            public void onApply(DichVu dv) {
                showApDungDialog(dv);
            }
        });
        rvDichVu.setAdapter(adapter);
    }

    private void setupListeners() {
        btnBack.setOnClickListener(v -> finish());
        btnAddService.setOnClickListener(v -> showDichVuDialog(null));
        btnInitDefault.setOnClickListener(v -> {
            if (isFinishing() || isDestroyed()) return;
            new AlertDialog.Builder(this)
                    .setTitle("Tạo dịch vụ mặc định")
                    .setMessage("Hệ thống sẽ tạo các dịch vụ mặc định: Điện sinh hoạt, Nước sinh hoạt, Wifi, Vệ sinh. Chỉ thực hiện nếu chưa có dịch vụ nào.")
                    .setPositiveButton("Tạo", (d, w) -> {
                        dichVuDataSource.taoMacDinh(managerId);
                        loadServices();
                        Toast.makeText(this, "Đã tạo dịch vụ mặc định!", Toast.LENGTH_SHORT).show();
                    })
                    .setNegativeButton("Hủy", null)
                    .show();
        });
    }

    private void loadServices() {
        List<DichVu> list = dichVuDataSource.layTatCa(managerId);
        if (list == null) list = new ArrayList<>();

        Map<Integer, Integer> countMap = new HashMap<>();
        for (DichVu dv : list) {
            countMap.put(dv.getId(), phongTroDichVuDataSource.demSoPhongTheoDichVu(dv.getId()));
        }

        if (adapter != null) adapter.updateData(list, countMap);
        if (tvEmpty != null && rvDichVu != null) {
            if (list.isEmpty()) {
                tvEmpty.setVisibility(View.VISIBLE);
                rvDichVu.setVisibility(View.GONE);
            } else {
                tvEmpty.setVisibility(View.GONE);
                rvDichVu.setVisibility(View.VISIBLE);
            }
        }
        if (tvServiceCount != null) {
            tvServiceCount.setText(list.size() + " dịch vụ đang quản lý");
        }
    }

    private void showApDungDialog(DichVu dv) {
        if (isFinishing() || isDestroyed() || dv == null) return;
        View dialogView = LayoutInflater.from(this).inflate(R.layout.dialog_ap_dung_dich_vu, null);

        TextView tvTitle = dialogView.findViewById(R.id.tvDialogTitle);
        TextView tvSubtitle = dialogView.findViewById(R.id.tvDialogSubtitle);
        TextView tvSelectedCount = dialogView.findViewById(R.id.tvSelectedCount);
        TextView btnSelectAll = dialogView.findViewById(R.id.btnSelectAll);
        TextView btnDeselectAll = dialogView.findViewById(R.id.btnDeselectAll);
        RecyclerView rvRooms = dialogView.findViewById(R.id.rvRoomsSelection);
        TextView tvEmptyRooms = dialogView.findViewById(R.id.tvEmptyRooms);

        tvTitle.setText("Áp dụng: " + dv.getTenDichVu());
        tvSubtitle.setText(AppFormatUtils.formatCurrency(dv.getDonGia()) + " / " + dv.getDonViTinh() +
                (dv.getLaDichVuDongHo() == 1 ? " (Theo đồng hồ)" : " (Cố định/tháng)"));

        List<PhongTro> rawRooms = phongTroDataSource.layTatCa(managerId);
        final List<PhongTro> allRooms = new ArrayList<>();
        if (rawRooms != null) {
            for (PhongTro pt : rawRooms) {
                if ("DANG_THUE".equals(pt.getTrangThai())) {
                    allRooms.add(pt);
                }
            }
        }

        List<Integer> appliedIds = phongTroDichVuDataSource.layDanhSachIdPhongTheoDichVu(dv.getId());
        // Chỉ giữ lại các phòng vẫn còn trong allRooms (đang thuê)
        Set<Integer> activeRoomIds = new HashSet<>();
        for (PhongTro pt : allRooms) {
            activeRoomIds.add(pt.getId());
        }
        Set<Integer> selectedRoomIds = new HashSet<>();
        for (Integer id : appliedIds) {
            if (activeRoomIds.contains(id)) {
                selectedRoomIds.add(id);
            }
        }

        Runnable updateCountDisplay = () -> {
            if (tvSelectedCount != null) {
                tvSelectedCount.setText("Đã chọn: " + selectedRoomIds.size() + " phòng");
            }
        };
        updateCountDisplay.run();

        if (allRooms.isEmpty()) {
            tvEmptyRooms.setVisibility(View.VISIBLE);
            rvRooms.setVisibility(View.GONE);
        } else {
            tvEmptyRooms.setVisibility(View.GONE);
            rvRooms.setVisibility(View.VISIBLE);
        }

        RoomSelectionAdapter roomAdapter = new RoomSelectionAdapter(allRooms, selectedRoomIds, updateCountDisplay);
        rvRooms.setLayoutManager(new LinearLayoutManager(this));
        rvRooms.setAdapter(roomAdapter);

        btnSelectAll.setOnClickListener(v -> {
            for (PhongTro pt : allRooms) {
                selectedRoomIds.add(pt.getId());
            }
            roomAdapter.notifyDataSetChanged();
            updateCountDisplay.run();
        });

        btnDeselectAll.setOnClickListener(v -> {
            selectedRoomIds.clear();
            roomAdapter.notifyDataSetChanged();
            updateCountDisplay.run();
        });

        AlertDialog dialog = new AlertDialog.Builder(this)
                .setView(dialogView)
                .setPositiveButton("Lưu áp dụng", (d, which) -> {
                    phongTroDichVuDataSource.capNhatApDungChoDichVu(dv.getId(), new ArrayList<>(selectedRoomIds));
                    Toast.makeText(this, "Đã lưu áp dụng dịch vụ cho " + selectedRoomIds.size() + " phòng!", Toast.LENGTH_SHORT).show();
                    loadServices();
                })
                .setNegativeButton("Hủy", null)
                .create();

        dialog.show();
    }

    private void showDichVuDialog(DichVu editDv) {
        if (isFinishing() || isDestroyed()) return;
        boolean isEdit = editDv != null;
        View dialogView = LayoutInflater.from(this).inflate(R.layout.dialog_them_sua_dich_vu, null);

        TextInputEditText etTen = dialogView.findViewById(R.id.etTenDichVu);
        TextInputEditText etDonGia = dialogView.findViewById(R.id.etDonGia);
        TextInputLayout tilTen = dialogView.findViewById(R.id.tilTenDichVu);
        TextInputLayout tilDonGia = dialogView.findViewById(R.id.tilDonGia);
        Spinner spDonVi = dialogView.findViewById(R.id.spDonViTinh);
        CheckBox cbDongHo = dialogView.findViewById(R.id.cbLaDongHo);

        ArrayAdapter<String> spinnerAdapter = new ArrayAdapter<>(this,
                android.R.layout.simple_spinner_dropdown_item, DON_VI_OPTIONS);
        spDonVi.setAdapter(spinnerAdapter);

        if (isEdit) {
            etTen.setText(editDv.getTenDichVu());
            etDonGia.setText(String.valueOf((long) editDv.getDonGia()));
            cbDongHo.setChecked(editDv.getLaDichVuDongHo() == 1);
            for (int i = 0; i < DON_VI_OPTIONS.length; i++) {
                if (DON_VI_OPTIONS[i].equalsIgnoreCase(editDv.getDonViTinh())) {
                    spDonVi.setSelection(i);
                    break;
                }
            }
        }

        AlertDialog dialog = new AlertDialog.Builder(this)
                .setTitle(isEdit ? "Sửa dịch vụ" : "Thêm dịch vụ mới")
                .setView(dialogView)
                .setPositiveButton(isEdit ? "Lưu" : "Thêm", null)
                .setNegativeButton("Hủy", null)
                .create();

        dialog.setOnShowListener(d -> {
            dialog.getButton(AlertDialog.BUTTON_POSITIVE).setOnClickListener(v -> {
                String ten = etTen.getText() != null ? etTen.getText().toString().trim() : "";
                String donGiaStr = etDonGia.getText() != null ? etDonGia.getText().toString().trim() : "";
                String donVi = (String) spDonVi.getSelectedItem();

                tilTen.setError(null);
                tilDonGia.setError(null);

                if (TextUtils.isEmpty(ten)) {
                    tilTen.setError("Vui lòng nhập tên dịch vụ");
                    return;
                }
                if (TextUtils.isEmpty(donGiaStr)) {
                    tilDonGia.setError("Vui lòng nhập đơn giá");
                    return;
                }

                double donGia;
                try {
                    String sanitized = donGiaStr.replace(",", "").replace(".", "").replace(" ", "");
                    donGia = Double.parseDouble(sanitized);
                    if (donGia < 0) throw new NumberFormatException();
                } catch (NumberFormatException e) {
                    tilDonGia.setError("Đơn giá không hợp lệ");
                    return;
                }

                int laDongHo = cbDongHo.isChecked() ? 1 : 0;

                if (isEdit) {
                    editDv.setTenDichVu(ten);
                    editDv.setDonGia(donGia);
                    editDv.setDonViTinh(donVi);
                    editDv.setLaDichVuDongHo(laDongHo);
                    boolean ok = dichVuDataSource.capNhat(editDv);
                    if (ok) {
                        Toast.makeText(this, "Cập nhật dịch vụ thành công!", Toast.LENGTH_SHORT).show();
                        loadServices();
                        dialog.dismiss();
                    } else {
                        tilTen.setError("Tên dịch vụ đã tồn tại hoặc có lỗi xảy ra");
                    }
                } else {
                    DichVu newDv = new DichVu(managerId, ten, donGia, donVi, laDongHo);
                    long result = dichVuDataSource.them(newDv);
                    if (result > 0) {
                        Toast.makeText(this, "Thêm dịch vụ thành công!", Toast.LENGTH_SHORT).show();
                        loadServices();
                        dialog.dismiss();
                    } else {
                        tilTen.setError("Tên dịch vụ đã tồn tại");
                    }
                }
            });
        });

        dialog.show();
    }

    private void confirmDelete(DichVu dv) {
        if (isFinishing() || isDestroyed() || dv == null) return;
        new AlertDialog.Builder(this)
                .setTitle("Xóa dịch vụ")
                .setMessage("Bạn có chắc muốn xóa dịch vụ \"" + dv.getTenDichVu() + "\"?\nLưu ý: không thể xóa nếu dịch vụ đã được dùng trong hóa đơn.")
                .setPositiveButton("Xóa", (d, w) -> {
                    boolean ok = dichVuDataSource.xoa(dv.getId(), managerId);
                    if (ok) {
                        phongTroDichVuDataSource.xoaTheoDichVu(dv.getId());
                        Toast.makeText(this, "Đã xóa dịch vụ!", Toast.LENGTH_SHORT).show();
                        loadServices();
                    } else {
                        Toast.makeText(this, "Không thể xóa! Dịch vụ đang được sử dụng trong hóa đơn.", Toast.LENGTH_LONG).show();
                    }
                })
                .setNegativeButton("Hủy", null)
                .show();
    }

    private static class RoomSelectionAdapter extends RecyclerView.Adapter<RoomSelectionAdapter.RoomViewHolder> {
        private final List<PhongTro> roomList;
        private final Set<Integer> selectedIds;
        private final Runnable onSelectionChanged;

        RoomSelectionAdapter(List<PhongTro> roomList, Set<Integer> selectedIds, Runnable onSelectionChanged) {
            this.roomList = roomList;
            this.selectedIds = selectedIds;
            this.onSelectionChanged = onSelectionChanged;
        }

        @NonNull
        @Override
        public RoomViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
            View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_phong_checkbox, parent, false);
            return new RoomViewHolder(view);
        }

        @Override
        public void onBindViewHolder(@NonNull RoomViewHolder holder, int position) {
            PhongTro pt = roomList.get(position);
            holder.tvRoomName.setText("Phòng " + pt.getSoPhong());

            String info = AppFormatUtils.formatCurrency(pt.getGiaThueGoc()) + "/tháng";
            if (pt.getDienTich() > 0) {
                info += " • " + pt.getDienTich() + " m²";
            }
            holder.tvRoomInfo.setText(info);

            String status = pt.getTrangThai();
            if ("DANG_THUE".equals(status)) {
                holder.tvRoomBadge.setText("Đang thuê");
                holder.tvRoomBadge.setTextColor(ContextCompat.getColor(holder.itemView.getContext(), R.color.primary));
                holder.tvRoomBadge.setBackgroundResource(R.drawable.bg_status_blue);
            } else if ("TRONG".equals(status)) {
                holder.tvRoomBadge.setText("Trống");
                holder.tvRoomBadge.setTextColor(ContextCompat.getColor(holder.itemView.getContext(), R.color.status_green_text));
                holder.tvRoomBadge.setBackgroundResource(R.drawable.bg_status_green);
            } else {
                holder.tvRoomBadge.setText("Sửa chữa");
                holder.tvRoomBadge.setTextColor(ContextCompat.getColor(holder.itemView.getContext(), R.color.status_orange_text));
                holder.tvRoomBadge.setBackgroundResource(R.drawable.bg_status_orange);
            }

            holder.cbSelect.setOnCheckedChangeListener(null);
            holder.cbSelect.setChecked(selectedIds.contains(pt.getId()));

            View.OnClickListener toggleListener = v -> {
                if (selectedIds.contains(pt.getId())) {
                    selectedIds.remove(pt.getId());
                    holder.cbSelect.setChecked(false);
                } else {
                    selectedIds.add(pt.getId());
                    holder.cbSelect.setChecked(true);
                }
                if (onSelectionChanged != null) onSelectionChanged.run();
            };

            holder.itemView.setOnClickListener(toggleListener);
            holder.cbSelect.setOnClickListener(v -> {
                if (holder.cbSelect.isChecked()) {
                    selectedIds.add(pt.getId());
                } else {
                    selectedIds.remove(pt.getId());
                }
                if (onSelectionChanged != null) onSelectionChanged.run();
            });
        }

        @Override
        public int getItemCount() {
            return roomList == null ? 0 : roomList.size();
        }

        static class RoomViewHolder extends RecyclerView.ViewHolder {
            CheckBox cbSelect;
            TextView tvRoomName, tvRoomInfo, tvRoomBadge;

            RoomViewHolder(View v) {
                super(v);
                cbSelect = v.findViewById(R.id.cbSelect);
                tvRoomName = v.findViewById(R.id.tvRoomName);
                tvRoomInfo = v.findViewById(R.id.tvRoomInfo);
                tvRoomBadge = v.findViewById(R.id.tvRoomBadge);
            }
        }
    }
}
