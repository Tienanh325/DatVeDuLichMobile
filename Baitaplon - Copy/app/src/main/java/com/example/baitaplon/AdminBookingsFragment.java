package com.example.baitaplon;

import android.app.Dialog;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.TextView;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.example.baitaplon.models.Booking;
import com.example.baitaplon.utils.TravelFormatUtils;
import java.util.ArrayList;
import java.util.List;

public class AdminBookingsFragment extends Fragment {

    private RecyclerView rvAdminBookings;
    private BookingAdapter adapter;
    private List<Booking> allBookings = new ArrayList<>();
    private TextView tabAll, tabPending, tabConfirmed, tabCancelled;
    private String currentFilter = "";
    private com.example.baitaplon.database.DatabaseHelper dbHelper;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_admin_bookings, container, false);
        dbHelper = new com.example.baitaplon.database.DatabaseHelper(requireContext());
        initViews(view);
        loadDataFromDatabase();
        setupTabs();
        
        adapter = new BookingAdapter(allBookings);
        rvAdminBookings.setLayoutManager(new LinearLayoutManager(getContext()));
        rvAdminBookings.setAdapter(adapter);
        return view;
    }

    private void loadDataFromDatabase() {
        allBookings.clear();
        List<Booking> bookings = dbHelper.getAllBookings();
        Log.d("AdminBookingsFragment", "getAllBookings: " + bookings);
        allBookings.addAll(bookings);
    }

    private void refreshData() {
        loadDataFromDatabase();
        filterBookings(currentFilter);
    }

    private void initViews(View view) {
        rvAdminBookings = view.findViewById(R.id.rvAdminBookings);
        tabAll = view.findViewById(R.id.tabAll);
        tabPending = view.findViewById(R.id.tabPending);
        tabConfirmed = view.findViewById(R.id.tabConfirmed);
        tabCancelled = view.findViewById(R.id.tabCancelled);
    }



    private void setupTabs() {
        View.OnClickListener listener = v -> {
            resetTabs();
            v.setBackgroundResource(R.drawable.bg_tab_selected);
            ((TextView) v).setTextColor(ContextCompat.getColor(requireContext(), R.color.white));
            
            currentFilter = "";
            if (v.getId() == R.id.tabPending) currentFilter = "Pending";
            else if (v.getId() == R.id.tabConfirmed) currentFilter = "Confirmed";
            else if (v.getId() == R.id.tabCancelled) currentFilter = "Cancelled";
            
            filterBookings(currentFilter);
        };

        tabAll.setOnClickListener(listener);
        tabPending.setOnClickListener(listener);
        tabConfirmed.setOnClickListener(listener);
        tabCancelled.setOnClickListener(listener);
    }

    private void resetTabs() {
        int unselectedColor = Color.parseColor("#718096");
        tabAll.setBackgroundResource(R.drawable.bg_tab_unselected);
        tabAll.setTextColor(unselectedColor);
        tabPending.setBackgroundResource(R.drawable.bg_tab_unselected);
        tabPending.setTextColor(unselectedColor);
        tabConfirmed.setBackgroundResource(R.drawable.bg_tab_unselected);
        tabConfirmed.setTextColor(unselectedColor);
        tabCancelled.setBackgroundResource(R.drawable.bg_tab_unselected);
        tabCancelled.setTextColor(unselectedColor);
    }

    private void filterBookings(String status) {
        if (status.isEmpty()) {
            adapter.updateList(allBookings);
            return;
        }
        List<Booking> filtered = new ArrayList<>();
        for (Booking b : allBookings) {
            if (b.getStatus().equalsIgnoreCase(status)) {
                filtered.add(b);
            }
        }
        adapter.updateList(filtered);
    }

    private void showConfirmDialog(Booking booking, int position) {
        Dialog dialog = new Dialog(requireContext());
        dialog.requestWindowFeature(Window.FEATURE_NO_TITLE);
        dialog.setContentView(R.layout.dialog_admin_confirm_booking);
        
        if (dialog.getWindow() != null) {
            dialog.getWindow().setBackgroundDrawable(new ColorDrawable(Color.TRANSPARENT));
            dialog.getWindow().setLayout(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        }

        dialog.findViewById(R.id.btnClose).setOnClickListener(v -> dialog.dismiss());

        dialog.findViewById(R.id.btnConfirm).setOnClickListener(v -> {
            dbHelper.updateBookingStatus(booking.getId(), "Confirmed");
            refreshData();
            Toast.makeText(getContext(), "Đã xác nhận đơn hàng", Toast.LENGTH_SHORT).show();
            dialog.dismiss();
        });

        dialog.findViewById(R.id.btnCancel).setOnClickListener(v -> {
            dbHelper.updateBookingStatus(booking.getId(), "Cancelled");
            refreshData();
            Toast.makeText(getContext(), "Đã hủy đơn hàng", Toast.LENGTH_SHORT).show();
            dialog.dismiss();
        });

        dialog.show();
    }

    private class BookingAdapter extends RecyclerView.Adapter<BookingAdapter.ViewHolder> {
        private List<Booking> list;

        BookingAdapter(List<Booking> list) { this.list = new ArrayList<>(list); }

        void updateList(List<Booking> newList) {
            this.list = new ArrayList<>(newList);
            notifyDataSetChanged();
        }

        @NonNull
        @Override
        public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
            View v = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_admin_booking_card, parent, false);
            return new ViewHolder(v);
        }

        @Override
        public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
            Booking b = list.get(position);
            holder.tvId.setText("#" + b.getId());
            holder.tvName.setText("Nguyễn Văn An");
            holder.tvService.setText(b.getItemName());
            holder.tvDate.setText(b.getCheckInDate());
            holder.tvPrice.setText(TravelFormatUtils.formatCurrency(b.getTotalPrice()));

            if (b.getStatus().equalsIgnoreCase("Confirmed")) {
                holder.tvStatus.setText("ĐÃ XÁC NHẬN");
                holder.tvStatus.setBackgroundResource(R.drawable.bg_status_confirmed);
                holder.tvStatus.setTextColor(Color.parseColor("#2E7D32"));
            } else if (b.getStatus().equalsIgnoreCase("Pending")) {
                holder.tvStatus.setText("CHỜ XỬ LÝ");
                holder.tvStatus.setBackgroundResource(R.drawable.bg_status_pending);
                holder.tvStatus.setTextColor(Color.parseColor("#E65100"));
            } else {
                holder.tvStatus.setText("ĐÃ HỦY");
                holder.tvStatus.setBackgroundResource(R.drawable.bg_tab_unselected);
                holder.tvStatus.setTextColor(Color.parseColor("#718096"));
            }

            holder.itemView.setOnClickListener(v -> {
                if (b.getStatus().equalsIgnoreCase("Pending")) {
                    showConfirmDialog(b, holder.getAdapterPosition());
                }
            });
        }

        @Override
        public int getItemCount() { return list.size(); }

        class ViewHolder extends RecyclerView.ViewHolder {
            TextView tvId, tvStatus, tvName, tvService, tvDate, tvPrice;
            ViewHolder(View v) {
                super(v);
                tvId = v.findViewById(R.id.tvBookingId);
                tvStatus = v.findViewById(R.id.tvStatusBadge);
                tvName = v.findViewById(R.id.tvCustomerName);
                tvService = v.findViewById(R.id.tvServiceName);
                tvDate = v.findViewById(R.id.tvTravelDate);
                tvPrice = v.findViewById(R.id.tvTotalPrice);
            }
        }
    }
}
