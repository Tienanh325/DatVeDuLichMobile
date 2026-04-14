package com.example.btldulichmobile;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.core.widget.NestedScrollView;
import com.example.btldulichmobile.models.Hotel;
import com.example.btldulichmobile.utils.TravelFormatUtils;

public class HotelDetailActivity extends BaseEdgeToEdgeActivity {

    private static final String EXTRA_NAME = "extra_name";
    private static final String EXTRA_LOCATION = "extra_location";
    private static final String EXTRA_ADDRESS = "extra_address";
    private static final String EXTRA_RATING = "extra_rating";
    private static final String EXTRA_REVIEWS = "extra_reviews";
    private static final String EXTRA_PRICE = "extra_price";
    private static final String EXTRA_ORIGINAL_PRICE = "extra_original_price";

    public static Intent createIntent(Context context, Hotel hotel) {
        Intent intent = new Intent(context, HotelDetailActivity.class);
        intent.putExtra(EXTRA_NAME, hotel.getName());
        intent.putExtra(EXTRA_LOCATION, hotel.getLocation());
        intent.putExtra(EXTRA_ADDRESS, hotel.getAddress());
        intent.putExtra(EXTRA_RATING, hotel.getRating());
        intent.putExtra(EXTRA_REVIEWS, hotel.getReviewCount());
        intent.putExtra(EXTRA_PRICE, hotel.getPrice());
        intent.putExtra(EXTRA_ORIGINAL_PRICE, hotel.getOriginalPrice());
        return intent;
    }

    private NestedScrollView scrollView;
    private TextView[] tabLabels;
    private View[] tabIndicators;
    private View[] sectionTargets;

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        initScreen(R.layout.activity_hotel_detail, R.id.hotelDetailRoot);
        setupBackButton(R.id.hotelDetailBack);

        scrollView = findViewById(R.id.hotelDetailScrollView);
        setupHotelInfo();
        setupTabs();
        setupActions();
    }

    private void setupHotelInfo() {
        String hotelName = getIntent().getStringExtra(EXTRA_NAME);
        String location = getIntent().getStringExtra(EXTRA_LOCATION);
        String address = getIntent().getStringExtra(EXTRA_ADDRESS);
        double rating = getIntent().getDoubleExtra(EXTRA_RATING, 9.6);
        int reviews = getIntent().getIntExtra(EXTRA_REVIEWS, 5);
        double price = getIntent().getDoubleExtra(EXTRA_PRICE, 398.306);
        double originalPrice = getIntent().getDoubleExtra(EXTRA_ORIGINAL_PRICE, 433.247);
        long totalPrice = Math.round(price * 1000d * 1.155d);

        if (hotelName == null) {
            hotelName = "Mộc Hotel Hưng Yên";
        }
        if (location == null) {
            location = "Mỹ Hào";
        }
        if (address == null) {
            address = "3 Ngõ 1 Nguyễn Văn Linh, TT. Bần Yên Nhân, Mỹ Hào, Hưng Yên";
        }

        ((TextView) findViewById(R.id.hotelDetailName)).setText(hotelName);
        ((TextView) findViewById(R.id.hotelDetailLocation)).setText(location + ", Tỉnh Hưng Yên");
        ((TextView) findViewById(R.id.hotelDetailScore)).setText(TravelFormatUtils.formatRating(rating));
        ((TextView) findViewById(R.id.hotelDetailReviewCount)).setText(reviews + " đánh giá");
        ((TextView) findViewById(R.id.hotelDetailAddress)).setText(address);
        ((TextView) findViewById(R.id.hotelDetailIntro)).setText(
                hotelName + " tọa lạc tại khu vực trung tâm, thuận tiện di chuyển đến các địa điểm mua sắm và tham quan."
        );
        ((TextView) findViewById(R.id.hotelLocationAddressText)).setText(address);
        ((TextView) findViewById(R.id.hotelReviewSummary)).setText(TravelFormatUtils.formatRating(rating) + " · Xuất sắc");
        ((TextView) findViewById(R.id.hotelRoomPrimaryPrice)).setText(TravelFormatUtils.formatCurrencyFromThousands(price));
        ((TextView) findViewById(R.id.hotelRoomSecondaryPrice)).setText(TravelFormatUtils.formatCurrencyFromThousands(originalPrice));
        ((TextView) findViewById(R.id.hotelBottomPrice)).setText(TravelFormatUtils.formatCurrencyFromThousands(price));
        ((TextView) findViewById(R.id.hotelBottomTotal)).setText(
                "Tổng giá " + TravelFormatUtils.formatCurrency(totalPrice) + " cho 1 phòng"
        );
    }

    private void setupTabs() {
        tabLabels = new TextView[]{
                findViewById(R.id.hotelTabOverviewLabel),
                findViewById(R.id.hotelTabRoomsLabel),
                findViewById(R.id.hotelTabLocationLabel),
                findViewById(R.id.hotelTabPolicyLabel)
        };
        tabIndicators = new View[]{
                findViewById(R.id.hotelTabOverviewIndicator),
                findViewById(R.id.hotelTabRoomsIndicator),
                findViewById(R.id.hotelTabLocationIndicator),
                findViewById(R.id.hotelTabPolicyIndicator)
        };
        sectionTargets = new View[]{
                findViewById(R.id.hotelSectionOverview),
                findViewById(R.id.hotelSectionRooms),
                findViewById(R.id.hotelSectionLocation),
                findViewById(R.id.hotelSectionPolicy)
        };

        findViewById(R.id.hotelTabOverview).setOnClickListener(v -> focusSection(0));
        findViewById(R.id.hotelTabRooms).setOnClickListener(v -> focusSection(1));
        findViewById(R.id.hotelTabLocation).setOnClickListener(v -> focusSection(2));
        findViewById(R.id.hotelTabPolicy).setOnClickListener(v -> focusSection(3));
        selectUnderlineTab(0, tabLabels, tabIndicators);
    }

    private void setupActions() {
        bindToast(R.id.hotelDetailPromoAction, "Mở khuyến mãi khách sạn");
        bindToast(R.id.hotelDetailSaveAction, "Lưu khách sạn vào danh sách yêu thích");
        bindToast(R.id.hotelDetailMoreAction, "Mở thêm tùy chọn");
        bindToast(R.id.hotelCouponApplyButton, "Áp dụng coupon OCBSTAYVUI25");
        bindToast(R.id.hotelViewAllCoupons, "Xem toàn bộ coupon");
        bindToast(R.id.hotelViewMapAction, "Mở bản đồ khách sạn");
        bindToast(R.id.hotelViewAllPolicy, "Xem tất cả chính sách lưu trú");
        bindToast(R.id.hotelSeeAllReviewsAction, "Xem toàn bộ đánh giá");

        findViewById(R.id.hotelChooseRoomButton).setOnClickListener(v -> focusSection(1));
        findViewById(R.id.hotelBottomSelectRoomButton).setOnClickListener(v -> focusSection(1));
    }

    private void focusSection(int index) {
        selectUnderlineTab(index, tabLabels, tabIndicators);
        View target = sectionTargets[index];
        scrollView.post(() -> scrollView.smoothScrollTo(0, Math.max(target.getTop() - dp(104), 0)));
    }

    private int dp(int value) {
        return Math.round(value * getResources().getDisplayMetrics().density);
    }
}
