package com.example.baitaplon.adapters;

import android.graphics.Paint;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.example.baitaplon.R;
import com.example.baitaplon.models.Hotel;
import com.example.baitaplon.utils.TravelFormatUtils;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public class HotelResultAdapter extends RecyclerView.Adapter<HotelResultAdapter.ViewHolder> {

    private final List<Hotel> hotels = new ArrayList<>();
    private final int[] images = {
            R.drawable.bg_placeholder_green,
            R.drawable.bg_placeholder_blue,
            R.drawable.bg_placeholder_pink,
            R.drawable.bg_placeholder_gold
    };

    public void setHotels(List<Hotel> newHotels) {
        hotels.clear();
        hotels.addAll(newHotels);
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_hotel_result, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        holder.bind(hotels.get(position), images[position % images.length]);
    }

    @Override
    public int getItemCount() {
        return hotels.size();
    }

    static class ViewHolder extends RecyclerView.ViewHolder {
        ImageView hotelImage;
        TextView hotelName, hotelAddress, hotelRating, hotelReviews, hotelDistance, hotelOldPrice, hotelPrice;

        ViewHolder(View itemView) {
            super(itemView);
            hotelImage = itemView.findViewById(R.id.hotelImage);
            hotelName = itemView.findViewById(R.id.hotelName);
            hotelAddress = itemView.findViewById(R.id.hotelAddress);
            hotelRating = itemView.findViewById(R.id.hotelRating);
            hotelReviews = itemView.findViewById(R.id.hotelReviews);
            hotelDistance = itemView.findViewById(R.id.hotelDistance);
            hotelOldPrice = itemView.findViewById(R.id.hotelOldPrice);
            hotelPrice = itemView.findViewById(R.id.hotelPrice);
            hotelOldPrice.setPaintFlags(hotelOldPrice.getPaintFlags() | Paint.STRIKE_THRU_TEXT_FLAG);
        }

        void bind(Hotel hotel, int imageRes) {
            hotelImage.setImageResource(imageRes);
            hotelName.setText(hotel.getName());
            hotelAddress.setText(hotel.getName()); // Mocking as original name
            hotelRating.setText(String.format(Locale.getDefault(), "%.1f/10", hotel.getRating()));
            hotelReviews.setText(String.format(Locale.getDefault(), "• %d đánh giá", hotel.getReviewCount()));
            hotelDistance.setText(String.format(Locale.getDefault(), "%s • 4.10 km từ Địa điểm hiện tại", hotel.getLocation()));
            
            hotelOldPrice.setText(TravelFormatUtils.formatCurrency(hotel.getOriginalPrice()));
            hotelPrice.setText(TravelFormatUtils.formatCurrency(hotel.getPrice()));

            itemView.setOnClickListener(v -> {
                android.content.Context context = itemView.getContext();
                android.content.Intent intent = com.example.baitaplon.HotelDetailActivity.createIntent(context, hotel);
                context.startActivity(intent);
            });
        }
    }
}
