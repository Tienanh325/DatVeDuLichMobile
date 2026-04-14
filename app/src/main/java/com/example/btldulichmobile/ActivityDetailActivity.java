package com.example.btldulichmobile;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.example.btldulichmobile.adapters.ActivityOfferAdapter;
import com.example.btldulichmobile.api.MockApiService;
import com.example.btldulichmobile.utils.TravelFormatUtils;
import java.util.List;

public class ActivityDetailActivity extends BaseEdgeToEdgeActivity {

    private static final String EXTRA_NAME = "extra_name";
    private static final String EXTRA_LOCATION = "extra_location";
    private static final String EXTRA_DURATION = "extra_duration";
    private static final String EXTRA_RATING = "extra_rating";
    private static final String EXTRA_REVIEWS = "extra_reviews";
    private static final String EXTRA_PRICE = "extra_price";
    private static final String EXTRA_ORIGINAL_PRICE = "extra_original_price";

    public static Intent createIntent(Context context, com.example.btldulichmobile.models.Activity activityItem) {
        Intent intent = new Intent(context, ActivityDetailActivity.class);
        intent.putExtra(EXTRA_NAME, activityItem.getName());
        intent.putExtra(EXTRA_LOCATION, activityItem.getLocation());
        intent.putExtra(EXTRA_DURATION, activityItem.getDuration());
        intent.putExtra(EXTRA_RATING, activityItem.getRating());
        intent.putExtra(EXTRA_REVIEWS, activityItem.getReviewCount());
        intent.putExtra(EXTRA_PRICE, activityItem.getPrice());
        intent.putExtra(EXTRA_ORIGINAL_PRICE, activityItem.getOriginalPrice());
        return intent;
    }

    private TextView[] tabLabels;
    private View[] tabIndicators;
    private View[] sections;

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        initScreen(R.layout.activity_activity_detail, R.id.activityDetailRoot);
        setupBackButton(R.id.activityDetailBack);

        setupActivityInfo();
        setupTabs();
        setupDateChips();
        setupExperienceRecyclerView();
        setupActions();
    }

    private void setupActivityInfo() {
        String name = getIntent().getStringExtra(EXTRA_NAME);
        String location = getIntent().getStringExtra(EXTRA_LOCATION);
        String duration = getIntent().getStringExtra(EXTRA_DURATION);
        double rating = getIntent().getDoubleExtra(EXTRA_RATING, 9.2);
        int reviews = getIntent().getIntExtra(EXTRA_REVIEWS, 20564);
        double price = getIntent().getDoubleExtra(EXTRA_PRICE, 237113);
        double originalPrice = getIntent().getDoubleExtra(EXTRA_ORIGINAL_PRICE, 250000);

        if (name == null) {
            name = "Sun World Ba Den Mountain";
        }
        if (location == null) {
            location = "Tây Ninh";
        }
        if (duration == null) {
            duration = "06:00-20:00";
        }

        ((TextView) findViewById(R.id.activityDetailName)).setText(name);
        ((TextView) findViewById(R.id.activityDetailScore)).setText(TravelFormatUtils.formatRating(rating));
        ((TextView) findViewById(R.id.activityDetailReviewCount)).setText(reviews + " đánh giá");
        ((TextView) findViewById(R.id.activityDetailDuration)).setText("Giờ hoạt động: " + duration);
        ((TextView) findViewById(R.id.activityDetailLocation)).setText(location + ", Việt Nam");
        ((TextView) findViewById(R.id.activityDetailBottomPrice)).setText(TravelFormatUtils.formatCurrency(price));
        ((TextView) findViewById(R.id.activityTicketPricePrimary)).setText(TravelFormatUtils.formatCurrency(price));
        ((TextView) findViewById(R.id.activityTicketPriceSecondary)).setText(TravelFormatUtils.formatCurrency(Math.round(price * 1.55d)));
        ((TextView) findViewById(R.id.activityTicketOriginalPrice)).setText(TravelFormatUtils.formatCurrency(originalPrice));
        ((TextView) findViewById(R.id.activityReviewScore)).setText(TravelFormatUtils.formatRating(rating));
    }

    private void setupTabs() {
        tabLabels = new TextView[]{
                findViewById(R.id.activityTabTicketLabel),
                findViewById(R.id.activityTabIntroLabel),
                findViewById(R.id.activityTabReviewLabel),
                findViewById(R.id.activityTabInfoLabel)
        };
        tabIndicators = new View[]{
                findViewById(R.id.activityTabTicketIndicator),
                findViewById(R.id.activityTabIntroIndicator),
                findViewById(R.id.activityTabReviewIndicator),
                findViewById(R.id.activityTabInfoIndicator)
        };
        sections = new View[]{
                findViewById(R.id.activitySectionTickets),
                findViewById(R.id.activitySectionIntro),
                findViewById(R.id.activitySectionReviews),
                findViewById(R.id.activitySectionInfo)
        };

        findViewById(R.id.activityTabTicket).setOnClickListener(v -> showSection(0));
        findViewById(R.id.activityTabIntro).setOnClickListener(v -> showSection(1));
        findViewById(R.id.activityTabReview).setOnClickListener(v -> showSection(2));
        findViewById(R.id.activityTabInfo).setOnClickListener(v -> showSection(3));
        showSection(0);
    }

    private void showSection(int selectedIndex) {
        selectUnderlineTab(selectedIndex, tabLabels, tabIndicators);
        for (int i = 0; i < sections.length; i++) {
            sections[i].setVisibility(i == selectedIndex ? View.VISIBLE : View.GONE);
        }
    }

    private void setupDateChips() {
        TextView todayChip = findViewById(R.id.activityDateToday);
        TextView tomorrowChip = findViewById(R.id.activityDateTomorrow);
        TextView sundayChip = findViewById(R.id.activityDateSunday);
        TextView mondayChip = findViewById(R.id.activityDateMonday);
        TextView[] chips = {todayChip, tomorrowChip, sundayChip, mondayChip};

        for (TextView chip : chips) {
            chip.setOnClickListener(v -> selectChip((TextView) v, chips));
        }
    }

    private void setupExperienceRecyclerView() {
        RecyclerView recyclerView = findViewById(R.id.activityExperienceRecyclerView);
        recyclerView.setLayoutManager(new LinearLayoutManager(this, LinearLayoutManager.HORIZONTAL, false));
        recyclerView.setNestedScrollingEnabled(false);

        List<com.example.btldulichmobile.models.Activity> activities = new MockApiService().getActivities();
        ActivityOfferAdapter adapter = new ActivityOfferAdapter();
        adapter.setActivities(activities);
        adapter.setOnActivityClickListener(activityItem ->
                showToast("Khám phá thêm " + activityItem.getName())
        );
        recyclerView.setAdapter(adapter);
    }

    private void setupActions() {
        bindToast(R.id.activityDetailSaveAction, "Lưu hoạt động vào danh sách yêu thích");
        bindToast(R.id.activityDetailShareAction, "Chia sẻ hoạt động");
        bindToast(R.id.activityDetailMoreAction, "Mở thêm tùy chọn");
        bindToast(R.id.activityProviderButton, "Xem nhà tour");
        bindToast(R.id.activityHelpCenterAction, "Mở trung tâm trợ giúp");
        bindToast(R.id.activityTicketSelectPrimary, "Chọn gói vé vào cửa");
        bindToast(R.id.activityTicketSelectSecondary, "Chọn combo dịch vụ trong công viên");

        findViewById(R.id.activityMoreInfoAction).setOnClickListener(v -> showSection(3));
        findViewById(R.id.activityFindTicketButton).setOnClickListener(v -> showSection(0));
    }
}
