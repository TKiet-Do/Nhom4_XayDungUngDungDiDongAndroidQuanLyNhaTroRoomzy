package com.rbys.roomzy.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.RecyclerView;

import com.rbys.roomzy.R;
import com.rbys.roomzy.model.DichVu;
import com.rbys.roomzy.util.AppFormatUtils;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class DichVuAdapter extends RecyclerView.Adapter<DichVuAdapter.ViewHolder> {

    public interface OnActionListener {
        void onEdit(DichVu dv);
        void onDelete(DichVu dv);
        void onApply(DichVu dv);
    }

    private List<DichVu> data;
    private Map<Integer, Integer> roomCountMap = new HashMap<>();
    private final OnActionListener listener;

    public DichVuAdapter(List<DichVu> data, OnActionListener listener) {
        this.data = data;
        this.listener = listener;
    }

    public void updateData(List<DichVu> newData) {
        this.data = newData;
        notifyDataSetChanged();
    }

    public void updateData(List<DichVu> newData, Map<Integer, Integer> roomCountMap) {
        this.data = newData;
        this.roomCountMap = roomCountMap != null ? roomCountMap : new HashMap<>();
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_dich_vu, parent, false);
        return new ViewHolder(v);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder h, int position) {
        DichVu dv = data.get(position);
        h.tvTenDichVu.setText(dv.getTenDichVu());
        h.tvDonGia.setText(AppFormatUtils.formatCurrency(dv.getDonGia()) + " / " + dv.getDonViTinh());
        h.tvLoai.setText(dv.getLaDichVuDongHo() == 1 ? "Theo đồng hồ" : "Cố định / tháng");

        int count = roomCountMap.containsKey(dv.getId()) ? roomCountMap.get(dv.getId()) : 0;
        if (h.tvApDung != null) {
            if (count > 0) {
                h.tvApDung.setText("Áp dụng: " + count + " phòng");
                h.tvApDung.setTextColor(ContextCompat.getColor(h.itemView.getContext(), R.color.primary));
            } else {
                h.tvApDung.setText("Chưa áp dụng cho phòng nào");
                h.tvApDung.setTextColor(ContextCompat.getColor(h.itemView.getContext(), R.color.text_secondary));
            }
        }

        if (h.btnApply != null) {
            h.btnApply.setOnClickListener(v -> {
                if (listener != null) listener.onApply(dv);
            });
        }
        h.itemView.setOnClickListener(v -> {
            if (listener != null) listener.onApply(dv);
        });
        h.btnEdit.setOnClickListener(v -> {
            if (listener != null) listener.onEdit(dv);
        });
        h.btnDelete.setOnClickListener(v -> {
            if (listener != null) listener.onDelete(dv);
        });
    }

    @Override
    public int getItemCount() {
        return data == null ? 0 : data.size();
    }

    static class ViewHolder extends RecyclerView.ViewHolder {
        TextView tvTenDichVu, tvDonGia, tvLoai, tvApDung;
        ImageButton btnApply, btnEdit, btnDelete;

        ViewHolder(View v) {
            super(v);
            tvTenDichVu = v.findViewById(R.id.tvTenDichVu);
            tvDonGia = v.findViewById(R.id.tvDonGia);
            tvLoai = v.findViewById(R.id.tvLoai);
            tvApDung = v.findViewById(R.id.tvApDung);
            btnApply = v.findViewById(R.id.btnApply);
            btnEdit = v.findViewById(R.id.btnEdit);
            btnDelete = v.findViewById(R.id.btnDelete);
        }
    }
}
