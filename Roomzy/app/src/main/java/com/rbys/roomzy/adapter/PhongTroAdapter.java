package com.rbys.roomzy.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.RecyclerView;

import com.rbys.roomzy.R;
import com.rbys.roomzy.model.PhongTro;

import java.text.DecimalFormat;
import java.util.List;

public class PhongTroAdapter extends RecyclerView.Adapter<PhongTroAdapter.ViewHolder> {

    public interface OnItemClickListener {
        void onItemClick(PhongTro pt);
    }

    private List<PhongTro> list;
    private final OnItemClickListener listener;
    private final DecimalFormat formatter = new DecimalFormat("#,###");

    public PhongTroAdapter(List<PhongTro> list, OnItemClickListener listener) {
        this.list = list;
        this.listener = listener;
    }

    public void updateData(List<PhongTro> newList) {
        this.list = newList;
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_phong_tro, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        PhongTro pt = list.get(position);
        holder.tvRoomNumber.setText(pt.getSoPhong());
        holder.tvRoomPrice.setText(formatter.format(pt.getGiaThueGoc()) + " đ/tháng");

        String area = pt.getDienTich() > 0 ? pt.getDienTich() + " m²" : "";
        String cap = "Tối đa " + pt.getSucChuaToiDa() + " người";
        holder.tvRoomAreaCapacity.setText(area.isEmpty() ? cap : area + " • " + cap);

        if (pt.getGhiChu() != null && !pt.getGhiChu().trim().isEmpty()) {
            holder.tvRoomNote.setVisibility(View.VISIBLE);
            holder.tvRoomNote.setText(pt.getGhiChu());
        } else {
            holder.tvRoomNote.setVisibility(View.GONE);
        }

        String status = pt.getTrangThai();
        if ("TRONG".equals(status)) {
            holder.tvRoomStatus.setText("TRỐNG");
            holder.tvRoomStatus.setTextColor(ContextCompat.getColor(holder.itemView.getContext(), R.color.status_green));
            holder.tvRoomStatus.setBackgroundResource(R.drawable.bg_status_green);
        } else if ("DANG_THUE".equals(status)) {
            holder.tvRoomStatus.setText("ĐANG THUÊ");
            holder.tvRoomStatus.setTextColor(ContextCompat.getColor(holder.itemView.getContext(), R.color.status_blue));
            holder.tvRoomStatus.setBackgroundResource(R.drawable.bg_status_blue);
        } else {
            holder.tvRoomStatus.setText("SỬA CHỮA");
            holder.tvRoomStatus.setTextColor(ContextCompat.getColor(holder.itemView.getContext(), R.color.status_orange));
            holder.tvRoomStatus.setBackgroundResource(R.drawable.bg_status_orange);
        }

        holder.itemView.setOnClickListener(v -> {
            if (listener != null) listener.onItemClick(pt);
        });
    }

    @Override
    public int getItemCount() {
        return list != null ? list.size() : 0;
    }

    static class ViewHolder extends RecyclerView.ViewHolder {
        TextView tvRoomNumber, tvRoomStatus, tvRoomPrice, tvRoomAreaCapacity, tvRoomNote;

        ViewHolder(@NonNull View itemView) {
            super(itemView);
            tvRoomNumber = itemView.findViewById(R.id.tvRoomNumber);
            tvRoomStatus = itemView.findViewById(R.id.tvRoomStatus);
            tvRoomPrice = itemView.findViewById(R.id.tvRoomPrice);
            tvRoomAreaCapacity = itemView.findViewById(R.id.tvRoomAreaCapacity);
            tvRoomNote = itemView.findViewById(R.id.tvRoomNote);
        }
    }
}
