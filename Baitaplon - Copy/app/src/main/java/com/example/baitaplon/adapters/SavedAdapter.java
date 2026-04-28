package com.example.baitaplon.adapters;

import android.app.AlertDialog;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.ItemTouchHelper;
import androidx.recyclerview.widget.RecyclerView;
import com.example.baitaplon.ActivityDetailActivity;
import com.example.baitaplon.HotelDetailActivity;
import com.example.baitaplon.R;
import com.example.baitaplon.utils.SavedManager;
import com.example.baitaplon.utils.TravelFormatUtils;
import java.util.ArrayList;
import java.util.List;

public class SavedAdapter extends RecyclerView.Adapter<SavedAdapter.ViewHolder> {

    private List<SavedManager.SavedItem> items = new ArrayList<>();
    private SavedManager savedManager;

    public void setSavedManager(SavedManager manager) {
        this.savedManager = manager;
    }

    public void setItems(List<SavedManager.SavedItem> items) {
        this.items = items;
        notifyDataSetChanged();
    }

    public void deleteItem(int position, RecyclerView recyclerView) {
        SavedManager.SavedItem item = items.get(position);
        
        // Custom Dialog following the image
        View dialogView = LayoutInflater.from(recyclerView.getContext()).inflate(R.layout.dialog_confirm_delete, null);
        AlertDialog dialog = new AlertDialog.Builder(recyclerView.getContext())
                .setView(dialogView)
                .setCancelable(false)
                .create();

        if (dialog.getWindow() != null) {
            dialog.getWindow().setBackgroundDrawable(new ColorDrawable(Color.TRANSPARENT));
        }

        dialogView.findViewById(R.id.btnCancelDelete).setOnClickListener(v -> {
            dialog.dismiss();
            notifyItemChanged(position); // Slide back
        });

        dialogView.findViewById(R.id.btnConfirmDelete).setOnClickListener(v -> {
            savedManager.removeSavedItem(item.id);
            items.remove(position);
            notifyItemRemoved(position);
            dialog.dismiss();
        });

        dialogView.findViewById(R.id.btnCloseDialog).setOnClickListener(v -> {
            dialog.dismiss();
            notifyItemChanged(position);
        });

        dialog.show();
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_saved_item, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        SavedManager.SavedItem item = items.get(position);
        holder.nameText.setText(item.name);
        holder.typeText.setText(item.type.equals("Hotel") ? "Khách sạn" : "Hoạt động & Vui chơi");
        holder.ratingText.setText(TravelFormatUtils.formatRating(item.rating) + "/10");
        holder.priceText.setText(TravelFormatUtils.formatCurrency(item.price));
        
        if (item.type.equals("Hotel")) {
            holder.iconImage.setImageResource(R.drawable.ic_home);
        } else {
            holder.iconImage.setImageResource(R.drawable.ic_explore);
        }

        holder.itemView.setOnClickListener(v -> {
            Intent intent;
            if ("Hotel".equalsIgnoreCase(item.type)) {
                intent = new Intent(v.getContext(), HotelDetailActivity.class);
            } else {
                intent = new Intent(v.getContext(), ActivityDetailActivity.class);
            }

            intent.putExtra("extra_id", item.id);
            intent.putExtra("extra_name", item.name);
            intent.putExtra("extra_location", item.location);
            intent.putExtra("extra_rating", item.rating);
            intent.putExtra("extra_price", item.price);
            
            v.getContext().startActivity(intent);
        });
    }

    @Override
    public int getItemCount() {
        return items.size();
    }

    static class ViewHolder extends RecyclerView.ViewHolder {
        TextView nameText, typeText, ratingText, priceText;
        ImageView iconImage;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            nameText = itemView.findViewById(R.id.itemSavedName);
            typeText = itemView.findViewById(R.id.itemSavedType);
            ratingText = itemView.findViewById(R.id.itemSavedRatingText);
            priceText = itemView.findViewById(R.id.itemSavedPrice);
            iconImage = itemView.findViewById(R.id.itemSavedIcon);
        }
    }
}
