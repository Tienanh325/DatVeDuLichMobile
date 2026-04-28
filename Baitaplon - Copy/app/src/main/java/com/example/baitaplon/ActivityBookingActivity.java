package com.example.baitaplon;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.Nullable;
import com.example.baitaplon.utils.TravelFormatUtils;

public class ActivityBookingActivity extends BaseEdgeToEdgeActivity {

    private String activityName;
    private boolean primarySelected;
    private boolean secondarySelected;
    private double primaryPrice;
    private double secondaryPrice;
    private double totalAmount;

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_activity_booking);
        setupBackButton(R.id.toolbarActivityBooking);

        activityName = getIntent().getStringExtra("activity_name");
        primarySelected = getIntent().getBooleanExtra("primary_selected", false);
        secondarySelected = getIntent().getBooleanExtra("secondary_selected", false);
        primaryPrice = getIntent().getDoubleExtra("primary_price", 0);
        secondaryPrice = getIntent().getDoubleExtra("secondary_price", 0);

        ((TextView) findViewById(R.id.tvActivityBookingName)).setText(activityName);

        setupDetails();
        
        findViewById(R.id.btnContinueActivityBooking).setOnClickListener(v -> {
            Intent intent = new Intent(this, ActivityQrPaymentActivity.class);
            intent.putExtra("activity_name", activityName);
            intent.putExtra("total_amount", totalAmount);
            startActivity(intent);
        });
    }

    private void setupDetails() {
        LinearLayout ticketContainer = findViewById(R.id.containerSelectedTickets);
        LinearLayout priceContainer = findViewById(R.id.containerPriceDetails);
        ticketContainer.removeAllViews();
        priceContainer.removeAllViews();
        totalAmount = 0;

        if (primarySelected) {
            String label = "[COMBO] Vé Cáp Treo Khứ Hồi Tuyến Chùa Hang + Vân Sơn";
            addTicketLine(ticketContainer, label);
            addPriceLine(priceContainer, label, primaryPrice);
            totalAmount += primaryPrice;
        }

        if (secondarySelected) {
            String label = "Combo Dịch Vụ Ăn Uống + Vé Cáp Treo";
            addTicketLine(ticketContainer, label);
            addPriceLine(priceContainer, label, secondaryPrice);
            totalAmount += secondaryPrice;
        }

        ((TextView) findViewById(R.id.tvActivityTotalAmount)).setText(com.example.baitaplon.utils.TravelFormatUtils.formatCurrency(totalAmount));
    }

    private void addTicketLine(LinearLayout container, String text) {
        TextView tv = new TextView(this);
        tv.setText(String.format("• %s", text));
        tv.setTextColor(androidx.core.content.ContextCompat.getColor(this, R.color.traveloka_text));
        tv.setTextSize(14);
        tv.setPadding(0, 4, 0, 4);
        container.addView(tv);
    }

    private void addPriceLine(LinearLayout container, String label, double price) {
        LinearLayout row = new LinearLayout(this);
        row.setOrientation(LinearLayout.HORIZONTAL);
        LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT, 
                LinearLayout.LayoutParams.WRAP_CONTENT);
        row.setLayoutParams(params);
        row.setPadding(0, 8, 0, 8);

        TextView labelTv = new TextView(this);
        labelTv.setText(label);
        LinearLayout.LayoutParams labelParams = new LinearLayout.LayoutParams(0, LinearLayout.LayoutParams.WRAP_CONTENT, 1f);
        labelTv.setLayoutParams(labelParams);
        labelTv.setTextColor(androidx.core.content.ContextCompat.getColor(this, R.color.traveloka_text_secondary));
        labelTv.setTextSize(14);

        TextView priceTv = new TextView(this);
        priceTv.setText(com.example.baitaplon.utils.TravelFormatUtils.formatCurrency(price));
        priceTv.setTextColor(androidx.core.content.ContextCompat.getColor(this, R.color.traveloka_text));
        priceTv.setTextSize(14);
        priceTv.setTypeface(null, android.graphics.Typeface.BOLD);

        row.addView(labelTv);
        row.addView(priceTv);
        container.addView(row);
    }
}
