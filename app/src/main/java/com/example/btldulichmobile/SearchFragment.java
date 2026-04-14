package com.example.btldulichmobile;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;

public class SearchFragment extends Fragment {

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_search, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        bindAction(view.findViewById(R.id.exploreSearchBar), "Mở tìm kiếm Explore");
        bindAction(view.findViewById(R.id.explorePromoAction), "Mở khuyến mãi");
        bindAction(view.findViewById(R.id.exploreChatAction), "Mở tin nhắn");
        bindAction(view.findViewById(R.id.explorePromoCard), "Mở deal vui chơi");
        bindAction(view.findViewById(R.id.exploreBannerCard), "Mở banner giảm giá");
        bindAction(view.findViewById(R.id.exploreHotelOneCard), "Mở Old Quarter Hotel 1961");
        bindAction(view.findViewById(R.id.exploreHotelTwoCard), "Mở Tabalo Hostel Hanoi");
        bindAction(view.findViewById(R.id.exploreHotelThreeCard), "Mở Pink Twin Capsule Cabin");

        bindBookmark(view.findViewById(R.id.bookmarkHotelOne), "Old Quarter Hotel 1961");
        bindBookmark(view.findViewById(R.id.bookmarkHotelTwo), "Tabalo Hostel Hanoi");
        bindBookmark(view.findViewById(R.id.bookmarkHotelThree), "Pink Twin Capsule Cabin");
    }

    private void bindAction(View view, String message) {
        view.setOnClickListener(v -> Toast.makeText(requireContext(), message, Toast.LENGTH_SHORT).show());
    }

    private void bindBookmark(ImageButton button, String hotelName) {
        button.setOnClickListener(v -> {
            boolean saved = !button.isSelected();
            button.setSelected(saved);
            button.setImageResource(saved ? R.drawable.ic_bookmark_filled : R.drawable.ic_saved);
            button.setColorFilter(ContextCompat.getColor(requireContext(), saved ? R.color.traveloka_yellow : R.color.white));
            Toast.makeText(
                    requireContext(),
                    saved ? "Đã lưu " + hotelName : "Đã bỏ lưu " + hotelName,
                    Toast.LENGTH_SHORT
            ).show();
        });
    }
}
