package com.example.btldulichmobile;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import com.example.btldulichmobile.api.MockApiService;
import com.example.btldulichmobile.models.User;

public class ProfileFragment extends Fragment {

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_profile, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        bindUser(view);

        int[] actions = {
                R.id.profileSearchBar,
                R.id.profilePromoAction,
                R.id.profileChatAction,
                R.id.profileSettingsAction,
                R.id.editProfileButton,
                R.id.viewProfileButton,
                R.id.bronzeBanner,
                R.id.paymentOption,
                R.id.pointsOption,
                R.id.taskOption,
                R.id.couponOption,
                R.id.rewardZoneOption,
                R.id.affiliateOption,
                R.id.passengerOption,
                R.id.memberRefundOption,
                R.id.supportOption,
                R.id.contactOption,
                R.id.settingsOption
        };

        for (int id : actions) {
            View actionView = view.findViewById(id);
            actionView.setOnClickListener(v -> Toast.makeText(requireContext(), "Đang mở tính năng tương ứng", Toast.LENGTH_SHORT).show());
        }
    }

    private void bindUser(View view) {
        User user = new MockApiService().getUser();
        ((TextView) view.findViewById(R.id.profileAvatar)).setText("AD");
        ((TextView) view.findViewById(R.id.profileName)).setText(user.getName());
        ((TextView) view.findViewById(R.id.profileLoginType)).setText("Đã đăng nhập bằng " + user.getLoginType());
        ((TextView) view.findViewById(R.id.pointsTitle)).setText(user.getLoyaltyPoints() + " Xu");
    }
}
