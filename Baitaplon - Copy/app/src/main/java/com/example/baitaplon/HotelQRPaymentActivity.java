package com.example.baitaplon;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.Toolbar;
import com.example.baitaplon.models.Booking;
import com.example.baitaplon.models.User;
import com.example.baitaplon.utils.UserManager;
import com.example.baitaplon.database.DatabaseHelper;

public class HotelQRPaymentActivity extends BaseEdgeToEdgeActivity {

    public static Intent createIntent(Context context) {
        return new Intent(context, HotelQRPaymentActivity.class);
    }

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_hotel_qr_payment);
        
        setupToolbar();
        setupPaymentInfo();
        setupActions();
    }

    private void setupPaymentInfo() {
        double totalPrice = getIntent().getDoubleExtra("total_price", 986003.0);
        TextView tvAmount = findViewById(R.id.tvPaymentAmount);
        if (tvAmount != null) {
            tvAmount.setText(com.example.baitaplon.utils.TravelFormatUtils.formatCurrency(totalPrice));
        }
    }

    private void setupToolbar() {
        Toolbar toolbar = findViewById(R.id.toolbarQR);
        setSupportActionBar(toolbar);
        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayShowTitleEnabled(false);
        }
        toolbar.setNavigationOnClickListener(v -> getOnBackPressedDispatcher().onBackPressed());
    }

    private void setupActions() {
        findViewById(R.id.btnDoneQR).setOnClickListener(v -> {
            String hotelName = getIntent().getStringExtra("hotel_name");
            if (hotelName == null) hotelName = "The Grace Hotel Dalat";
            double totalPrice = getIntent().getDoubleExtra("total_price", 986003.0);
            
            // Get Current User ID
            User currentUser = UserManager.getInstance(this).getUser();
            int userId = -1;
            if (currentUser != null && currentUser.getId() != null) {
                try {
                    userId = Integer.parseInt(currentUser.getId());
                } catch (NumberFormatException e) {
                    userId = -1;
                }
            }

            String currentDateTime = new java.text.SimpleDateFormat("yyyy-MM-dd HH:mm:ss", java.util.Locale.getDefault()).format(new java.util.Date());

            // 1. Create Booking object
            Booking booking = new Booking();
            booking.setId("BK" + System.currentTimeMillis());
            booking.setBookingType("Hotel");
            booking.setItemName(hotelName);
            booking.setBookingDate(currentDateTime);
            booking.setCheckInDate("2023-10-20"); // Standardize dates for SQLite
            booking.setCheckOutDate("2023-10-21");
            booking.setTotalPrice(totalPrice);
            booking.setStatus("Pending");

            // 2. Save to DatabaseHelper (For Admin and persistence)
            DatabaseHelper dbHelper = DatabaseHelper.getInstance(this);
            dbHelper.addBooking(userId, booking);

            showToast("Thanh toán thành công! Đang chờ admin xác nhận.");

            Intent intent = new Intent(this, MainActivity.class);
            intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_NEW_TASK);
            intent.putExtra("SELECT_TAB", "BOOKINGS");
            startActivity(intent);
            finish();
        });
    }
}
