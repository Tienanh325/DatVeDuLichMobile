package com.example.baitaplon;

import android.os.Bundle;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.example.baitaplon.adapters.BookingAdapter;
import com.example.baitaplon.models.Booking;
import android.database.Cursor;
import com.example.baitaplon.database.DatabaseHelper;
import com.example.baitaplon.models.User;
import com.example.baitaplon.utils.UserManager;
import java.util.ArrayList;
import java.util.List;

public class AllTransactionsActivity extends AppCompatActivity {

    private RecyclerView rvTransactions;
    private BookingAdapter adapter;

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_all_transactions);

        Toolbar toolbar = findViewById(R.id.toolbarTransactions);
        setSupportActionBar(toolbar);
        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        }
        toolbar.setNavigationOnClickListener(v -> finish());

        rvTransactions = findViewById(R.id.rvAllTransactions);
        rvTransactions.setLayoutManager(new LinearLayoutManager(this));
        
        loadAllTransactions();
    }

    private void loadAllTransactions() {
        User user = UserManager.getInstance(this).getUser();
        if (user == null) return;

        DatabaseHelper dbHelper = DatabaseHelper.getInstance(this);
        List<Booking> allBookings = new ArrayList<>();

        int userId = -1;
        try {
            userId = Integer.parseInt(user.getId());
        } catch (Exception ignored) {}

        if (userId != -1) {
            Cursor cursor = dbHelper.getBookingsByUser(userId);
            if (cursor != null) {
                while (cursor.moveToNext()) {
                    Booking booking = new Booking(
                            cursor.getString(cursor.getColumnIndexOrThrow(DatabaseHelper.COLUMN_ID)),
                            cursor.getString(cursor.getColumnIndexOrThrow(DatabaseHelper.COLUMN_BOOKING_SERVICE_TYPE)),
                            cursor.getString(cursor.getColumnIndexOrThrow(DatabaseHelper.COLUMN_BOOKING_SERVICE_ID)),
                            cursor.getString(cursor.getColumnIndexOrThrow(DatabaseHelper.COLUMN_BOOKING_SERVICE_NAME)),
                            cursor.getString(cursor.getColumnIndexOrThrow(DatabaseHelper.COLUMN_BOOKING_IMAGE)),
                            cursor.getString(cursor.getColumnIndexOrThrow(DatabaseHelper.COLUMN_BOOKING_DATE)),
                            cursor.getString(cursor.getColumnIndexOrThrow(DatabaseHelper.COLUMN_BOOKING_CHECKIN)),
                            cursor.getString(cursor.getColumnIndexOrThrow(DatabaseHelper.COLUMN_BOOKING_CHECKOUT)),
                            cursor.getDouble(cursor.getColumnIndexOrThrow(DatabaseHelper.COLUMN_BOOKING_TOTAL_PRICE)),
                            cursor.getString(cursor.getColumnIndexOrThrow(DatabaseHelper.COLUMN_BOOKING_STATUS)),
                            cursor.getInt(cursor.getColumnIndexOrThrow(DatabaseHelper.COLUMN_BOOKING_QUANTITY))
                    );
                    allBookings.add(booking);
                }
                cursor.close();
            }
        } else if (user.isAdmin()) {
            // For admin, we load all bookings from the database
            allBookings = dbHelper.getAllBookings();
        }

        adapter = new BookingAdapter(allBookings);
        rvTransactions.setAdapter(adapter);
    }
}