package com.rbys.roomzy.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.RecyclerView;

import com.rbys.roomzy.R;
import com.rbys.roomzy.model.HoaDon;

import java.text.DecimalFormat;
import java.util.List;

public class HoaDonAdapter extends RecyclerView.Adapter<HoaDonAdapter.ViewHolder> {

    public interface OnItemClickListener {
        void onItemClick(HoaDon hd);
    }

    private List<HoaDon> list;
    private final OnItemClickListener listener;
    private final DecimalFormat formatter = new DecimalFormat("#,###");

    public HoaDonAdapter(List<HoaDon> list, OnItemClickListener listener) {
        this.list = list;
        this.listener = listener;
    }

    public void updateData(List<HoaDon> newList) {
        this.list = newList;
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_hoa_don, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        HoaDon hd = list.get(position);
        holder.tvInvoiceRoomMonth.setText("Phòng " + hd.getTenPhong() + " • Tháng " + hd.getThangNam());
        holder.tvTenantName.setText("Khách thuê: " + (hd.getTenKhachThue() != null ? hd.getTenKhachThue() : "--"));
        holder.tvInvoiceTotal.setText(formatter.format(hd.getTongTien()) + " đ");

        String status = hd.getTrangThaiThanhToan();
        if ("DA_THU".equals(status)) {
            holder.tvInvoiceStatus.setText("ĐÃ THU");
            holder.tvInvoiceStatus.setTextColor(ContextCompat.getColor(holder.itemView.getContext(), R.color.status_green));
            holder.tvInvoiceStatus.setBackgroundResource(R.drawable.bg_status_green);
        } else {
            holder.tvInvoiceStatus.setText("CHƯA THU");
            holder.tvInvoiceStatus.setTextColor(ContextCompat.getColor(holder.itemView.getContext(), R.color.status_orange));
            holder.tvInvoiceStatus.setBackgroundResource(R.drawable.bg_status_orange);
        }

        holder.itemView.setOnClickListener(v -> {
            if (listener != null) listener.onItemClick(hd);
        });
    }

    @Override
    public int getItemCount() {
        return list != null ? list.size() : 0;
    }

    static class ViewHolder extends RecyclerView.ViewHolder {
        TextView tvInvoiceRoomMonth, tvInvoiceStatus, tvTenantName, tvInvoiceTotal;

        ViewHolder(@NonNull View itemView) {
            super(itemView);
            tvInvoiceRoomMonth = itemView.findViewById(R.id.tvInvoiceRoomMonth);
            tvInvoiceStatus = itemView.findViewById(R.id.tvInvoiceStatus);
            tvTenantName = itemView.findViewById(R.id.tvTenantName);
            tvInvoiceTotal = itemView.findViewById(R.id.tvInvoiceTotal);
        }
    }
}
