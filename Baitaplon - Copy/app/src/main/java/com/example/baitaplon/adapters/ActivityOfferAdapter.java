package com.example.baitaplon.adapters;


import android.graphics.Paint;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.TextView;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.example.baitaplon.R;
import com.example.baitaplon.models.Activity;
import com.example.baitaplon.utils.TravelFormatUtils;
import java.util.ArrayList;
import java.util.List;

public class ActivityOfferAdapter extends RecyclerView.Adapter<ActivityOfferAdapter.ActivityOfferViewHolder> {

    public interface OnActivityClickListener {
        void onActivityClick(Activity activity);
    }

    private final List<Activity> activities = new ArrayList<>();
    private final int[] coverBackgrounds = {
            R.drawable.bg_placeholder_blue,
            R.drawable.bg_placeholder_green,
            R.drawable.bg_placeholder_gold,
            R.drawable.bg_placeholder_pink
    };
    private OnActivityClickListener onActivityClickListener;

    @NonNull
    @Override
    public ActivityOfferViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_tour_list, parent, false);
        return new ActivityOfferViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ActivityOfferViewHolder holder, int position) {
        holder.bind(
                activities.get(position),
                onActivityClickListener
        );
    }

    @Override
    public int getItemCount() {
        return activities.size();
    }

    public void setActivities(List<Activity> newActivities) {
        activities.clear();
        activities.addAll(newActivities);
        notifyDataSetChanged();
    }

    public void setOnActivityClickListener(OnActivityClickListener onActivityClickListener) {
        this.onActivityClickListener = onActivityClickListener;
    }

    static class ActivityOfferViewHolder extends RecyclerView.ViewHolder {
        private final TextView nameTextView;
        private final TextView ratingTextView;
        private final TextView reviewsTextView;
        private final TextView priceTextView;

        ActivityOfferViewHolder(@NonNull View itemView) {
            super(itemView);
            nameTextView = itemView.findViewById(R.id.tvTourName);
            ratingTextView = itemView.findViewById(R.id.tvRating);
            reviewsTextView = itemView.findViewById(R.id.tvReviewCount);
            priceTextView = itemView.findViewById(R.id.tvPrice);
        }

        void bind(Activity activity, OnActivityClickListener onActivityClickListener) {
            nameTextView.setText(activity.getName());
            ratingTextView.setText(TravelFormatUtils.formatRating(activity.getRating()) + "/10");
            reviewsTextView.setText("(" + activity.getReviewCount() + " đánh giá)");
            priceTextView.setText(TravelFormatUtils.formatCurrency(activity.getPrice()));

            itemView.setOnClickListener(v -> {
                if (onActivityClickListener != null) {
                    onActivityClickListener.onActivityClick(activity);
                }
            });
        }
    }
}
