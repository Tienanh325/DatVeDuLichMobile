package com.example.baitaplon;

import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.example.baitaplon.models.Booking;
import com.example.baitaplon.utils.TravelFormatUtils;
import java.util.ArrayList;
import java.util.List;

public class AdminBookingManagementActivity extends AppCompatActivity {

    private RecyclerView rvAdminBookings;
    private BookingAdapter adapter;
    private List<Booking> allBookings = new ArrayList<>();
    private TextView tabAll, tabPending, tabConfirmed, tabCancelled;

    private com.example.baitaplon.database.DatabaseHelper dbHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.fragment_admin_bookings);

        dbHelper = com.example.baitaplon.database.DatabaseHelper.getInstance(this);
        initViews();
        loadRealData();
        setupTabs();
        
        adapter = new BookingAdapter(allBookings);
        rvAdminBookings.setLayoutManager(new LinearLayoutManager(this));
        rvAdminBookings.setAdapter(adapter);
    }

    private void loadRealData() {
        allBookings.clear();
        new Thread(() -> {
            android.database.sqlite.SQLiteDatabase db = dbHelper.getReadableDatabase();
            android.database.Cursor cursor = db.query("bookings", null, null, null, null, null, "booking_date DESC");
            
            List<Booking> loadedBookings = new ArrayList<>();
            if (cursor != null && cursor.moveToFirst()) {
                do {
                    Booking b = new Booking();
                    b.setId(String.valueOf(cursor.getInt(cursor.getColumnIndexOrThrow("id"))));
                    b.setItemName(cursor.getString(cursor.getColumnIndexOrThrow("service_name")));
                    b.setBookingType(cursor.getString(cursor.getColumnIndexOrThrow("service_type")));
                    b.setCheckInDate(cursor.getString(cursor.getColumnIndexOrThrow("booking_date")));
                    b.setStatus(cursor.getString(cursor.getColumnIndexOrThrow("status")));
                    b.setTotalPrice(cursor.getDouble(cursor.getColumnIndexOrThrow("total_price")));
                    loadedBookings.add(b);
                } while (cursor.moveToNext());
                cursor.close();
            }
            
            runOnUiThread(() -> {
                allBookings.addAll(loadedBookings);
                if (allBookings.isEmpty()) {
                    loadMockData();
                }
                if (adapter != null) {
                    adapter.updateList(allBookings);
                }
            });
        }).start();
    }

    private void initViews() {
        rvAdminBookings = findViewById(R.id.rvAdminBookings);
        tabAll = findViewById(R.id.tabAll);
        tabPending = findViewById(R.id.tabPending);
        tabConfirmed = findViewById(R.id.tabConfirmed);
        tabCancelled = findViewById(R.id.tabCancelled);
        
        findViewById(R.id.tvHeaderTitle).setOnClickListener(v -> finish());
    }

    private void loadMockData() {
        // Mock data removed
    }

    private void setupTabs() {
        View.OnClickListener listener = v -> {
            resetTabs();
            v.setBackgroundResource(R.drawable.bg_tab_selected);
            ((TextView) v).setTextColor(ContextCompat.getColor(this, R.color.white));
            
            String status = "";
            if (v.getId() == R.id.tabPending) status = "Pending";
            else if (v.getId() == R.id.tabConfirmed) status = "Confirmed";
            else if (v.getId() == R.id.tabCancelled) status = "Cancelled";
            
            filterBookings(status);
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
            holder.tvName.setText("Nguyễn Văn An"); // Simulating customer name
            holder.tvService.setText(b.getItemName());
            holder.tvDate.setText(b.getCheckInDate());
            holder.tvPrice.setText(TravelFormatUtils.formatCurrency(b.getTotalPrice()));

            setStatusBadge(holder.tvStatus, b.getStatus());

            holder.itemView.setOnClickListener(v -> {
                showStatusUpdateDialog(b);
            });
        }

        private void setStatusBadge(TextView tvStatus, String status) {
            if (status.equalsIgnoreCase("Confirmed")) {
                tvStatus.setText("ĐÃ XÁC NHẬN");
                tvStatus.setBackgroundResource(R.drawable.bg_status_confirmed);
                tvStatus.setTextColor(Color.parseColor("#2E7D32"));
            } else if (status.equalsIgnoreCase("Pending")) {
                tvStatus.setText("CHỜ XỬ LÝ");
                tvStatus.setBackgroundResource(R.drawable.bg_status_pending);
                tvStatus.setTextColor(Color.parseColor("#E65100"));
            } else {
                tvStatus.setText("ĐÃ HỦY");
                tvStatus.setBackgroundResource(R.drawable.bg_tab_unselected);
                tvStatus.setTextColor(Color.parseColor("#718096"));
            }
        }

        private void showStatusUpdateDialog(Booking b) {
            android.app.AlertDialog.Builder builder = new android.app.AlertDialog.Builder(AdminBookingManagementActivity.this);
            builder.setTitle("Cập nhật trạng thái");
            String[] options = {"Pending", "Confirmed", "Cancelled"};
            builder.setItems(options, (dialog, which) -> {
                String newStatus = options[which];
                dbHelper.updateBookingStatus(b.getId(), newStatus);
                loadRealData();
                adapter.updateList(allBookings);
            });
            builder.show();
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