package com.example.baitaplon;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import com.example.baitaplon.models.User;
import com.example.baitaplon.utils.UserManager;

public class AdminProfileFragment extends Fragment {

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_admin_profile, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        bindAdminData(view);

        // Xử lý Sự kiện click Thông tin cá nhân
        View passengerOption = view.findViewById(R.id.passengerOption);
        if (passengerOption != null) {
            passengerOption.setOnClickListener(v -> {
                Intent intent = new Intent(getActivity(), EditProfileActivity.class);
                startActivity(intent);
            });
        }

        // Xử lý Sự kiện click Đăng xuất
        View logoutOption = view.findViewById(R.id.logoutOption);
        if (logoutOption != null) {
            logoutOption.setOnClickListener(v -> handleLogout());
        }
    }

    private void bindAdminData(View view) {
        User user = UserManager.getInstance(requireContext()).getUser();
        TextView avatarTxt = view.findViewById(R.id.adminProfileAvatar);
        TextView nameTxt = view.findViewById(R.id.adminProfileName);

        if (user != null) {
            String displayName = user.getName();
            if (displayName == null || displayName.isEmpty()) {
                displayName = "Quản trị viên";
            }
            
            nameTxt.setText(displayName);
            
            // Lấy 2 chữ cái đầu
            String initials = "";
            String[] words = displayName.trim().split("\\s+");
            if (words.length >= 2) {
                initials = (words[0].substring(0, 1) + words[1].substring(0, 1)).toUpperCase();
            } else if (words.length == 1 && words[0].length() >= 2) {
                initials = words[0].substring(0, 2).toUpperCase();
            } else if (words.length == 1 && words[0].length() == 1) {
                initials = words[0].toUpperCase();
            }
            
            avatarTxt.setText(initials);
        }
    }

    private void handleLogout() {
        UserManager.getInstance(requireContext()).logout();
        Toast.makeText(requireContext(), "Đã đăng xuất", Toast.LENGTH_SHORT).show();
        Intent intent = new Intent(getActivity(), LoginActivity.class);
        intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
        startActivity(intent);
        if (getActivity() != null) {
            getActivity().finish();
        }
    }

    @Override
    public void onResume() {
        super.onResume();
        if (getView() != null) {
            bindAdminData(getView());
        }
    }
}
