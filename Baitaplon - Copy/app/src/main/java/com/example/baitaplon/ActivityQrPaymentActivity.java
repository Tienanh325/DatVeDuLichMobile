package com.example.baitaplon;

import android.content.Intent;
import android.os.Bundle;
import android.widget.TextView;
import androidx.annotation.Nullable;
import com.example.baitaplon.utils.TravelFormatUtils;
import com.example.baitaplon.utils.SavedManager;
import com.example.baitaplon.database.DatabaseHelper;
import com.example.baitaplon.utils.UserManager;
import com.example.baitaplon.models.User;

public class ActivityQrPaymentActivity extends BaseEdgeToEdgeActivity {

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_activity_qr_payment);
        setupBackButton(R.id.toolbarActivityQR);

        String activityName = getIntent().getStringExtra("activity_name");
        double totalAmount = getIntent().getDoubleExtra("total_amount", 0);

        ((TextView) findViewById(R.id.tvActivityQRName)).setText(activityName);
        ((TextView) findViewById(R.id.tvActivityQRTotal)).setText(TravelFormatUtils.formatCurrency(totalAmount));

        findViewById(R.id.btnActivityConfirmPayment).setOnClickListener(v -> {
            // 1. Lấy thông tin User hiện tại
            User currentUser = UserManager.getInstance(this).getUser();
            int userId = -1;
            if (currentUser != null && currentUser.getId() != null) {
                try {
                    userId = Integer.parseInt(currentUser.getId());
                } catch (NumberFormatException e) {
                    userId = -1; // Fallback for non-numeric IDs like "admin_001"
                }
            }

            // 2. Tạo đối tượng Booking
            String bookingId = "ACT" + System.currentTimeMillis();
            com.example.baitaplon.models.Booking booking = new com.example.baitaplon.models.Booking(
                bookingId,
                "Activity",
                "activity_id", // Nên lấy ID thực tế từ Intent nếu có
                activityName,
                "", // image
                new java.text.SimpleDateFormat("yyyy-MM-dd HH:mm:ss", java.util.Locale.getDefault()).format(new java.util.Date()),
                "2026-05-01", // checkIn
                "2026-05-01", // checkOut
                totalAmount,
                "Pending", // Trạng thái để Admin có thể duyệt
                2
            );
            
            // 3. Lưu vào SQLite Database (Để Admin thấy)
            DatabaseHelper dbHelper = DatabaseHelper.getInstance(this);
            dbHelper.addBooking(userId, booking);

            // 4. (Tùy chọn) Vẫn lưu vào SharedPreferences cho người dùng xem nhanh
            com.example.baitaplon.utils.BookingManager.getInstance(this).addBooking(booking);

            showToast("Thanh toán thành công! Đang chờ Admin xác nhận.");
            
            Intent intent = new Intent(this, MainActivity.class);
            intent.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_NEW_TASK);
            startActivity(intent);
            finish();
        });
    }
}
