package com.example.baitaplon.adapters;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.example.baitaplon.R;
import com.example.baitaplon.models.AdminService;
import com.google.android.material.switchmaterial.SwitchMaterial;
import java.text.NumberFormat;
import java.util.List;
import java.util.Locale;

public class AdminServiceAdapter extends RecyclerView.Adapter<AdminServiceAdapter.ServiceViewHolder> {

    private List<AdminService> serviceList;
    private OnServiceActionListener listener;

    public interface OnServiceActionListener {
        void onEdit(AdminService service);
        void onDelete(AdminService service);
        void onStatusChanged(AdminService service, boolean isActive);
    }

    public AdminServiceAdapter(List<AdminService> serviceList, OnServiceActionListener listener) {
        this.serviceList = serviceList;
        this.listener = listener;
    }

    @NonNull
    @Override
    public ServiceViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_admin_service_card, parent, false);
        return new ServiceViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ServiceViewHolder holder, int position) {
        AdminService service = serviceList.get(position);
        holder.tvName.setText(service.getName());
        holder.tvSupplier.setText("NCC: " + service.getSupplier());
        
        NumberFormat formatter = NumberFormat.getCurrencyInstance(new Locale("vi", "VN"));
        holder.tvPrice.setText(formatter.format(service.getPrice()));
        
        holder.tvSlots.setText("Số chỗ: " + service.getCurrentSlots() + "/" + service.getMaxSlots());
        
        holder.switchActive.setOnCheckedChangeListener(null);
        holder.switchActive.setChecked(service.isActive());
        updateSwitchStyle(holder.switchActive, service.isActive());

        holder.switchActive.setOnCheckedChangeListener((buttonView, isChecked) -> {
            service.setActive(isChecked);
            updateSwitchStyle(holder.switchActive, isChecked);
            if (listener != null) listener.onStatusChanged(service, isChecked);
        });

        holder.btnEdit.setOnClickListener(v -> {
            if (listener != null) listener.onEdit(service);
        });

        holder.btnDelete.setOnClickListener(v -> {
            if (listener != null) listener.onDelete(service);
        });
    }

    private void updateSwitchStyle(SwitchMaterial sw, boolean isActive) {
        if (isActive) {
            sw.setText("Đang hoạt động");
            sw.setTextColor(sw.getContext().getResources().getColor(R.color.traveloka_green));
            sw.setThumbTintList(android.content.res.ColorStateList.valueOf(sw.getContext().getResources().getColor(R.color.traveloka_green)));
            sw.setTrackTintList(android.content.res.ColorStateList.valueOf(sw.getContext().getResources().getColor(R.color.traveloka_green)));
        } else {
            sw.setText("Ngừng hoạt động");
            // Màu chữ nhạt pha xanh đen (Slate Gray)
            sw.setTextColor(0xFF546E7A); 
            // Màu nút xám
            sw.setThumbTintList(android.content.res.ColorStateList.valueOf(0xFF9E9E9E)); 
            sw.setTrackTintList(android.content.res.ColorStateList.valueOf(0xFFBDBDBD));
        }
    }

    @Override
    public int getItemCount() {
        return serviceList.size();
    }

    public void updateData(List<AdminService> newList) {
        this.serviceList = newList;
        notifyDataSetChanged();
    }

    static class ServiceViewHolder extends RecyclerView.ViewHolder {
        TextView tvName, tvSupplier, tvPrice, tvSlots;
        ImageView imgService;
        SwitchMaterial switchActive;
        ImageButton btnEdit, btnDelete;

        public ServiceViewHolder(@NonNull View itemView) {
            super(itemView);
            tvName = itemView.findViewById(R.id.tvServiceName);
            tvSupplier = itemView.findViewById(R.id.tvSupplierName);
            tvPrice = itemView.findViewById(R.id.tvServicePrice);
            tvSlots = itemView.findViewById(R.id.tvServiceSlots);
            imgService = itemView.findViewById(R.id.imgService);
            switchActive = itemView.findViewById(R.id.switchActive);
            btnEdit = itemView.findViewById(R.id.btnEditService);
            btnDelete = itemView.findViewById(R.id.btnDeleteService);
        }
    }
}
