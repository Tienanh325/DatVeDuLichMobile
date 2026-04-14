package com.example.btldulichmobile;

import android.os.Bundle;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.example.btldulichmobile.adapters.DealAdapter;
import com.example.btldulichmobile.adapters.HotelAdapter;
import com.example.btldulichmobile.api.MockApiService;
import com.example.btldulichmobile.models.Hotel;
import java.util.List;

public class HotelSearchActivity extends BaseEdgeToEdgeActivity {

    private List<Hotel> hotels;
    private TextView allStayTab;
    private TextView foreignStayTab;
    private TextView screenTitle;
    private TextView destinationTextView;

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        initScreen(R.layout.activity_hotel_search, R.id.hotelSearchRoot);
        setupBackButton(R.id.hotelSearchBack);

        hotels = new MockApiService().getHotels();
        allStayTab = findViewById(R.id.hotelStayTabAll);
        foreignStayTab = findViewById(R.id.hotelStayTabForeign);
        screenTitle = findViewById(R.id.hotelSearchTitle);
        destinationTextView = findViewById(R.id.hotelDestinationField);

        setupStayTabs();
        setupHotelRecyclerView();
        setupDealRecyclerView();
        setupActions();
    }

    private void setupStayTabs() {
        allStayTab.setOnClickListener(v -> updateStayTab(false));
        foreignStayTab.setOnClickListener(v -> updateStayTab(true));
        updateStayTab(false);
    }

    private void updateStayTab(boolean foreignStay) {
        allStayTab.setBackgroundResource(foreignStay ? R.drawable.bg_chip_unselected : R.drawable.bg_chip_selected);
        foreignStayTab.setBackgroundResource(foreignStay ? R.drawable.bg_chip_selected : R.drawable.bg_chip_unselected);

        allStayTab.setTextColor(ContextCompat.getColor(this, foreignStay ? R.color.traveloka_blue_dark : R.color.white));
        foreignStayTab.setTextColor(ContextCompat.getColor(this, foreignStay ? R.color.white : R.color.traveloka_blue_dark));

        screenTitle.setText(foreignStay
                ? "Khám phá kỳ lưu trú ở nước ngoài"
                : "Khám phá kỳ lưu trú tiếp theo của bạn");
        destinationTextView.setText(foreignStay ? "Seoul, Busan, đảo Jeju..." : "Gần tôi");
    }

    private void setupHotelRecyclerView() {
        RecyclerView recyclerView = findViewById(R.id.hotelRecentRecyclerView);
        recyclerView.setLayoutManager(new LinearLayoutManager(this, LinearLayoutManager.HORIZONTAL, false));
        recyclerView.setNestedScrollingEnabled(false);

        HotelAdapter adapter = new HotelAdapter();
        adapter.setHotels(hotels);
        adapter.setOnHotelClickListener(hotel ->
                startActivity(HotelDetailActivity.createIntent(this, hotel))
        );
        recyclerView.setAdapter(adapter);
    }

    private void setupDealRecyclerView() {
        RecyclerView recyclerView = findViewById(R.id.hotelDealRecyclerView);
        recyclerView.setLayoutManager(new LinearLayoutManager(this, LinearLayoutManager.HORIZONTAL, false));
        recyclerView.setNestedScrollingEnabled(false);

        DealAdapter adapter = new DealAdapter();
        adapter.setDeals(new MockApiService().getDeals());
        recyclerView.setAdapter(adapter);
    }

    private void setupActions() {
        bindToast(R.id.hotelSearchPromoAction, "Mở khuyến mãi khách sạn");
        bindToast(R.id.hotelSearchMoreAction, "Mở thêm tùy chọn");
        bindToast(R.id.hotelDestinationRow, "Chọn điểm đến");
        bindToast(R.id.hotelDateRow, "Chọn thời gian lưu trú");
        bindToast(R.id.hotelGuestRow, "Chọn số phòng và khách");
        bindToast(R.id.hotelMapButton, "Mở bản đồ khách sạn");
        bindToast(R.id.hotelAllDealButton, "Xem tất cả ưu đãi khách sạn");

        findViewById(R.id.hotelSearchButton).setOnClickListener(v ->
                startActivity(HotelDetailActivity.createIntent(this, hotels.get(0)))
        );
    }
}
