package com.example.baitaplon;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.widget.TextView;
import androidx.annotation.Nullable;
import com.example.baitaplon.models.Flight;
import com.example.baitaplon.utils.TravelFormatUtils;

public class FlightDetailActivity extends BaseEdgeToEdgeActivity {

    private static final String EXTRA_FLIGHT_ID = "extra_flight_id";
    private static final String EXTRA_AIRLINE = "extra_airline";
    private static final String EXTRA_DEP_TIME = "extra_dep_time";
    private static final String EXTRA_ARR_TIME = "extra_arr_time";
    private static final String EXTRA_DEP_CITY = "extra_dep_city";
    private static final String EXTRA_ARR_CITY = "extra_arr_city";
    private static final String EXTRA_PRICE = "extra_price";

    public static Intent createIntent(Context context, Flight flight) {
        Intent intent = new Intent(context, FlightDetailActivity.class);
        intent.putExtra(EXTRA_FLIGHT_ID, flight.getId());
        intent.putExtra(EXTRA_AIRLINE, flight.getAirlineName());
        intent.putExtra(EXTRA_DEP_TIME, flight.getDepartureTime());
        intent.putExtra(EXTRA_ARR_TIME, flight.getArrivalTime());
        intent.putExtra(EXTRA_DEP_CITY, flight.getDepartureCity());
        intent.putExtra(EXTRA_ARR_CITY, flight.getArrivalCity());
        intent.putExtra(EXTRA_PRICE, flight.getPrice());
        return intent;
    }

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        initScreen(R.layout.activity_flight_detail, R.id.flightDetailRoot);
        setupBackButton(R.id.flightDetailBack);

        bindData();
        
        findViewById(R.id.btnBookNow).setOnClickListener(v -> {
            Intent intent = new Intent(this, FlightPassengerInfoActivity.class);
            // Pass necessary data
            intent.putExtra("price", getIntent().getDoubleExtra(EXTRA_PRICE, 0));
            intent.putExtra("route", getIntent().getStringExtra(EXTRA_DEP_CITY) + " → " + getIntent().getStringExtra(EXTRA_ARR_CITY));
            intent.putExtra("passenger_count", getIntent().getIntExtra("passenger_count", 1));
            startActivity(intent);
        });

    }

    private void bindData() {
        String airline = getIntent().getStringExtra(EXTRA_AIRLINE);
        String depTime = getIntent().getStringExtra(EXTRA_DEP_TIME);
        String arrTime = getIntent().getStringExtra(EXTRA_ARR_TIME);
        String depCity = getIntent().getStringExtra(EXTRA_DEP_CITY);
        String arrCity = getIntent().getStringExtra(EXTRA_ARR_CITY);
        double price = getIntent().getDoubleExtra(EXTRA_PRICE, 0);

        ((TextView) findViewById(R.id.tvAirlineName)).setText(airline);
        ((TextView) findViewById(R.id.tvFlightNumberInfo)).setText("Flight " + (getIntent().getStringExtra(EXTRA_FLIGHT_ID) != null ? getIntent().getStringExtra(EXTRA_FLIGHT_ID).toUpperCase() : "VN-124") + " • Economy");
        
        ((TextView) findViewById(R.id.tvDepTime)).setText(depTime);
        ((TextView) findViewById(R.id.tvDepCity)).setText(depCity);
        ((TextView) findViewById(R.id.tvDepAirport)).setText(getAirportFullName(depCity));

        ((TextView) findViewById(R.id.tvArrTime)).setText(arrTime);
        ((TextView) findViewById(R.id.tvArrCity)).setText(arrCity);
        ((TextView) findViewById(R.id.tvArrAirport)).setText(getAirportFullName(arrCity));

        ((TextView) findViewById(R.id.tvTotalPrice)).setText(TravelFormatUtils.formatCurrency(price));
    }

    private String getAirportFullName(String city) {
        if (city == null) return "Unknown Airport";
        if (city.toLowerCase().contains("hà nội")) return "Noi Bai Int'l (HAN)";
        if (city.toLowerCase().contains("hồ chí minh") || city.toLowerCase().contains("sài gòn")) return "Tan Son Nhat Int'l (SGN)";
        if (city.toLowerCase().contains("đà nẵng")) return "Da Nang Int'l (DAD)";
        return city + " Airport";
    }
}
