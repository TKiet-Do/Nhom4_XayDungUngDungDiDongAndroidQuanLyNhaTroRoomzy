package com.rbys.roomzy.adapter;

import com.rbys.roomzy.R;
import com.rbys.roomzy.model.*;
import com.rbys.roomzy.util.AppFormatUtils;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class PhanHoiAdapter extends RecyclerView.Adapter<PhanHoiAdapter.ViewHolder> {

    public interface OnItemClickListener {
        void onItemClick(PhanHoi ph);
    }

    private List<PhanHoi> list;
    private final OnItemClickListener listener;

    public PhanHoiAdapter(List<PhanHoi> list, OnItemClickListener listener) {
        this.list = list;
        this.listener = listener;
    }

    public void updateData(List<PhanHoi> newList) {
        this.list = newList;
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_phan_hoi, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        PhanHoi ph = list.get(position);
        holder.tvFeedbackTitle.setText(ph.getTieuDe());
        String room = ph.getTenPhong() != null ? "Phòng " + ph.getTenPhong() + " • " : "";
        holder.tvFeedbackRoomTenant.setText(room + AppFormatUtils.formatDateTime(ph.getNgayGui()));
        holder.tvFeedbackContent.setText(ph.getNoiDung());

        String status = ph.getTrangThaiXuLy();
        if ("CHO_XU_LY".equals(status)) {
            holder.tvFeedbackStatus.setText("CHỜ XỬ LÝ");
            holder.tvFeedbackStatus.setTextColor(ContextCompat.getColor(holder.itemView.getContext(), R.color.status_red_text));
            holder.tvFeedbackStatus.setBackgroundResource(R.drawable.bg_status_red);
        } else if ("DANG_SUA".equals(status)) {
            holder.tvFeedbackStatus.setText("ĐANG SỬA");
            holder.tvFeedbackStatus.setTextColor(ContextCompat.getColor(holder.itemView.getContext(), R.color.status_orange_text));
            holder.tvFeedbackStatus.setBackgroundResource(R.drawable.bg_status_orange);
        } else {
            holder.tvFeedbackStatus.setText("HOÀN TẤT");
            holder.tvFeedbackStatus.setTextColor(ContextCompat.getColor(holder.itemView.getContext(), R.color.status_green_text));
            holder.tvFeedbackStatus.setBackgroundResource(R.drawable.bg_status_green);
        }

        holder.itemView.setOnClickListener(v -> {
            if (listener != null) listener.onItemClick(ph);
        });
    }

    @Override
    public int getItemCount() {
        return list != null ? list.size() : 0;
    }

    static class ViewHolder extends RecyclerView.ViewHolder {
        TextView tvFeedbackTitle, tvFeedbackStatus, tvFeedbackRoomTenant, tvFeedbackContent;

        ViewHolder(@NonNull View itemView) {
            super(itemView);
            tvFeedbackTitle = itemView.findViewById(R.id.tvFeedbackTitle);
            tvFeedbackStatus = itemView.findViewById(R.id.tvFeedbackStatus);
            tvFeedbackRoomTenant = itemView.findViewById(R.id.tvFeedbackRoomTenant);
            tvFeedbackContent = itemView.findViewById(R.id.tvFeedbackContent);
        }
    }
}
