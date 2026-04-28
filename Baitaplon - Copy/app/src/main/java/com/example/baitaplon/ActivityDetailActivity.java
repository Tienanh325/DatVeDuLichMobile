package com.example.baitaplon;


import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.example.baitaplon.adapters.ActivityOfferAdapter;
import com.example.baitaplon.api.MockApiService;
import com.example.baitaplon.utils.TravelFormatUtils;
import java.util.List;

public class ActivityDetailActivity extends BaseEdgeToEdgeActivity {

    private static final String EXTRA_ID = "extra_id";
    private static final String EXTRA_NAME = "extra_name";
    private static final String EXTRA_LOCATION = "extra_location";
    private static final String EXTRA_DURATION = "extra_duration";
    private static final String EXTRA_RATING = "extra_rating";
    private static final String EXTRA_REVIEWS = "extra_reviews";
    private static final String EXTRA_PRICE = "extra_price";
    private static final String EXTRA_ORIGINAL_PRICE = "extra_original_price";

    public static Intent createIntent(Context context, com.example.baitaplon.models.Activity activityItem) {
        Intent intent = new Intent(context, ActivityDetailActivity.class);
        intent.putExtra(EXTRA_ID, activityItem.getId());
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
    private com.example.baitaplon.utils.SavedManager savedManager;

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        initScreen(R.layout.activity_activity_detail, R.id.activityDetailRoot);
        setupBackButton(R.id.activityDetailBack);

        savedManager = new com.example.baitaplon.utils.SavedManager(this);
        setupActivityInfo();
        setupTabs();
        setupActions();
        
        // Ensure we start at the top
        findViewById(R.id.activityDetailScrollView).scrollTo(0, 0);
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
        ((TextView) findViewById(R.id.activityDetailDuration)).setText("Giờ hoạt động: " + duration);
        ((TextView) findViewById(R.id.activityDetailLocation)).setText(location + ", Việt Nam");
        ((TextView) findViewById(R.id.activityDetailBottomPrice)).setText(TravelFormatUtils.formatCurrency(price));
        ((TextView) findViewById(R.id.activityTicketPricePrimary)).setText(TravelFormatUtils.formatCurrency(price));
        ((TextView) findViewById(R.id.activityTicketPriceSecondary)).setText(TravelFormatUtils.formatCurrency(Math.round(price * 1.55d)));
        ((TextView) findViewById(R.id.activityTicketOriginalPrice)).setText(TravelFormatUtils.formatCurrency(originalPrice));

    }

    private void showSection(int selectedIndex, boolean scroll) {
        selectUnderlineTab(selectedIndex, tabLabels, tabIndicators);
        // Show all sections as requested
        for (View section : sections) {
            section.setVisibility(View.VISIBLE);
        }
        
        if (scroll) {
            // Scroll to the selected section
            View targetView = sections[selectedIndex];
            androidx.core.widget.NestedScrollView scrollView = findViewById(R.id.activityDetailScrollView);
            scrollView.post(() -> scrollView.smoothScrollTo(0, targetView.getTop()));
        }
    }

    private void setupTabs() {
        tabLabels = new TextView[]{
                findViewById(R.id.activityTabTicketLabel),
                findViewById(R.id.activityTabIntroLabel),
                findViewById(R.id.activityTabInfoLabel)
        };
        tabIndicators = new View[]{
                findViewById(R.id.activityTabTicketIndicator),
                findViewById(R.id.activityTabIntroIndicator),
                findViewById(R.id.activityTabInfoIndicator)
        };
        sections = new View[]{
                findViewById(R.id.activitySectionTickets),
                findViewById(R.id.activitySectionIntro),
                findViewById(R.id.activitySectionInfo)
        };

        findViewById(R.id.activityTabTicket).setOnClickListener(v -> showSection(0, true));
        findViewById(R.id.activityTabIntro).setOnClickListener(v -> showSection(1, true));
        findViewById(R.id.activityTabInfo).setOnClickListener(v -> showSection(2, true));
        showSection(0, false);
    }

