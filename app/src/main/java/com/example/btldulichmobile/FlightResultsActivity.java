package com.example.btldulichmobile;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.example.btldulichmobile.adapters.FlightResultAdapter;
import com.example.btldulichmobile.api.MockApiService;
import com.example.btldulichmobile.models.Flight;
import java.util.ArrayList;
import java.util.List;

public class FlightResultsActivity extends BaseEdgeToEdgeActivity {

    private static final String EXTRA_ROUTE_TITLE = "extra_route_title";
    private static final String EXTRA_ROUTE_SUBTITLE = "extra_route_subtitle";
    private static final String EXTRA_FROM_CITY = "extra_from_city";
    private static final String EXTRA_TO_CITY = "extra_to_city";

    public static Intent createIntent(
            Context context,
            String routeTitle,
            String routeSubtitle,
            String fromCity,
            String toCity
    ) {
        Intent intent = new Intent(context, FlightResultsActivity.class);
        intent.putExtra(EXTRA_ROUTE_TITLE, routeTitle);
        intent.putExtra(EXTRA_ROUTE_SUBTITLE, routeSubtitle);
        intent.putExtra(EXTRA_FROM_CITY, fromCity);
        intent.putExtra(EXTRA_TO_CITY, toCity);
        return intent;
    }

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        initScreen(R.layout.activity_flight_results, R.id.flightResultsRoot);
        setupBackButton(R.id.flightResultsBack);

        setupHeader();
        setupQuickDateChips();
        setupFilterChips();
        setupRecyclerView();

        bindToast(R.id.flightResultsCalendarAction, "Chọn ngày bay");
        bindToast(R.id.flightResultsSortAction, "Mở bộ lọc sắp xếp");
    }

    private void setupHeader() {
        TextView titleTextView = findViewById(R.id.flightResultsTitle);
        TextView subtitleTextView = findViewById(R.id.flightResultsSubtitle);
        String title = getIntent().getStringExtra(EXTRA_ROUTE_TITLE);
        String subtitle = getIntent().getStringExtra(EXTRA_ROUTE_SUBTITLE);

        titleTextView.setText(title != null ? title : "Hà Nội (HAN) → TP HCM (SGN)");
        subtitleTextView.setText(subtitle != null ? subtitle : "Th 5, 24 thg 9 · 1 khách · Economy");
    }

    private void setupQuickDateChips() {
        TextView chipOne = findViewById(R.id.flightDateChipOne);
        TextView chipTwo = findViewById(R.id.flightDateChipTwo);
        TextView chipThree = findViewById(R.id.flightDateChipThree);
        TextView[] chips = {chipOne, chipTwo, chipThree};

        for (TextView chip : chips) {
            chip.setOnClickListener(v -> selectChip((TextView) v, chips));
        }
    }

    private void setupFilterChips() {
        TextView baggageChip = findViewById(R.id.flightFilterBaggage);
        TextView dealChip = findViewById(R.id.flightFilterFestival);
        TextView voucherChip = findViewById(R.id.flightFilterVoucher);
        TextView[] chips = {baggageChip, dealChip, voucherChip};

        for (TextView chip : chips) {
            chip.setOnClickListener(v -> selectChip((TextView) v, chips));
        }
    }

    private void setupRecyclerView() {
        RecyclerView recyclerView = findViewById(R.id.flightResultsRecyclerView);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        FlightResultAdapter adapter = new FlightResultAdapter();
        adapter.setFlights(buildDisplayFlights());
        adapter.setOnFlightClickListener(flight ->
                showToast("Đã chọn chuyến " + flight.getDepartureTime() + " - " + flight.getArrivalTime())
        );
        recyclerView.setAdapter(adapter);
    }

    private List<Flight> buildDisplayFlights() {
        List<Flight> baseFlights = new MockApiService().getFlights();
        List<Flight> displayFlights = new ArrayList<>();
        String fromCity = getIntent().getStringExtra(EXTRA_FROM_CITY);
        String toCity = getIntent().getStringExtra(EXTRA_TO_CITY);

        if (fromCity == null) {
            fromCity = "Hà Nội";
        }
        if (toCity == null) {
            toCity = "TP HCM";
        }

        for (Flight flight : baseFlights) {
            displayFlights.add(new Flight(
                    flight.getId(),
                    flight.getAirlineName(),
                    fromCity,
                    toCity,
                    flight.getDepartureTime(),
                    flight.getArrivalTime(),
                    flight.getDuration(),
                    flight.getOriginalPrice(),
                    flight.getPrice(),
                    flight.getDiscount(),
                    flight.getDepartureDate(),
                    flight.getStops()
            ));
        }
        return displayFlights;
    }
}
