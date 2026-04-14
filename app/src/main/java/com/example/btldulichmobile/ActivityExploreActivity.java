package com.example.btldulichmobile;

import android.os.Bundle;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.example.btldulichmobile.adapters.ActivityOfferAdapter;
import com.example.btldulichmobile.adapters.DealAdapter;
import com.example.btldulichmobile.api.MockApiService;
import java.util.List;

public class ActivityExploreActivity extends BaseEdgeToEdgeActivity {

    private List<com.example.btldulichmobile.models.Activity> activities;

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        initScreen(R.layout.activity_activity_explore, R.id.activityExploreRoot);
        setupBackButton(R.id.activityExploreBack);

        activities = new MockApiService().getActivities();

        setupCountryChips();
        setupDealRecyclerView();
        setupActivityRecyclerView();
        setupActions();
    }

    private void setupCountryChips() {
        TextView chipHungYen = findViewById(R.id.activityCountryHungYen);
        TextView chipVietnam = findViewById(R.id.activityCountryVietnam);
        TextView chipThailand = findViewById(R.id.activityCountryThailand);
        TextView chipSingapore = findViewById(R.id.activityCountrySingapore);
        TextView[] chips = {chipHungYen, chipVietnam, chipThailand, chipSingapore};

        for (TextView chip : chips) {
            chip.setOnClickListener(v -> selectChip((TextView) v, chips));
        }
    }

    private void setupDealRecyclerView() {
        RecyclerView recyclerView = findViewById(R.id.activityDealRecyclerView);
        recyclerView.setLayoutManager(new LinearLayoutManager(this, LinearLayoutManager.HORIZONTAL, false));
        recyclerView.setNestedScrollingEnabled(false);

        DealAdapter adapter = new DealAdapter();
        adapter.setDeals(new MockApiService().getDeals());
        recyclerView.setAdapter(adapter);
    }

    private void setupActivityRecyclerView() {
        RecyclerView recyclerView = findViewById(R.id.activityOfferRecyclerView);
        recyclerView.setLayoutManager(new LinearLayoutManager(this, LinearLayoutManager.HORIZONTAL, false));
        recyclerView.setNestedScrollingEnabled(false);

        ActivityOfferAdapter adapter = new ActivityOfferAdapter();
        adapter.setActivities(activities);
        adapter.setOnActivityClickListener(activityItem ->
                startActivity(ActivityDetailActivity.createIntent(this, activityItem))
        );
        recyclerView.setAdapter(adapter);
    }

    private void setupActions() {
        bindToast(R.id.activityExplorePromoAction, "Mở khuyến mãi vui chơi");
        bindToast(R.id.activityExploreMoreAction, "Mở thêm tùy chọn");
        bindToast(R.id.activityExploreSearchField, "Chọn tour, massage hoặc spa");
        bindToast(R.id.activityExploreMapAction, "Mở bản đồ hoạt động");
        bindToast(R.id.activityExploreViewAllDeals, "Xem tất cả mã giảm vui chơi");

        findViewById(R.id.activityExploreSearchButton).setOnClickListener(v ->
                startActivity(ActivityDetailActivity.createIntent(this, activities.get(0)))
        );
    }
}
