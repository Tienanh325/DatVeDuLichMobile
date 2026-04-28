package com.example.baitaplon;

import android.content.Intent;
import android.os.Bundle;
import android.widget.TextView;
import androidx.annotation.Nullable;
import com.example.baitaplon.utils.TravelFormatUtils;

public class FlightCheckoutActivity extends BaseEdgeToEdgeActivity {

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        initScreen(R.layout.activity_flight_checkout, R.id.checkoutRoot);
        setupBackButton(R.id.checkoutBack);

        double basePrice = getIntent().getDoubleExtra("price", 0);
        String route = getIntent().getStringExtra("route");
        
        double tax = 240000;
        double addon = 120000;
        double total = basePrice + tax + addon;

        if (route != null) {
            ((TextView) findViewById(R.id.tvRouteTitle)).setText("Chuyến bay (" + route + ")");
        }
        ((TextView) findViewById(R.id.tvFlightPrice)).setText(TravelFormatUtils.formatCurrency(basePrice));
        ((TextView) findViewById(R.id.tvTaxPrice)).setText(TravelFormatUtils.formatCurrency(tax));
        ((TextView) findViewById(R.id.tvAddonPrice)).setText(TravelFormatUtils.formatCurrency(addon));
        ((TextView) findViewById(R.id.tvFinalPrice)).setText(TravelFormatUtils.formatCurrency(total));
        
        findViewById(R.id.btnPayNow).setOnClickListener(v -> {
            Intent intent = new Intent(FlightCheckoutActivity.this, FlightQrPaymentActivity.class);
            intent.putExtra("price_formatted", TravelFormatUtils.formatCurrency(total));
            intent.putExtra("price", total);
            intent.putExtra("route", route);
            startActivity(intent);
        });
    }
}
