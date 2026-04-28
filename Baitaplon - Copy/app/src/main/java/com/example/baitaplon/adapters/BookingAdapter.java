package com.example.baitaplon.adapters;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.example.baitaplon.R;
import com.example.baitaplon.FlightDetailActivity;
import com.example.baitaplon.HotelDetailActivity;
import com.example.baitaplon.models.Booking;
import com.example.baitaplon.utils.TravelFormatUtils;
import android.content.Intent;
import java.util.List;

public class BookingAdapter extends RecyclerView.Adapter<BookingAdapter.BookingViewHolder> {

    private List<Booking> bookings;

    public interface OnBookingClickListener {
        void onBookingClick(Booking booking);
    }

    private OnBookingClickListener listener;

    public BookingAdapter(List<Booking> bookings) {
        this.bookings = bookings;
    }

    public void setOnBookingClickListener(OnBookingClickListener listener) {
        this.listener = listener;
    }

    @NonNull
    @Override
    public BookingViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_booking, parent, false);
        return new BookingViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull BookingViewHolder holder, int position) {
        Booking booking = bookings.get(position);
        holder.tvBookingType.setText(booking.getBookingType());
        
        String status = booking.getStatus();
        holder.tvBookingStatus.setText(status.toUpperCase());
        
        if ("PENDING".equalsIgnoreCase(status) || "Đang chờ".equalsIgnoreCase(status)) {
            holder.tvBookingStatus.setText("CHỜ XỬ LÝ");
            holder.tvBookingStatus.setTextColor(holder.itemView.getContext().getColor(R.color.traveloka_orange));
            holder.tvBookingStatus.setBackgroundResource(R.drawable.bg_surface_orange); 
        } else if ("CONFIRMED".equalsIgnoreCase(status) || "THÀNH CÔNG".equalsIgnoreCase(status)) {
            holder.tvBookingStatus.setText("ĐÃ XÁC NHẬN");
            holder.tvBookingStatus.setTextColor(holder.itemView.getContext().getColor(R.color.traveloka_green));
            holder.tvBookingStatus.setBackgroundResource(R.drawable.bg_surface_green);
        } else if ("CANCELLED".equalsIgnoreCase(status) || "ĐÃ HỦY".equalsIgnoreCase(status)) {
            holder.tvBookingStatus.setText("ĐÃ HỦY");
            holder.tvBookingStatus.setTextColor(android.graphics.Color.GRAY);
            holder.tvBookingStatus.setBackgroundResource(R.drawable.bg_tab_unselected);
        }

        holder.tvItemName.setText(booking.getItemName());
        holder.tvBookingDate.setText(booking.getBookingDate());
        holder.tvTotalPrice.setText(TravelFormatUtils.formatCurrency(Math.round(booking.getTotalPrice())));

        holder.itemView.setOnClickListener(v -> {
            if (listener != null) {
                listener.onBookingClick(booking);
            } else {
                // Default behavior if no listener is set
                if ("FLIGHT".equals(booking.getBookingType())) {
                    // Logic to open flight detail
                    Intent intent = new Intent(v.getContext(), FlightDetailActivity.class);
                    // Since we don't have the full Flight object, we might need a different detail view or pass basic info
                    intent.putExtra("extra_price", booking.getTotalPrice());
                    v.getContext().startActivity(intent);
                } else if ("HOTEL".equals(booking.getBookingType())) {
                    Intent intent = new Intent(v.getContext(), HotelDetailActivity.class);
                    v.getContext().startActivity(intent);
                }
            }
        });
    }

    @Override
    public int getItemCount() {
        return bookings.size();
    }

    public void updateData(List<Booking> newBookings) {
        this.bookings = newBookings;
        notifyDataSetChanged();
    }

    static class BookingViewHolder extends RecyclerView.ViewHolder {
        TextView tvBookingType, tvBookingStatus, tvItemName, tvBookingDate, tvTotalPrice;

        public BookingViewHolder(@NonNull View itemView) {
            super(itemView);
            tvBookingType = itemView.findViewById(R.id.tvBookingType);
            tvBookingStatus = itemView.findViewById(R.id.tvBookingStatus);
            tvItemName = itemView.findViewById(R.id.tvItemName);
            tvBookingDate = itemView.findViewById(R.id.tvBookingDate);
            tvTotalPrice = itemView.findViewById(R.id.tvTotalPrice);
        }
    }
}
