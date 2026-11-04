package com.rbys.roomzy.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.rbys.roomzy.R;
import com.rbys.roomzy.model.DichVu;

import java.text.DecimalFormat;
import java.util.List;

public class DichVuAdapter extends RecyclerView.Adapter<DichVuAdapter.ViewHolder> {

    public interface OnActionListener {
        void onEdit(DichVu dv);
        void onDelete(DichVu dv);
    }

    private List<DichVu> data;
    private final OnActionListener listener;
    private final DecimalFormat fmt = new DecimalFormat("#,###");

    public DichVuAdapter(List<DichVu> data, OnActionListener listener) {
        this.data = data;
        this.listener = listener;
    }

    public void updateData(List<DichVu> newData) {
        this.data = newData;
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
        h.tvDonGia.setText(fmt.format(dv.getDonGia()) + " đ / " + dv.getDonViTinh());
        h.tvLoai.setText(dv.getLaDichVuDongHo() == 1 ? "Theo đồng hồ" : "Cố định / tháng");
        h.btnEdit.setOnClickListener(v -> listener.onEdit(dv));
        h.btnDelete.setOnClickListener(v -> listener.onDelete(dv));
    }

    @Override
    public int getItemCount() {
        return data == null ? 0 : data.size();
    }

    static class ViewHolder extends RecyclerView.ViewHolder {
        TextView tvTenDichVu, tvDonGia, tvLoai;
        ImageButton btnEdit, btnDelete;

        ViewHolder(View v) {
            super(v);
            tvTenDichVu = v.findViewById(R.id.tvTenDichVu);
            tvDonGia = v.findViewById(R.id.tvDonGia);
            tvLoai = v.findViewById(R.id.tvLoai);
            btnEdit = v.findViewById(R.id.btnEdit);
            btnDelete = v.findViewById(R.id.btnDelete);
        }
    }
}

