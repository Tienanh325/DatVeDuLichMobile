package com.example.btldulichmobile;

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
import com.example.btldulichmobile.adapters.DealAdapter;
import com.example.btldulichmobile.adapters.HotelAdapter;
import com.example.btldulichmobile.api.MockApiService;
import com.example.btldulichmobile.models.Deal;
import com.example.btldulichmobile.models.Hotel;
import java.util.List;

public class HomeFragment extends Fragment {

    private RecyclerView dealsRecyclerView;
    private RecyclerView hotelsRecyclerView;
    private DealAdapter dealAdapter;
    private HotelAdapter hotelAdapter;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_home, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        dealsRecyclerView = view.findViewById(R.id.deals_recycler_view);
        hotelsRecyclerView = view.findViewById(R.id.hotels_recycler_view);

        setupRecyclerViews();
        setupClicks(view);
        setupPromoChips(view);
        setupRecommendationChips(view);
        loadData();
    }

    private void setupRecyclerViews() {
        dealsRecyclerView.setLayoutManager(new LinearLayoutManager(getContext(), LinearLayoutManager.HORIZONTAL, false));
        dealsRecyclerView.setNestedScrollingEnabled(false);
        dealAdapter = new DealAdapter();
        dealsRecyclerView.setAdapter(dealAdapter);

        hotelsRecyclerView.setLayoutManager(new LinearLayoutManager(getContext(), LinearLayoutManager.HORIZONTAL, false));
        hotelsRecyclerView.setNestedScrollingEnabled(false);
        hotelAdapter = new HotelAdapter();
        hotelAdapter.setOnHotelClickListener(hotel ->
                startActivity(HotelDetailActivity.createIntent(requireContext(), hotel))
        );
        hotelsRecyclerView.setAdapter(hotelAdapter);
    }

    private void loadData() {
        MockApiService apiService = new MockApiService();
        List<Deal> deals = apiService.getDeals();
        List<Hotel> hotels = apiService.getHotels();
        dealAdapter.setDeals(deals);
        hotelAdapter.setHotels(hotels);
    }

    private void setupClicks(View root) {
        root.findViewById(R.id.searchBarContainer).setOnClickListener(v -> openHotelSearch());
        root.findViewById(R.id.serviceFlights).setOnClickListener(v -> openFlightSearch());
        root.findViewById(R.id.serviceHotels).setOnClickListener(v -> openHotelSearch());
        root.findViewById(R.id.serviceActivities).setOnClickListener(v -> openActivityExplore());
        root.findViewById(R.id.viewMoreDealsButton).setOnClickListener(v -> openFlightSearch());
        root.findViewById(R.id.viewMoreRecommendedButton).setOnClickListener(v -> openHotelSearch());

        int[] toastIds = {
                R.id.promoAction,
                R.id.chatAction,
                R.id.serviceFestival,
                R.id.serviceBus,
                R.id.serviceCruise,
                R.id.serviceCombo,
                R.id.serviceAirport,
                R.id.limitedDealsMore
        };

        for (int id : toastIds) {
            View clickable = root.findViewById(id);
            clickable.setOnClickListener(v -> showToast("Tính năng này sẽ được bổ sung tiếp"));
        }
    }

    private void setupPromoChips(View root) {
        TextView chipFlashSale = root.findViewById(R.id.chipFlashSale);
        TextView chipFlights = root.findViewById(R.id.chipFlights);
        TextView chipHotels = root.findViewById(R.id.chipHotels);
        TextView chipActivities = root.findViewById(R.id.chipActivities);
        TextView[] chips = {chipFlashSale, chipFlights, chipHotels, chipActivities};

        for (TextView chip : chips) {
            chip.setOnClickListener(v -> selectChip((TextView) v, chips));
        }
    }

    private void setupRecommendationChips(View root) {
        TextView chipHotels = root.findViewById(R.id.chipRecommendedHotels);
        TextView chipActivities = root.findViewById(R.id.chipRecommendedActivities);
        TextView chipAll = root.findViewById(R.id.chipRecommendedAll);
        TextView[] chips = {chipHotels, chipActivities, chipAll};

        for (TextView chip : chips) {
            chip.setOnClickListener(v -> selectChip((TextView) v, chips));
        }
    }

    private void selectChip(TextView selectedChip, TextView[] chips) {
        for (TextView chip : chips) {
            boolean isSelected = chip == selectedChip;
            chip.setBackgroundResource(isSelected ? R.drawable.bg_chip_selected : R.drawable.bg_chip_unselected);
            chip.setTextColor(ContextCompat.getColor(requireContext(), isSelected ? R.color.white : R.color.traveloka_blue_dark));
        }
        showToast("Đã chọn: " + selectedChip.getText());
    }

    private void showToast(String message) {
        Toast.makeText(requireContext(), message, Toast.LENGTH_SHORT).show();
    }

    private void openFlightSearch() {
        startActivity(new Intent(requireContext(), FlightSearchActivity.class));
    }

    private void openHotelSearch() {
        startActivity(new Intent(requireContext(), HotelSearchActivity.class));
    }

    private void openActivityExplore() {
        startActivity(new Intent(requireContext(), ActivityExploreActivity.class));
    }
}
