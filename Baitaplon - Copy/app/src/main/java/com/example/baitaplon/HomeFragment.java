package com.example.baitaplon;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.example.baitaplon.adapters.ActivityOfferAdapter;
import com.example.baitaplon.adapters.FlightAdapter;
import com.example.baitaplon.adapters.HotelAdapter;
import com.example.baitaplon.adapters.TrainAdapter;
import com.example.baitaplon.api.MockApiService;
import com.example.baitaplon.models.Activity;
import com.example.baitaplon.models.Flight;
import com.example.baitaplon.models.Hotel;
import com.example.baitaplon.models.Train;
import com.example.baitaplon.database.DatabaseHelper;
import java.util.ArrayList;
import java.util.List;

public class HomeFragment extends Fragment {

    private RecyclerView hotelsRecyclerView;
    private HotelAdapter hotelAdapter;
    private ActivityOfferAdapter activityAdapter;
    private FlightAdapter flightAdapter;
    private TrainAdapter trainAdapter;
    private DatabaseHelper dbHelper;
    
    private List<Hotel> hotelList = new ArrayList<>();
    private List<Activity> activityList = new ArrayList<>();
    private List<Flight> flightList = new ArrayList<>();
    private List<Train> trainList = new ArrayList<>();

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_home, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        hotelsRecyclerView = view.findViewById(R.id.hotels_recycler_view);

        setupRecyclerViews();
        setupClicks(view);
        setupRecommendationChips(view);
        loadData();
    }

    private void setupRecyclerViews() {
        hotelsRecyclerView.setLayoutManager(new LinearLayoutManager(getContext(), LinearLayoutManager.HORIZONTAL, false));
        hotelsRecyclerView.setNestedScrollingEnabled(false);
        
        // Hotel Adapter
        hotelAdapter = new HotelAdapter();
        hotelAdapter.setOnHotelClickListener(hotel ->
                startActivity(HotelDetailActivity.createIntent(requireContext(), hotel))
        );
        
        // Activity Adapter
        activityAdapter = new ActivityOfferAdapter();
        activityAdapter.setOnActivityClickListener(activity -> {
            startActivity(ActivityDetailActivity.createIntent(requireContext(), activity));
        });

        // Flight Adapter
        flightAdapter = new FlightAdapter();
        flightAdapter.setOnFlightClickListener(flight ->
                startActivity(FlightDetailActivity.createIntent(requireContext(), flight))
        );

        // Train Adapter
        trainAdapter = new TrainAdapter(new ArrayList<>(), new TrainAdapter.OnTrainClickListener() {
            @Override
            public void onTrainClick(Train train) {
                showToast("Xem chi tiết tàu: " + train.getName());
            }

            @Override
            public void onBookClick(Train train) {
                showToast("Đặt vé tàu: " + train.getName());
            }
        });

        hotelsRecyclerView.setAdapter(hotelAdapter);
    }

    private void loadData() {
        dbHelper = DatabaseHelper.getInstance(requireContext());
        
        new Thread(() -> {
            hotelList = dbHelper.getAllHotels();
            activityList = dbHelper.getAllActivities();
            flightList = dbHelper.getAllFlights();
            trainList = dbHelper.getAllTrains();
            
            if (isAdded()) {
                requireActivity().runOnUiThread(() -> {
                    hotelAdapter.setHotels(hotelList);
                    // Initial display: Hotels
                    hotelsRecyclerView.setAdapter(hotelAdapter);
                });
            }
        }).start();
    }

    private void setupClicks(View root) {
        root.findViewById(R.id.searchBarContainer).setOnClickListener(v -> openGeneralSearch());
        root.findViewById(R.id.serviceTrains).setOnClickListener(v -> openTrainSearch());
        root.findViewById(R.id.serviceFlights).setOnClickListener(v -> openFlightSearch());
        root.findViewById(R.id.serviceHotels).setOnClickListener(v -> openHotelSearch());
        root.findViewById(R.id.serviceActivities).setOnClickListener(v -> openActivityExplore());

        int[] toastIds = {
                R.id.promoAction

        };

        for (int id : toastIds) {
            View clickable = root.findViewById(id);
            if (clickable != null) {
                clickable.setOnClickListener(v -> showToast("Tính năng này sẽ được bổ sung tiếp"));
            }
        }
    }

    private void openGeneralSearch() {
        startActivity(new Intent(requireContext(), ActivitySearchActivity.class));
    }

    private void setupRecommendationChips(View root) {
        TextView chipHotels = root.findViewById(R.id.chipRecommendedHotels);
        TextView chipActivities = root.findViewById(R.id.chipRecommendedActivities);
        TextView chipTrain = root.findViewById(R.id.chipRecommendedTrain);
        TextView chipFlight = root.findViewById(R.id.chipRecommendedFlight);
        TextView[] chips = {chipHotels, chipActivities, chipTrain, chipFlight};

        for (TextView chip : chips) {
            if (chip != null) {
                chip.setOnClickListener(v -> selectChip((TextView) v, chips));
            }
        }
    }

    private void selectChip(TextView selectedChip, TextView[] chips) {
        for (TextView chip : chips) {
            boolean isSelected = chip == selectedChip;
            chip.setBackgroundResource(isSelected ? R.drawable.bg_chip_selected : R.drawable.bg_chip_unselected);
            chip.setTextColor(ContextCompat.getColor(requireContext(), isSelected ? R.color.white : R.color.traveloka_blue_dark));
        }
        
        int chipId = selectedChip.getId();
        if (chipId == R.id.chipRecommendedHotels) {
            hotelsRecyclerView.setLayoutManager(new LinearLayoutManager(getContext(), LinearLayoutManager.HORIZONTAL, false));
            hotelAdapter.setHotels(hotelList);
            hotelsRecyclerView.setAdapter(hotelAdapter);
        } else if (chipId == R.id.chipRecommendedActivities) {
            hotelsRecyclerView.setLayoutManager(new LinearLayoutManager(getContext(), LinearLayoutManager.VERTICAL, false));
            activityAdapter.setActivities(activityList);
            hotelsRecyclerView.setAdapter(activityAdapter);
        } else if (chipId == R.id.chipRecommendedTrain) {
            hotelsRecyclerView.setLayoutManager(new LinearLayoutManager(getContext(), LinearLayoutManager.HORIZONTAL, false));
            trainAdapter.setTrains(trainList);
            hotelsRecyclerView.setAdapter(trainAdapter);
        } else if (chipId == R.id.chipRecommendedFlight) {
            hotelsRecyclerView.setLayoutManager(new LinearLayoutManager(getContext(), LinearLayoutManager.VERTICAL, false));
            flightAdapter.setFlights(flightList);
            hotelsRecyclerView.setAdapter(flightAdapter);
        }
    }

    private void showToast(String message) {
        Toast.makeText(requireContext(), message, Toast.LENGTH_SHORT).show();
    }

    private void openFlightSearch() {
        startActivity(new Intent(requireContext(), FlightSearchActivity.class));
    }

    private void openTrainSearch() {
        startActivity(new Intent(requireContext(), TrainSearchActivity.class));
    }

    private void openHotelSearch() {
        startActivity(new Intent(requireContext(), HotelSearchActivity.class));
    }

    private void openActivityExplore() {
        startActivity(new Intent(requireContext(), ActivityExploreActivity.class));
    }
}