    private void setupActions() {
        findViewById(R.id.activityDetailSaveAction).setOnClickListener(v -> {
            String id = getIntent().getStringExtra(EXTRA_ID);
            String name = getIntent().getStringExtra(EXTRA_NAME);
            String location = getIntent().getStringExtra(EXTRA_LOCATION);
            double rating = getIntent().getDoubleExtra(EXTRA_RATING, 9.2);
            double price = getIntent().getDoubleExtra(EXTRA_PRICE, 237113);

            savedManager.saveItem(new com.example.baitaplon.utils.SavedManager.SavedItem(
                id != null ? id : "activity_" + System.currentTimeMillis(),
                "Activity", name, location, price, rating
            ));
            showToast("Đã lưu hoạt động vào danh sách yêu thích");
        });
        bindToast(R.id.activityDetailShareAction, "Chia sẻ hoạt động");
        bindToast(R.id.activityDetailMoreAction, "Mở thêm tùy chọn");
        
        TextView selectPrimary = findViewById(R.id.activityTicketSelectPrimary);
        selectPrimary.setOnClickListener(v -> {
            if (selectPrimary.getText().toString().equals("Chọn")) {
                selectPrimary.setText("Đã chọn");
                selectPrimary.setBackgroundResource(R.drawable.bg_secondary_button); // Assuming a gray/deselected state or similar
                selectPrimary.setTextColor(getResources().getColor(R.color.traveloka_text));
                showToast("Đã chọn gói vé vào cửa");
            } else {
                selectPrimary.setText("Chọn");
                selectPrimary.setBackgroundResource(R.drawable.bg_primary_button);
                selectPrimary.setTextColor(getResources().getColor(R.color.white));
            }
            updateBottomPrice();
        });
        
        TextView selectSecondary = findViewById(R.id.activityTicketSelectSecondary);
        selectSecondary.setOnClickListener(v -> {
            if (selectSecondary.getText().toString().equals("Chọn")) {
                selectSecondary.setText("Đã chọn");
                selectSecondary.setBackgroundResource(R.drawable.bg_secondary_button);
                selectSecondary.setTextColor(getResources().getColor(R.color.traveloka_text));
                showToast("Đã chọn combo dịch vụ");
            } else {
                selectSecondary.setText("Chọn");
                selectSecondary.setBackgroundResource(R.drawable.bg_primary_button);
                selectSecondary.setTextColor(getResources().getColor(R.color.white));
            }
            updateBottomPrice();
        });

        findViewById(R.id.activityFindTicketButton).setOnClickListener(v -> {
            // Check if at least one is selected
            boolean pSelected = selectPrimary.getText().toString().equals("Đã chọn");
            boolean sSelected = selectSecondary.getText().toString().equals("Đã chọn");
            
            if (!pSelected && !sSelected) {
                showToast("Vui lòng chọn ít nhất một loại vé");
                showSection(0, true);
                return;
            }
            
            Intent intent = new Intent(this, ActivityBookingActivity.class);
            intent.putExtra("activity_name", ((TextView)findViewById(R.id.activityDetailName)).getText().toString());
            intent.putExtra("primary_selected", pSelected);
            intent.putExtra("secondary_selected", sSelected);
            intent.putExtra("primary_price", getIntent().getDoubleExtra(EXTRA_PRICE, 237113));
            intent.putExtra("secondary_price", (double)Math.round(getIntent().getDoubleExtra(EXTRA_PRICE, 237113) * 1.55d));
            startActivity(intent);
        });
    }

    private void updateBottomPrice() {
        boolean pSelected = ((TextView)findViewById(R.id.activityTicketSelectPrimary)).getText().toString().equals("Đã chọn");
        boolean sSelected = ((TextView)findViewById(R.id.activityTicketSelectSecondary)).getText().toString().equals("Đã chọn");
        
        double basePrice = getIntent().getDoubleExtra(EXTRA_PRICE, 237113);
        double secPrice = Math.round(basePrice * 1.55d);
        
        double total = 0;
        if (pSelected) total += basePrice;
        if (sSelected) total += secPrice;
        
        if (total == 0) total = basePrice; // Show "from" price if none selected
        
        ((TextView) findViewById(R.id.activityDetailBottomPrice)).setText(TravelFormatUtils.formatCurrency(total));
    }
}

