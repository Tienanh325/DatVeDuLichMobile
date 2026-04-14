package com.example.btldulichmobile.adapters;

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
import com.example.btldulichmobile.R;
import com.example.btldulichmobile.models.Activity;
import com.example.btldulichmobile.utils.TravelFormatUtils;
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
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_activity_offer, parent, false);
        return new ActivityOfferViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ActivityOfferViewHolder holder, int position) {
        holder.bind(
                activities.get(position),
                coverBackgrounds[position % coverBackgrounds.length],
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
        private final View coverView;
        private final TextView locationTextView;
        private final TextView discountBadgeTextView;
        private final TextView nameTextView;
        private final TextView ratingTextView;
        private final TextView reviewsTextView;
        private final TextView originalPriceTextView;
        private final TextView priceTextView;
        private final ImageButton bookmarkButton;

        ActivityOfferViewHolder(@NonNull View itemView) {
            super(itemView);
            coverView = itemView.findViewById(R.id.activityOfferCover);
            locationTextView = itemView.findViewById(R.id.activityOfferLocation);
            discountBadgeTextView = itemView.findViewById(R.id.activityOfferDiscountBadge);
            nameTextView = itemView.findViewById(R.id.activityOfferName);
            ratingTextView = itemView.findViewById(R.id.activityOfferRating);
            reviewsTextView = itemView.findViewById(R.id.activityOfferReviews);
            originalPriceTextView = itemView.findViewById(R.id.activityOfferOriginalPrice);
            priceTextView = itemView.findViewById(R.id.activityOfferPrice);
            bookmarkButton = itemView.findViewById(R.id.activityOfferBookmark);
            originalPriceTextView.setPaintFlags(originalPriceTextView.getPaintFlags() | Paint.STRIKE_THRU_TEXT_FLAG);
        }

        void bind(Activity activity, int backgroundRes, OnActivityClickListener onActivityClickListener) {
            coverView.setBackgroundResource(backgroundRes);
            locationTextView.setText(activity.getLocation());
            discountBadgeTextView.setText("Tiết kiệm " + activity.getDiscount() + "%");
            nameTextView.setText(activity.getName());
            ratingTextView.setText(TravelFormatUtils.formatRating(activity.getRating()));
            reviewsTextView.setText(activity.getReviewCount() + " đánh giá");
            originalPriceTextView.setText(TravelFormatUtils.formatCurrency(activity.getOriginalPrice()));
            priceTextView.setText(TravelFormatUtils.formatCurrency(activity.getPrice()));

            bookmarkButton.setOnClickListener(v -> {
                boolean selected = !bookmarkButton.isSelected();
                bookmarkButton.setSelected(selected);
                bookmarkButton.setImageResource(selected ? R.drawable.ic_bookmark_filled : R.drawable.ic_saved);
                bookmarkButton.setColorFilter(ContextCompat.getColor(
                        itemView.getContext(),
                        selected ? R.color.traveloka_yellow : R.color.white
                ));
            });

            itemView.setOnClickListener(v -> {
                if (onActivityClickListener != null) {
                    onActivityClickListener.onActivityClick(activity);
                    return;
                }
                Toast.makeText(
                        itemView.getContext(),
                        "Mở chi tiết " + activity.getName(),
                        Toast.LENGTH_SHORT
                ).show();
            });
        }
    }
}
