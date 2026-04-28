package com.example.baitaplon;

import android.content.Intent;
import android.os.Bundle;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;

import com.example.baitaplon.models.Booking;
import com.example.baitaplon.models.User;
import com.example.baitaplon.utils.UserManager;
import com.example.baitaplon.database.DatabaseHelper;

public class TrainQRPaymentActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_train_qr_payment);

        Toolbar toolbar = findViewById(R.id.toolbarTrainQR);
        toolbar.setNavigationOnClickListener(v -> finish());

        double price = getIntent().getDoubleExtra("price", 0);
        ((TextView) findViewById(R.id.tvTrainQRTotal)).setText(String.format("%,.0f VND", price));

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
            booking.setId("TR" + System.currentTimeMillis());
            booking.setBookingType("Train");
            booking.setItemName("Vé tàu hỏa");
            booking.setBookingDate(currentDateTime);
            booking.setTotalPrice(price);
            booking.setStatus("Pending");

            // 2. Save to DatabaseHelper
            DatabaseHelper dbHelper = DatabaseHelper.getInstance(this);
            dbHelper.addBooking(userId, booking);

            Toast.makeText(this, "Thanh toán thành công! Đang chờ admin xác nhận", Toast.LENGTH_LONG).show();
            Intent intent = new Intent(this, MainActivity.class);
            intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_NEW_TASK);
            intent.putExtra("SELECT_TAB", "BOOKINGS");
            startActivity(intent);
            finish();
        });
    }
}
