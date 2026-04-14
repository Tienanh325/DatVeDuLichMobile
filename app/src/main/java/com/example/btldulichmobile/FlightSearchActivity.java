package com.example.btldulichmobile;

import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.example.btldulichmobile.adapters.DealAdapter;
import com.example.btldulichmobile.api.MockApiService;

public class FlightSearchActivity extends BaseEdgeToEdgeActivity {

    private TextView[] modeLabels;
    private View[] modeIndicators;
    private View singleTripContainer;
    private View multiCityContainer;

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        initScreen(R.layout.activity_flight_search, R.id.flightSearchRoot);
        setupBackButton(R.id.flightSearchBack);

        setupModeTabs();
        setupPromoRecyclerView();
        setupDestinationChips();
        setupActions();
    }

    private void setupModeTabs() {
        TextView singleLabel = findViewById(R.id.flightModeSingleLabel);
        TextView multiLabel = findViewById(R.id.flightModeMultiLabel);
        View singleIndicator = findViewById(R.id.flightModeSingleIndicator);
        View multiIndicator = findViewById(R.id.flightModeMultiIndicator);

        modeLabels = new TextView[]{singleLabel, multiLabel};
        modeIndicators = new View[]{singleIndicator, multiIndicator};
        singleTripContainer = findViewById(R.id.flightSingleTripContainer);
        multiCityContainer = findViewById(R.id.flightMultiCityContainer);

        findViewById(R.id.flightModeSingleTab).setOnClickListener(v -> switchMode(false));
        findViewById(R.id.flightModeMultiTab).setOnClickListener(v -> switchMode(true));
        switchMode(false);
    }

    private void switchMode(boolean multiCity) {
        selectUnderlineTab(multiCity ? 1 : 0, modeLabels, modeIndicators);
        singleTripContainer.setVisibility(multiCity ? View.GONE : View.VISIBLE);
        multiCityContainer.setVisibility(multiCity ? View.VISIBLE : View.GONE);
    }

    private void setupPromoRecyclerView() {
        RecyclerView recyclerView = findViewById(R.id.flightPromoRecyclerView);
        recyclerView.setLayoutManager(new LinearLayoutManager(this, LinearLayoutManager.HORIZONTAL, false));
        recyclerView.setNestedScrollingEnabled(false);

        DealAdapter adapter = new DealAdapter();
        adapter.setDeals(new MockApiService().getDeals());
        recyclerView.setAdapter(adapter);
    }

    private void setupDestinationChips() {
        TextView chipChina = findViewById(R.id.flightRegionChina);
        TextView chipKorea = findViewById(R.id.flightRegionKorea);
        TextView chipJapan = findViewById(R.id.flightRegionJapan);
        TextView chipIndonesia = findViewById(R.id.flightRegionIndonesia);
        TextView[] chips = {chipChina, chipKorea, chipJapan, chipIndonesia};

        for (TextView chip : chips) {
            chip.setOnClickListener(v -> selectChip((TextView) v, chips));
        }
    }

    private void setupActions() {
        bindToast(R.id.flightSearchBell, "Mở thông báo chuyến bay");
        bindToast(R.id.flightBannerAction, "Xem chi tiết chương trình ưu đãi");
        bindToast(R.id.flightSwapAction, "Đổi chiều bay");
        bindToast(R.id.flightFieldFrom, "Chọn nơi khởi hành");
        bindToast(R.id.flightFieldTo, "Chọn nơi đến");
        bindToast(R.id.flightFieldDate, "Chọn ngày đi");
        bindToast(R.id.flightFieldReturnDate, "Chọn ngày về");
        bindToast(R.id.flightFieldPassengers, "Chọn số lượng hành khách");
        bindToast(R.id.flightFieldClass, "Chọn hạng ghế");
        bindToast(R.id.flightMultiTripOne, "Chỉnh sửa chuyến bay 1");
        bindToast(R.id.flightMultiTripTwo, "Chỉnh sửa chuyến bay 2");
        bindToast(R.id.flightAddTripButton, "Thêm chuyến bay khác");
        bindToast(R.id.flightMoreDealsButton, "Xem thêm ưu đãi bay");

        findViewById(R.id.flightSearchButton).setOnClickListener(v -> openResults(
                "TP HCM (SGN) → Bangkok (BKKA)",
                "Th 6, 10 thg 4 2026 · 1 khách · Economy",
                "TP HCM",
                "Bangkok"
        ));

        findViewById(R.id.flightSearchMultiButton).setOnClickListener(v -> openResults(
                "TP HCM (SGN) → Bangkok (BKKA)",
                "Th 7, 11 thg 4 2026 · 1 khách · Economy",
                "TP HCM",
                "Bangkok"
        ));

        findViewById(R.id.flightFeaturedCardOneAction).setOnClickListener(v -> openResults(
                "Hà Nội (HAN) → TP HCM (SGN)",
                "Th 5, 24 thg 9 2026 · 1 khách · Economy",
                "Hà Nội",
                "TP HCM"
        ));

        findViewById(R.id.flightFeaturedCardTwoAction).setOnClickListener(v -> openResults(
                "Đà Nẵng (DAD) → TP HCM (SGN)",
                "Th 6, 25 thg 9 2026 · 1 khách · Economy",
                "Đà Nẵng",
                "TP HCM"
        ));
    }

    private void openResults(String title, String subtitle, String fromCity, String toCity) {
        startActivity(FlightResultsActivity.createIntent(this, title, subtitle, fromCity, toCity));
    }
}
