package com.example.btldulichmobile.adapters;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.example.btldulichmobile.R;
import com.example.btldulichmobile.models.Flight;
import com.example.btldulichmobile.utils.TravelFormatUtils;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public class FlightResultAdapter extends RecyclerView.Adapter<FlightResultAdapter.FlightResultViewHolder> {

    public interface OnFlightClickListener {
        void onFlightClick(Flight flight);
    }

    private final List<Flight> flights = new ArrayList<>();
    private OnFlightClickListener onFlightClickListener;

    @NonNull
    @Override
    public FlightResultViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_flight_result, parent, false);
        return new FlightResultViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull FlightResultViewHolder holder, int position) {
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

    static class FlightResultViewHolder extends RecyclerView.ViewHolder {
        private final TextView departureTimeTextView;
        private final TextView departureCodeTextView;
        private final TextView arrivalTimeTextView;
        private final TextView arrivalCodeTextView;
        private final TextView durationTextView;
        private final TextView stopTypeTextView;
        private final TextView airlineTextView;
        private final TextView baggageTextView;
        private final TextView priceTextView;

        FlightResultViewHolder(@NonNull View itemView) {
            super(itemView);
            departureTimeTextView = itemView.findViewById(R.id.resultDepartureTime);
            departureCodeTextView = itemView.findViewById(R.id.resultDepartureCode);
            arrivalTimeTextView = itemView.findViewById(R.id.resultArrivalTime);
            arrivalCodeTextView = itemView.findViewById(R.id.resultArrivalCode);
            durationTextView = itemView.findViewById(R.id.resultDuration);
            stopTypeTextView = itemView.findViewById(R.id.resultStopType);
            airlineTextView = itemView.findViewById(R.id.resultAirlineName);
            baggageTextView = itemView.findViewById(R.id.resultBaggage);
            priceTextView = itemView.findViewById(R.id.resultPrice);
        }

        void bind(Flight flight, OnFlightClickListener onFlightClickListener) {
            departureTimeTextView.setText(flight.getDepartureTime());
            departureCodeTextView.setText(getAirportCode(flight.getDepartureCity()));
            arrivalTimeTextView.setText(flight.getArrivalTime());
            arrivalCodeTextView.setText(getAirportCode(flight.getArrivalCity()));
            durationTextView.setText(flight.getDuration());
            stopTypeTextView.setText(flight.getStops() == 0 ? "Bay thẳng" : flight.getStops() + " điểm dừng");
            airlineTextView.setText(flight.getAirlineName());
            baggageTextView.setText("0 kg hành lý ký gửi");
            priceTextView.setText(TravelFormatUtils.formatCurrency(flight.getPrice()));

            itemView.setOnClickListener(v -> {
                if (onFlightClickListener != null) {
                    onFlightClickListener.onFlightClick(flight);
                    return;
                }
                Toast.makeText(
                        itemView.getContext(),
                        "Đã chọn " + flight.getAirlineName() + " " + flight.getDepartureTime(),
                        Toast.LENGTH_SHORT
                ).show();
            });
        }

        private String getAirportCode(String city) {
            String normalized = city.toLowerCase(Locale.ROOT);
            if (normalized.contains("hà nội") || normalized.contains("ha noi")) {
                return "HAN";
            }
            if (normalized.contains("hồ chí minh")
                    || normalized.contains("ho chi minh")
                    || normalized.contains("tp hcm")
                    || normalized.contains("sài gòn")
                    || normalized.contains("sai gon")) {
                return "SGN";
            }
            if (normalized.contains("bangkok")) {
                return "BKKA";
            }
            if (normalized.contains("đà nẵng") || normalized.contains("da nang")) {
                return "DAD";
            }
            return city.length() >= 3 ? city.substring(0, 3).toUpperCase(Locale.ROOT) : city.toUpperCase(Locale.ROOT);
        }
    }
}
