package com.example.baitaplon;

import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.PagerSnapHelper;
import androidx.recyclerview.widget.RecyclerView;
import com.example.baitaplon.adapters.HotelAdapter;
import com.example.baitaplon.api.MockApiService;
import com.example.baitaplon.models.Hotel;
import com.google.android.gms.maps.CameraUpdateFactory;
import com.google.android.gms.maps.GoogleMap;
import com.google.android.gms.maps.OnMapReadyCallback;
import com.google.android.gms.maps.SupportMapFragment;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.MarkerOptions;
import java.util.List;

public class HotelMapActivity extends BaseEdgeToEdgeActivity implements OnMapReadyCallback {

    private GoogleMap mMap;
    private List<Hotel> hotels;
    private RecyclerView recyclerView;
    private HotelAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        initScreen(R.layout.activity_hotel_map, R.id.map);

        hotels = new MockApiService().getHotels();
        
        SupportMapFragment mapFragment = (SupportMapFragment) getSupportFragmentManager()
                .findFragmentById(R.id.map);
        if (mapFragment != null) {
            mapFragment.getMapAsync(this);
        }

        setupRecyclerView();
        findViewById(R.id.mapBack).setOnClickListener(v -> finish());
    }

    private void setupRecyclerView() {
        recyclerView = findViewById(R.id.mapHotelRecyclerView);
        recyclerView.setLayoutManager(new LinearLayoutManager(this, LinearLayoutManager.HORIZONTAL, false));
        
        adapter = new HotelAdapter();
        adapter.setHotels(hotels);
        adapter.setOnHotelClickListener(hotel -> {
            mMap.animateCamera(CameraUpdateFactory.newLatLngZoom(
                    new LatLng(hotel.getLatitude(), hotel.getLongitude()), 15));
        });
        recyclerView.setAdapter(adapter);

        PagerSnapHelper snapHelper = new PagerSnapHelper();
        snapHelper.attachToRecyclerView(recyclerView);

        recyclerView.addOnScrollListener(new RecyclerView.OnScrollListener() {
            @Override
            public void onScrollStateChanged(@NonNull RecyclerView recyclerView, int newState) {
                super.onScrollStateChanged(recyclerView, newState);
                if (newState == RecyclerView.SCROLL_STATE_IDLE) {
                    LinearLayoutManager layoutManager = (LinearLayoutManager) recyclerView.getLayoutManager();
                    if (layoutManager != null) {
                        int position = layoutManager.findFirstVisibleItemPosition();
                        if (position != RecyclerView.NO_POSITION) {
                            Hotel hotel = hotels.get(position);
                            mMap.animateCamera(CameraUpdateFactory.newLatLngZoom(
                                    new LatLng(hotel.getLatitude(), hotel.getLongitude()), 15));
                        }
                    }
                }
            }
        });
    }

    @Override
    public void onMapReady(GoogleMap googleMap) {
        mMap = googleMap;

        // Đà Nẵng coordinates
        LatLng daNang = new LatLng(16.0544, 108.2022);
        
        for (Hotel hotel : hotels) {
            LatLng pos = new LatLng(hotel.getLatitude(), hotel.getLongitude());
            mMap.addMarker(new MarkerOptions().position(pos).title(hotel.getName()));
        }

        mMap.moveCamera(CameraUpdateFactory.newLatLngZoom(daNang, 13));
    }
}
