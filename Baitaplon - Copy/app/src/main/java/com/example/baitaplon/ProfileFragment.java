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
import com.example.baitaplon.api.MockApiService;
import com.example.baitaplon.models.User;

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

        // Redirect to global search
        View searchBar = view.findViewById(R.id.profileSearchBar);
        if (searchBar != null) {
            searchBar.setOnClickListener(v -> {
                startActivity(new Intent(requireContext(), ActivitySearchActivity.class));
            });
        }

        int[] actions = {
                R.id.passengerOption,
                R.id.logoutOption
        };

        for (int id : actions) {
            final View actionView = view.findViewById(id);
            if (actionView != null) {
                actionView.setOnClickListener(v -> {
                    if (id == R.id.logoutOption) {
                        handleLogout();
                    } else if (id == R.id.passengerOption) {
                        openEditProfile();
                    } else {
                        if (isAdded()) {
                            Toast.makeText(requireContext(), "Đang mở tính năng tương ứng", Toast.LENGTH_SHORT).show();
                        }
                    }
                });
            }
        }
    }

    private void openEditProfile() {
        if (!isAdded()) return;
        android.content.Intent intent = new android.content.Intent(getActivity(), EditProfileActivity.class);
        startActivity(intent);
    }

    private void handleLogout() {
        if (!isAdded()) return;
        
        try {
            com.example.baitaplon.utils.UserManager.getInstance(requireContext()).logout();
            Toast.makeText(requireContext(), "Đã đăng xuất", Toast.LENGTH_SHORT).show();
            android.content.Intent intent = new android.content.Intent(getActivity(), LoginActivity.class);
            intent.addFlags(android.content.Intent.FLAG_ACTIVITY_NEW_TASK | android.content.Intent.FLAG_ACTIVITY_CLEAR_TASK);
            startActivity(intent);
            if (getActivity() != null) {
                getActivity().finish();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override
    public void onResume() {
        super.onResume();
        if (getView() != null) {
            bindUser(getView());
        }
    }

    private void bindUser(View view) {
        try {
            com.example.baitaplon.models.User user = com.example.baitaplon.utils.UserManager.getInstance(requireContext()).getUser();
            TextView avatar = view.findViewById(R.id.profileAvatar);
            TextView name = view.findViewById(R.id.profileName);

            if (user != null) {
                String displayName = (user.getName() != null && !user.getName().isEmpty()) ? user.getName() : "Người dùng";
                if (avatar != null) {
                    avatar.setText(displayName.length() >= 2 ? displayName.substring(0, 2).toUpperCase() : displayName.substring(0, 1).toUpperCase());
                }
                if (name != null) {
                    name.setText(displayName);
                }
            } else {
                if (name != null) name.setText("Chưa đăng nhập");
                if (avatar != null) avatar.setText("?");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}

