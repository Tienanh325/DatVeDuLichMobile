package com.example.baitaplon;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.example.baitaplon.adapters.BookingAdapter;
import com.example.baitaplon.models.Booking;
import com.example.baitaplon.utils.BookingManager;
import java.util.List;

import java.util.ArrayList;
import java.util.stream.Collectors;

public class BookingsFragment extends Fragment {

    private RecyclerView rvBookings;
    private BookingAdapter adapter;
    private LinearLayout emptyState;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_bookings, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        rvBookings = view.findViewById(R.id.rvBookings);
        emptyState = view.findViewById(R.id.emptyBookingState);

        setupRecyclerView();
        loadBookings();

        // Redirect to global search
        View searchBar = view.findViewById(R.id.bookingSearchBar);
        if (searchBar != null) {
            searchBar.setOnClickListener(v -> {
                startActivity(new Intent(requireContext(), ActivitySearchActivity.class));
            });
        }

        bindAction(view.findViewById(R.id.bookingPromoAction), "Mở khám phá");
        
        View actionAllOrders = view.findViewById(R.id.actionAllOrders);
        if (actionAllOrders != null) {
            actionAllOrders.setOnClickListener(v -> {
                Intent intent = new Intent(requireContext(), AllTransactionsActivity.class);
                startActivity(intent);
            });
        }
    }

    private void setupRecyclerView() {
        rvBookings.setLayoutManager(new LinearLayoutManager(requireContext()));
        adapter = new BookingAdapter(new ArrayList<>());
        rvBookings.setAdapter(adapter);
    }

    private void loadBookings() {
        // Clear old mock/session data and load from DB for better sync with Admin
        List<Booking> list = new ArrayList<>();
        com.example.baitaplon.database.DatabaseHelper dbHelper = com.example.baitaplon.database.DatabaseHelper.getInstance(requireContext());
        
        // Use dynamic userId from UserManager
        int userId = -1;
        com.example.baitaplon.models.User user = com.example.baitaplon.utils.UserManager.getInstance(requireContext()).getUser();
        if (user != null) {
            try {
                userId = Integer.parseInt(user.getId());
            } catch (NumberFormatException e) {
                e.printStackTrace();
            }
        }

        if (userId != -1) {
            android.database.Cursor cursor = dbHelper.getBookingsByUser(userId);

            if (cursor != null && cursor.moveToFirst()) {
                do {
                    String status = cursor.getString(cursor.getColumnIndexOrThrow(com.example.baitaplon.database.DatabaseHelper.COLUMN_BOOKING_STATUS));
                    // Only show Pending (Chờ xử lý) bookings in this tab
                    if ("Pending".equalsIgnoreCase(status)) {
                        Booking b = new Booking();
                        b.setId("BK" + cursor.getInt(cursor.getColumnIndexOrThrow(com.example.baitaplon.database.DatabaseHelper.COLUMN_ID)));
                        b.setItemName(cursor.getString(cursor.getColumnIndexOrThrow(com.example.baitaplon.database.DatabaseHelper.COLUMN_BOOKING_SERVICE_NAME)));
                        b.setBookingType(cursor.getString(cursor.getColumnIndexOrThrow(com.example.baitaplon.database.DatabaseHelper.COLUMN_BOOKING_SERVICE_TYPE)));
                        b.setBookingDate(cursor.getString(cursor.getColumnIndexOrThrow(com.example.baitaplon.database.DatabaseHelper.COLUMN_BOOKING_DATE)));
                        b.setStatus(status);
                        b.setTotalPrice(cursor.getDouble(cursor.getColumnIndexOrThrow(com.example.baitaplon.database.DatabaseHelper.COLUMN_BOOKING_TOTAL_PRICE)));
                        list.add(b);
                    }
                } while (cursor.moveToNext());
                cursor.close();
            }
        }

        if (list.isEmpty()) {
            emptyState.setVisibility(View.VISIBLE);
            rvBookings.setVisibility(View.GONE);
        } else {
            emptyState.setVisibility(View.GONE);
            rvBookings.setVisibility(View.VISIBLE);
            adapter.updateData(list);
        }
    }

    @Override
    public void onResume() {
        super.onResume();
        loadBookings(); // Refresh when returning to fragment
    }

    private void bindAction(View actionView, String message) {
        if (actionView != null) {
            actionView.setOnClickListener(v -> Toast.makeText(requireContext(), message, Toast.LENGTH_SHORT).show());
        }
    }
}
