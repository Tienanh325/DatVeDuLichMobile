package com.example.baitaplon.adapters;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.example.baitaplon.R;
import com.example.baitaplon.models.Flight;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.List;

public class FlightAdapter extends RecyclerView.Adapter<FlightAdapter.FlightViewHolder> {

    public interface OnFlightClickListener {
        void onFlightClick(Flight flight);
    }

    private final List<Flight> flights = new ArrayList<>();
    private OnFlightClickListener onFlightClickListener;

    @NonNull
    @Override
    public FlightViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_flight, parent, false);
        return new FlightViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull FlightViewHolder holder, int position) {
        holder.bind(flights.get(position), onFlightClickListener);
    }

    @Override
    public int getItemCount() {
        return flights.size();
    }

    public void setFlights(List<Flight> newFlights) {
        flights.clear();
        flights.addAll(newFlights);
        notifyDataSetChanged();
    }

    public void setOnFlightClickListener(OnFlightClickListener onFlightClickListener) {
        this.onFlightClickListener = onFlightClickListener;
    }

    static class FlightViewHolder extends RecyclerView.ViewHolder {
        private final TextView airlineTextView;
        private final TextView routeTextView;
        private final TextView timeTextView;
        private final TextView priceTextView;
        private final TextView discountTextView;
        private final DecimalFormat decimalFormat = new DecimalFormat("#,###");

        FlightViewHolder(@NonNull View itemView) {
            super(itemView);
            airlineTextView = itemView.findViewById(R.id.flight_airline);
            routeTextView = itemView.findViewById(R.id.flight_route);
            timeTextView = itemView.findViewById(R.id.flight_time);
            priceTextView = itemView.findViewById(R.id.flight_price);
            discountTextView = itemView.findViewById(R.id.flight_discount);
        }

        void bind(Flight flight, OnFlightClickListener onFlightClickListener) {
            airlineTextView.setText(flight.getAirlineName());
            routeTextView.setText(flight.getDepartureCity() + " -> " + flight.getArrivalCity());
            timeTextView.setText(flight.getDepartureTime() + " - " + flight.getArrivalTime());
            priceTextView.setText(com.example.baitaplon.utils.TravelFormatUtils.formatCurrency(flight.getPrice()));
            if (discountTextView != null) discountTextView.setVisibility(View.GONE);

            itemView.setOnClickListener(v -> {
                if (onFlightClickListener != null) {
                    onFlightClickListener.onFlightClick(flight);
                }
            });
        }
    }
}
