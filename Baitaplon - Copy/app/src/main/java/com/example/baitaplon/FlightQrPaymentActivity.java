package com.example.baitaplon;

import android.content.Intent;
import android.os.Bundle;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.Toolbar;
import com.example.baitaplon.utils.TravelFormatUtils;

import android.widget.Toast;
import com.example.baitaplon.models.Booking;
import com.example.baitaplon.models.User;
import com.example.baitaplon.utils.UserManager;
import com.example.baitaplon.database.DatabaseHelper;

public class FlightQrPaymentActivity extends BaseEdgeToEdgeActivity {

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        initScreen(R.layout.activity_flight_qr_payment, R.id.qrPaymentRoot);

        Toolbar toolbar = findViewById(R.id.toolbarQR);
        toolbar.setNavigationOnClickListener(v -> finish());

        String priceStr = getIntent().getStringExtra("price_formatted");
        double price = getIntent().getDoubleExtra("price", 0);
        String route = getIntent().getStringExtra("route");

        if (priceStr != null) {
            ((TextView) findViewById(R.id.flightQRPrice)).setText(priceStr);
        }

        findViewById(R.id.btnDoneQR).setOnClickListener(v -> {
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
            booking.setId("FL" + System.currentTimeMillis());
            booking.setBookingType("Flight");
            booking.setItemName("Chuyến bay " + (route != null ? route : ""));
            booking.setBookingDate(currentDateTime);
            booking.setTotalPrice(price);
            booking.setStatus("Pending");

            // 2. Save to DatabaseHelper
            DatabaseHelper dbHelper = DatabaseHelper.getInstance(this);
            dbHelper.addBooking(userId, booking);

            Toast.makeText(this, "Thanh toán thành công! Đang chờ admin xác nhận", Toast.LENGTH_LONG).show();
            
            Intent intent = new Intent(this, MainActivity.class);
            intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
            intent.putExtra("SELECT_TAB", "BOOKINGS");
            startActivity(intent);
            finish();
        });
    }
}
