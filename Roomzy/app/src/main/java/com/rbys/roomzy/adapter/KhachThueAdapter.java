package com.rbys.roomzy.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.rbys.roomzy.R;
import com.rbys.roomzy.model.KhachThue;

import java.util.List;

public class KhachThueAdapter extends RecyclerView.Adapter<KhachThueAdapter.ViewHolder> {

    public interface OnItemClickListener {
        void onItemClick(KhachThue kt);
    }

    private List<KhachThue> list;
    private final OnItemClickListener listener;

    public KhachThueAdapter(List<KhachThue> list, OnItemClickListener listener) {
        this.list = list;
        this.listener = listener;
    }

    public void updateData(List<KhachThue> newList) {
        this.list = newList;
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_khach_thue, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        KhachThue kt = list.get(position);
        holder.tvTenantName.setText(kt.getHoVaTen());
        holder.tvTenantPhone.setText("SĐT: " + kt.getSoDienThoai());
        holder.tvTenantCccd.setText("CCCD: " + kt.getSoCccd());

        if (kt.getHoVaTen() != null && !kt.getHoVaTen().isEmpty()) {
            holder.tvAvatarInitial.setText(String.valueOf(kt.getHoVaTen().charAt(0)).toUpperCase());
        } else {
            holder.tvAvatarInitial.setText("K");
        }

        if (kt.getTenPhong() != null && !kt.getTenPhong().isEmpty()) {
            holder.tvRoomName.setVisibility(View.VISIBLE);
            holder.tvRoomName.setText(kt.getTenPhong());
        } else {
            holder.tvRoomName.setVisibility(View.GONE);
        }

        holder.itemView.setOnClickListener(v -> {
            if (listener != null) listener.onItemClick(kt);
        });
    }

    @Override
    public int getItemCount() {
        return list != null ? list.size() : 0;
    }

    static class ViewHolder extends RecyclerView.ViewHolder {
        TextView tvAvatarInitial, tvTenantName, tvTenantPhone, tvTenantCccd, tvRoomName;

        ViewHolder(@NonNull View itemView) {
            super(itemView);
            tvAvatarInitial = itemView.findViewById(R.id.tvAvatarInitial);
            tvTenantName = itemView.findViewById(R.id.tvTenantName);
            tvTenantPhone = itemView.findViewById(R.id.tvTenantPhone);
            tvTenantCccd = itemView.findViewById(R.id.tvTenantCccd);
            tvRoomName = itemView.findViewById(R.id.tvRoomName);
        }
    }
}
