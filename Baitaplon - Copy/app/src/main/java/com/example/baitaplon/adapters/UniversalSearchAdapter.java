package com.example.baitaplon.adapters;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.example.baitaplon.R;
import com.example.baitaplon.utils.TravelFormatUtils;
import java.util.ArrayList;
import java.util.List;

public class UniversalSearchAdapter extends RecyclerView.Adapter<UniversalSearchAdapter.ViewHolder> {

    public interface OnItemClickListener {
        void onItemClick(SearchItem item);
    }

    public static class SearchItem {
        public String id;
        public String name;
        public String description;
        public double price;
        public String type; // "Hotel", "Flight", "Train", "Activity"
        public Object originalObject;

        public SearchItem(String id, String name, String description, double price, String type, Object originalObject) {
            this.id = id;
            this.name = name;
            this.description = description;
            this.price = price;
            this.type = type;
            this.originalObject = originalObject;
        }
    }

    private final List<SearchItem> items = new ArrayList<>();
    private OnItemClickListener listener;

    public void setOnItemClickListener(OnItemClickListener listener) {
        this.listener = listener;
    }

    public void setItems(List<SearchItem> newItems) {
        items.clear();
        items.addAll(newItems);
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        // Reuse item_tour_list or create a generic one. item_tour_list is good enough.
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_tour_list, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        SearchItem item = items.get(position);
        holder.name.setText(item.name);
        
        String typeLabel = "";
        switch (item.type) {
            case "Hotel": typeLabel = "[Khách sạn] "; break;
            case "Flight": typeLabel = "[Chuyến bay] "; break;
            case "Train": typeLabel = "[Tàu hỏa] "; break;
            case "Activity": typeLabel = "[Hoạt động] "; break;
        }
        
        holder.location.setText(typeLabel + item.description);
        holder.price.setText(TravelFormatUtils.formatCurrency(item.price));
        holder.rating.setText(item.type); // Show type in rating area for now

        holder.itemView.setOnClickListener(v -> {
            if (listener != null) listener.onItemClick(item);
        });
    }

    @Override
    public int getItemCount() {
        return items.size();
    }

    static class ViewHolder extends RecyclerView.ViewHolder {
        TextView name, location, price, rating;

        ViewHolder(View itemView) {
            super(itemView);
            name = itemView.findViewById(R.id.tvTourName);
            location = itemView.findViewById(R.id.tvReviewCount); // Reusing as description
            price = itemView.findViewById(R.id.tvPrice);
            rating = itemView.findViewById(R.id.tvRating);
        }
    }
}
