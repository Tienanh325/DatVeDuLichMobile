package com.example.baitaplon.adapters;

import android.graphics.Paint;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.example.baitaplon.R;
import com.example.baitaplon.models.Hotel;
import com.example.baitaplon.utils.TravelFormatUtils;
import java.util.ArrayList;
import java.util.List;

public class HotelAdapter extends RecyclerView.Adapter<HotelAdapter.HotelViewHolder> {

    public interface OnHotelClickListener {
        void onHotelClick(Hotel hotel);
    }

    private final List<Hotel> hotels = new ArrayList<>();
    private final int[] coverBackgrounds = {
            R.drawable.bg_placeholder_green,
            R.drawable.bg_placeholder_blue,
            R.drawable.bg_placeholder_pink,
            R.drawable.bg_placeholder_gold
    };
    private OnHotelClickListener onHotelClickListener;

    @NonNull
    @Override
    public HotelViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_hotel, parent, false);
        return new HotelViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull HotelViewHolder holder, int position) {
        holder.bind(
                hotels.get(position),
                coverBackgrounds[position % coverBackgrounds.length],
                onHotelClickListener
        );
    }

    @Override
    public int getItemCount() {
        return hotels.size();
    }

    public void setHotels(List<Hotel> newHotels) {
        hotels.clear();
        hotels.addAll(newHotels);
        notifyDataSetChanged();
    }

    public void setOnHotelClickListener(OnHotelClickListener onHotelClickListener) {
        this.onHotelClickListener = onHotelClickListener;
    }

    static class HotelViewHolder extends RecyclerView.ViewHolder {
        private final View coverView;
        private final TextView nameTextView;
        private final TextView locationTextView;
        private final TextView ratingTextView;
        private final TextView reviewsTextView;
        private final TextView originalPriceTextView;
        private final TextView priceTextView;
        private final TextView discountBadgeTextView;
        private final TextView promoTextView;

        HotelViewHolder(@NonNull View itemView) {
            super(itemView);
            coverView = itemView.findViewById(R.id.hotel_cover);
            nameTextView = itemView.findViewById(R.id.hotel_name);
            locationTextView = itemView.findViewById(R.id.hotel_location);
            ratingTextView = itemView.findViewById(R.id.hotel_rating);
            reviewsTextView = itemView.findViewById(R.id.hotel_reviews);
            originalPriceTextView = itemView.findViewById(R.id.hotel_original_price);
            priceTextView = itemView.findViewById(R.id.hotel_price);
            discountBadgeTextView = itemView.findViewById(R.id.hotel_discount_badge);
            promoTextView = itemView.findViewById(R.id.hotel_promo);
        }

        void bind(Hotel hotel, int backgroundRes, OnHotelClickListener onHotelClickListener) {
            coverView.setBackgroundResource(backgroundRes);
            nameTextView.setText(hotel.getName());
            locationTextView.setText(hotel.getLocation());
            ratingTextView.setText(TravelFormatUtils.formatRating(hotel.getRating()));
            reviewsTextView.setText(hotel.getReviewCount() + " đánh giá");
            priceTextView.setText(TravelFormatUtils.formatCurrency(hotel.getPrice()));

            if (originalPriceTextView != null) {
                originalPriceTextView.setVisibility(View.VISIBLE);
                originalPriceTextView.setText(TravelFormatUtils.formatCurrency(hotel.getOriginalPrice()));
                originalPriceTextView.setPaintFlags(originalPriceTextView.getPaintFlags() | Paint.STRIKE_THRU_TEXT_FLAG);
            }
            if (discountBadgeTextView != null && hotel.getDiscount() > 0) {
                discountBadgeTextView.setVisibility(View.VISIBLE);
                discountBadgeTextView.setText("-" + hotel.getDiscount() + "%");
            }
            if (promoTextView != null) promoTextView.setVisibility(View.VISIBLE);

            itemView.setOnClickListener(v -> {
                if (onHotelClickListener != null) {
                    onHotelClickListener.onHotelClick(hotel);
                    return;
                }
                Toast.makeText(
                        itemView.getContext(),
                        "Mở chi tiết " + hotel.getName(),
                        Toast.LENGTH_SHORT
                ).show();
            });
        }
    }
}
