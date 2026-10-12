package com.rbys.roomzy.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.button.MaterialButton;
import com.rbys.roomzy.R;
import com.rbys.roomzy.model.HopDong;

import java.text.DecimalFormat;
import java.util.List;

public class HopDongAdapter extends RecyclerView.Adapter<HopDongAdapter.ViewHolder> {

    public interface OnHopDongListener {
        void onItemClick(HopDong hd);
        void onLiquidateClick(HopDong hd);
    }

    private List<HopDong> list;
    private final OnHopDongListener listener;
    private final DecimalFormat formatter = new DecimalFormat("#,###");

    public HopDongAdapter(List<HopDong> list, OnHopDongListener listener) {
        this.list = list;
        this.listener = listener;
    }

    public void updateData(List<HopDong> newList) {
        this.list = newList;
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_hop_dong, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        HopDong hd = list.get(position);
        holder.tvContractRoom.setText("Phòng " + hd.getTenPhong());
        holder.tvTenantName.setText("Khách thuê: " + hd.getTenKhachThue());
        holder.tvContractPeriod.setText("Thời hạn: " + hd.getNgayBatDau() + " ~ " + hd.getNgayKetThuc());
        holder.tvDeposit.setText("Cọc: " + formatter.format(hd.getTienDatCoc()) + " đ");

        String status = hd.getTrangThai();
        if ("HIEU_LUC".equals(status)) {
            holder.tvContractStatus.setText("HIỆU LỰC");
            holder.tvContractStatus.setTextColor(ContextCompat.getColor(holder.itemView.getContext(), R.color.status_green));
            holder.tvContractStatus.setBackgroundResource(R.drawable.bg_status_green);
            holder.btnLiquidate.setVisibility(View.VISIBLE);
        } else {
            holder.tvContractStatus.setText("THANH LÝ");
            holder.tvContractStatus.setTextColor(ContextCompat.getColor(holder.itemView.getContext(), R.color.text_secondary));
            holder.tvContractStatus.setBackgroundResource(R.drawable.bg_status_blue);
            holder.btnLiquidate.setVisibility(View.GONE);
        }

        holder.btnLiquidate.setOnClickListener(v -> {
            if (listener != null) listener.onLiquidateClick(hd);
        });

        holder.itemView.setOnClickListener(v -> {
            if (listener != null) listener.onItemClick(hd);
        });
    }

    @Override
    public int getItemCount() {
        return list != null ? list.size() : 0;
    }

    static class ViewHolder extends RecyclerView.ViewHolder {
        TextView tvContractRoom, tvContractStatus, tvTenantName, tvContractPeriod, tvDeposit;
        MaterialButton btnLiquidate;

        ViewHolder(@NonNull View itemView) {
            super(itemView);
            tvContractRoom = itemView.findViewById(R.id.tvContractRoom);
            tvContractStatus = itemView.findViewById(R.id.tvContractStatus);
            tvTenantName = itemView.findViewById(R.id.tvTenantName);
            tvContractPeriod = itemView.findViewById(R.id.tvContractPeriod);
            tvDeposit = itemView.findViewById(R.id.tvDeposit);
            btnLiquidate = itemView.findViewById(R.id.btnLiquidate);
        }
    }
}
