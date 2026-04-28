package com.example.baitaplon;

import android.os.Bundle;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.example.baitaplon.adapters.HotelResultAdapter;
import com.example.baitaplon.database.DatabaseHelper;
import com.example.baitaplon.api.MockApiService;
import com.example.baitaplon.models.Hotel;
import java.util.ArrayList;
import java.util.List;

public class HotelResultsActivity extends BaseEdgeToEdgeActivity {

    private DatabaseHelper dbHelper;

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        initScreen(R.layout.activity_hotel_results, R.id.hotelResultsRoot);
        setupBackButton(R.id.hotelResultsBack);

        dbHelper = DatabaseHelper.getInstance(this);
        RecyclerView recyclerView = findViewById(R.id.hotelResultsRecyclerView);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        
        String destination = getIntent().getStringExtra("destination");
        String nights = getIntent().getStringExtra("nights");
        
        android.widget.TextView titleTv = findViewById(R.id.hotelResultsTitle);
        android.widget.TextView subtitleTv = findViewById(R.id.hotelResultsSubtitle);
        
        if (destination != null) {
            titleTv.setText(destination);
        }
        if (nights != null) {
            subtitleTv.setText(nights);
        }

        // Perform DB operations on background thread
        new Thread(() -> {
            List<Hotel> allHotels = dbHelper.getAllHotels();
            // Fallback to mock if DB is empty or merge them
            if (allHotels.isEmpty()) {
                allHotels = MockApiService.getMockHotels();
                // Optionally insert mock data into DB for consistency
                for (Hotel h : allHotels) {
                    dbHelper.insertHotel(h);
                }
            }

            List<Hotel> filteredHotels = new ArrayList<>();
            
            if (destination != null && !destination.isEmpty()) {
                String searchLocation = destination.toLowerCase();
                for (Hotel hotel : allHotels) {
                    if (hotel.getLocation() != null && hotel.getLocation().toLowerCase().contains(searchLocation)) {
                        filteredHotels.add(hotel);
                    } else if (hotel.getAddress() != null && hotel.getAddress().toLowerCase().contains(searchLocation)) {
                        filteredHotels.add(hotel);
                    }
                }
            } else {
                filteredHotels = allHotels;
            }

            final List<Hotel> resultHotels = filteredHotels;
            runOnUiThread(() -> {
                HotelResultAdapter adapter = new HotelResultAdapter();
                adapter.setHotels(resultHotels);
                recyclerView.setAdapter(adapter);
            });
        }).start();
    }
}
