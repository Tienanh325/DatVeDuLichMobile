package com.example.btldulichmobile;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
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

public class BookingsFragment extends Fragment {

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_bookings, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        bindAction(view.findViewById(R.id.bookingSearchBar), "Mở tìm kiếm đặt chỗ");
        bindAction(view.findViewById(R.id.bookingPromoAction), "Mở khuyến mãi");
        bindAction(view.findViewById(R.id.bookingChatAction), "Mở tin nhắn");
        bindAction(view.findViewById(R.id.allTransactionsButton), "Mở tất cả giao dịch");
        bindAction(view.findViewById(R.id.couponLibraryHeader), "Mở thư viện coupon");
        bindAction(view.findViewById(R.id.viewMoreCouponsButton), "Xem thêm ưu đãi");
        bindAction(view.findViewById(R.id.actionAllOrders), "Mở tất cả giao dịch");
        bindAction(view.findViewById(R.id.actionRefund), "Mở hoàn tiền");
        bindAction(view.findViewById(R.id.actionReviews), "Mở đánh giá và nhận xét");
        bindAction(view.findViewById(R.id.actionSurvey), "Mở khảo sát nhanh");

        setupTabs(view);
        setupCopy(view.findViewById(R.id.copyFlightCode), ((TextView) view.findViewById(R.id.bookingFlightCode)).getText().toString());
        setupCopy(view.findViewById(R.id.copyHotelCode), ((TextView) view.findViewById(R.id.bookingHotelCode)).getText().toString());
    }

    private void setupTabs(View root) {
        TextView tabFlights = root.findViewById(R.id.bookingTabFlights);
        TextView tabHotels = root.findViewById(R.id.bookingTabHotels);
        TextView tabActivities = root.findViewById(R.id.bookingTabActivities);
        TextView tabBank = root.findViewById(R.id.bookingTabBank);
        TextView[] tabs = {tabFlights, tabHotels, tabActivities, tabBank};

        for (TextView tab : tabs) {
            tab.setOnClickListener(v -> selectTab((TextView) v, tabs));
        }
    }

    private void selectTab(TextView selectedTab, TextView[] tabs) {
        for (TextView tab : tabs) {
            boolean isSelected = tab == selectedTab;
            tab.setBackgroundResource(isSelected ? R.drawable.bg_chip_selected : R.drawable.bg_chip_unselected);
            tab.setTextColor(ContextCompat.getColor(requireContext(), isSelected ? R.color.white : R.color.traveloka_blue_dark));
        }
        Toast.makeText(requireContext(), "Đã chọn: " + selectedTab.getText(), Toast.LENGTH_SHORT).show();
    }

    private void setupCopy(View actionView, String code) {
        actionView.setOnClickListener(v -> {
            ClipboardManager clipboardManager =
                    (ClipboardManager) requireContext().getSystemService(Context.CLIPBOARD_SERVICE);
            if (clipboardManager != null) {
                clipboardManager.setPrimaryClip(ClipData.newPlainText("coupon_code", code));
            }
            Toast.makeText(requireContext(), "Đã sao chép mã " + code, Toast.LENGTH_SHORT).show();
        });
    }

    private void bindAction(View actionView, String message) {
        actionView.setOnClickListener(v -> Toast.makeText(requireContext(), message, Toast.LENGTH_SHORT).show());
    }
}
