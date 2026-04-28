package com.example.baitaplon;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.Toolbar;
import com.example.baitaplon.utils.TravelFormatUtils;

public class HotelBookingActivity extends BaseEdgeToEdgeActivity {

    private static final String EXTRA_HOTEL_NAME = "extra_hotel_name";
    private static final String EXTRA_PRICE = "extra_price";

    public static Intent createIntent(Context context, String hotelName, double price) {
        Intent intent = new Intent(context, HotelBookingActivity.class);
        intent.putExtra(EXTRA_HOTEL_NAME, hotelName);
        intent.putExtra(EXTRA_PRICE, price);
        return intent;
    }

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_hotel_booking);
        
        // Using findViewById directly since initScreen handles padding which might conflict 
        // with CoordinatorLayout and AppBarLayout if not careful.
        // Actually, let's use initScreen but be mindful.
        // initScreen(R.layout.activity_hotel_booking, R.id.bookingRoot); // bookingRoot doesn't exist in XML, I should add it or just use a generic ID if I added one.
        
        setupToolbar();
        setupBookingInfo();
        setupActions();
    }

    private void setupToolbar() {
        Toolbar toolbar = findViewById(R.id.toolbarBooking);
        setSupportActionBar(toolbar);
        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayShowTitleEnabled(false);
        }
        toolbar.setNavigationOnClickListener(v -> getOnBackPressedDispatcher().onBackPressed());
        
        String hotelName = getIntent().getStringExtra(EXTRA_HOTEL_NAME);
        if (hotelName != null) {
            toolbar.setTitle(hotelName);
        }
    }

    private void setupBookingInfo() {
        double price = getIntent().getDoubleExtra(EXTRA_PRICE, 0);
        long totalPrice = Math.round(price * 1.155d); // Roughly same as Detail
        
        TextView tvTotalAmount = findViewById(R.id.tvTotalBookingAmount);
        if (tvTotalAmount != null) {
            tvTotalAmount.setText(TravelFormatUtils.formatCurrency(totalPrice));
        }
    }

    private void setupActions() {
        findViewById(R.id.btnContinueBooking).setOnClickListener(v -> {
            String hotelName = getIntent().getStringExtra(EXTRA_HOTEL_NAME);
            double price = getIntent().getDoubleExtra(EXTRA_PRICE, 0);
            long totalPrice = Math.round(price * 1.155d);
            
            Intent intent = HotelQRPaymentActivity.createIntent(this);
            intent.putExtra("hotel_name", hotelName);
            intent.putExtra("total_price", (double) totalPrice);
            startActivity(intent);
        });
    }
}
