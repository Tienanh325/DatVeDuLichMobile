package com.example.baitaplon.adapters;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.example.baitaplon.R;
import com.example.baitaplon.models.Train;
import java.util.List;

public class TrainAdapter extends RecyclerView.Adapter<TrainAdapter.ViewHolder> {

    private List<Train> trains;
    private OnTrainClickListener listener;

    public interface OnTrainClickListener {
        void onTrainClick(Train train);
        void onBookClick(Train train);
    }

    private int expandedPosition = -1;

    public TrainAdapter(List<Train> trains, OnTrainClickListener listener) {
        this.trains = trains;
        this.listener = listener;
    }

    public void setTrains(List<Train> newTrains) {
        this.trains = newTrains;
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_train, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        Train train = trains.get(position);
        holder.name.setText(train.getName());
        holder.type.setText("Tàu " + train.getType() + " - " + train.getSeatType());
        holder.rating.setText("★ " + train.getRating() + "/5");
        holder.depTime.setText(train.getDepartureTime());
        holder.arrTime.setText(train.getArrivalTime());
        holder.depStation.setText(train.getDepartureStation());
        holder.arrStation.setText(train.getArrivalStation());
        holder.duration.setText(train.getDuration());
        holder.price.setText(com.example.baitaplon.utils.TravelFormatUtils.formatCurrency(train.getPrice()));

        // Expansion logic
        boolean isExpanded = position == expandedPosition;
        if (holder.viewDivider != null) holder.viewDivider.setVisibility(isExpanded ? View.VISIBLE : View.GONE);
        if (holder.layoutDetailContent != null) holder.layoutDetailContent.setVisibility(isExpanded ? View.VISIBLE : View.GONE);

        holder.itemView.setOnClickListener(v -> {
            int previousExpandedPosition = expandedPosition;
            expandedPosition = isExpanded ? -1 : position;
            notifyItemChanged(previousExpandedPosition);
            notifyItemChanged(position);
            listener.onTrainClick(train);
        });
        holder.btnBook.setOnClickListener(v -> listener.onBookClick(train));
    }

    @Override
    public int getItemCount() {
        return trains.size();
    }

    static class ViewHolder extends RecyclerView.ViewHolder {
        TextView name, type, rating, depTime, arrTime, depStation, arrStation, duration, price, btnBook;
        View viewDivider, layoutDetailContent;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            name = itemView.findViewById(R.id.tvTrainName);
            type = itemView.findViewById(R.id.tvTrainType);
            rating = itemView.findViewById(R.id.tvRating);
            depTime = itemView.findViewById(R.id.tvDepTime);
            arrTime = itemView.findViewById(R.id.tvArrTime);
            depStation = itemView.findViewById(R.id.tvDepStation);
            arrStation = itemView.findViewById(R.id.tvArrStation);
            duration = itemView.findViewById(R.id.tvDuration);
            price = itemView.findViewById(R.id.tvPrice);
            btnBook = itemView.findViewById(R.id.btnBook);
            viewDivider = itemView.findViewById(R.id.viewDivider);
            layoutDetailContent = itemView.findViewById(R.id.layoutDetailContent);
        }
    }
}
