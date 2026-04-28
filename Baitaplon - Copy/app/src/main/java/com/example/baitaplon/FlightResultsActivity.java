package com.example.baitaplon;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.example.baitaplon.adapters.FlightResultAdapter;
import com.example.baitaplon.database.DatabaseHelper;
import com.example.baitaplon.api.MockApiService;
import com.example.baitaplon.models.Flight;
import java.util.ArrayList;
import java.util.List;

public class FlightResultsActivity extends BaseEdgeToEdgeActivity {

    private DatabaseHelper dbHelper;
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

        dbHelper = DatabaseHelper.getInstance(this);
        setupHeader();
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
    private void setupRecyclerView() {
        RecyclerView recyclerView = findViewById(R.id.flightResultsRecyclerView);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        FlightResultAdapter adapter = new FlightResultAdapter();
        recyclerView.setAdapter(adapter);

        new Thread(() -> {
            List<Flight> flights = buildDisplayFlights();
            runOnUiThread(() -> {
                adapter.setFlights(flights);
                adapter.setOnFlightClickListener(flight -> {
                    Intent intent = FlightDetailActivity.createIntent(this, flight);
                    intent.putExtra("passenger_count", getIntent().getIntExtra("passenger_count", 1));
                    startActivity(intent);
                });
                adapter.notifyDataSetChanged();
            });
        }).start();
    }

    private List<Flight> buildDisplayFlights() {
        List<Flight> baseFlights = dbHelper.getAllFlights();
        
        if (baseFlights.isEmpty()) {
            baseFlights = new MockApiService().getFlights();
            for (Flight f : baseFlights) {
                dbHelper.insertFlight(f);
            }
        }
        
        List<Flight> displayFlights = new ArrayList<>();
        String fromCity = getIntent().getStringExtra(EXTRA_FROM_CITY);
        String toCity = getIntent().getStringExtra(EXTRA_TO_CITY);

        // Chuẩn hóa tên thành phố để so sánh
        String searchFrom = fromCity != null ? fromCity.toLowerCase().split("\\(")[0].trim() : "";
        String searchTo = toCity != null ? toCity.toLowerCase().split("\\(")[0].trim() : "";

        for (Flight flight : baseFlights) {
            boolean matchesFrom = searchFrom.isEmpty() || flight.getDepartureCity().toLowerCase().contains(searchFrom);
            boolean matchesTo = searchTo.isEmpty() || flight.getArrivalCity().toLowerCase().contains(searchTo);
            
            if (matchesFrom && matchesTo) {
                displayFlights.add(flight);
            }
        }

        // Nếu không tìm thấy kết quả phù hợp và không có bộ lọc thành phố, hiển thị tất cả
        if (displayFlights.isEmpty() && searchFrom.isEmpty() && searchTo.isEmpty()) {
            displayFlights.addAll(baseFlights);
        }

        return displayFlights;
    }
}

