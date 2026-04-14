package com.example.btldulichmobile.adapters;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.example.btldulichmobile.R;
import com.example.btldulichmobile.models.Deal;
import java.util.ArrayList;
import java.util.List;

public class DealAdapter extends RecyclerView.Adapter<DealAdapter.DealViewHolder> {

    private final List<Deal> deals = new ArrayList<>();

    @NonNull
    @Override
    public DealViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_deal, parent, false);
        return new DealViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull DealViewHolder holder, int position) {
        holder.bind(deals.get(position));
    }

    @Override
    public int getItemCount() {
        return deals.size();
    }

    public void setDeals(List<Deal> newDeals) {
        deals.clear();
        deals.addAll(newDeals);
        notifyDataSetChanged();
    }

    static class DealViewHolder extends RecyclerView.ViewHolder {
        private final View coverView;
        private final TextView badgeTextView;
        private final TextView discountTextView;
        private final TextView titleTextView;
        private final TextView descriptionTextView;
        private final TextView codeTextView;
        private final TextView copyButton;

        DealViewHolder(@NonNull View itemView) {
            super(itemView);
            coverView = itemView.findViewById(R.id.deal_cover);
            badgeTextView = itemView.findViewById(R.id.deal_badge);
            discountTextView = itemView.findViewById(R.id.deal_discount);
            titleTextView = itemView.findViewById(R.id.deal_title);
            descriptionTextView = itemView.findViewById(R.id.deal_description);
            codeTextView = itemView.findViewById(R.id.deal_code);
            copyButton = itemView.findViewById(R.id.deal_copy_button);
        }

        void bind(Deal deal) {
            titleTextView.setText(deal.getTitle());
            descriptionTextView.setText(deal.getDescription());
            discountTextView.setText("-" + deal.getDiscount() + "%");
            codeTextView.setText(deal.getCode());
            badgeTextView.setText(deal.getDiscount() >= 40 ? "Sắp hết mã" : "Ưu đãi hot");

            int backgroundRes = R.drawable.bg_placeholder_pink;
            if ("Flight".equalsIgnoreCase(deal.getDealType())) {
                backgroundRes = R.drawable.bg_placeholder_blue;
            } else if ("Hotel".equalsIgnoreCase(deal.getDealType())) {
                backgroundRes = R.drawable.bg_placeholder_gold;
            } else if ("Package".equalsIgnoreCase(deal.getDealType())) {
                backgroundRes = R.drawable.bg_placeholder_green;
            }
            coverView.setBackgroundResource(backgroundRes);

            copyButton.setOnClickListener(v -> {
                ClipboardManager clipboardManager =
                        (ClipboardManager) itemView.getContext().getSystemService(Context.CLIPBOARD_SERVICE);
                if (clipboardManager != null) {
                    clipboardManager.setPrimaryClip(ClipData.newPlainText("coupon_code", deal.getCode()));
                }
                Toast.makeText(itemView.getContext(), "Đã sao chép mã " + deal.getCode(), Toast.LENGTH_SHORT).show();
            });
        }
    }
}
