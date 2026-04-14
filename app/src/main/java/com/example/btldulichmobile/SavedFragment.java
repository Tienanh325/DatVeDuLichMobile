package com.example.btldulichmobile;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

public class SavedFragment extends Fragment {

    private View emptyState;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_saved, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        emptyState = view.findViewById(R.id.savedEmptyState);

        bindAction(view.findViewById(R.id.savedSearchBar), "Mở tìm kiếm mục đã lưu");
        bindAction(view.findViewById(R.id.savedPromoAction), "Mở khuyến mãi");
        bindAction(view.findViewById(R.id.savedChatAction), "Mở tin nhắn");
        bindAction(view.findViewById(R.id.createCollectionButton), "Tạo bộ sưu tập mới");

        view.findViewById(R.id.openSavedItemsButton).setOnClickListener(v -> emptyState.setVisibility(View.VISIBLE));
        view.findViewById(R.id.backFromSavedEmpty).setOnClickListener(v -> emptyState.setVisibility(View.GONE));
    }

    private void bindAction(View view, String message) {
        view.setOnClickListener(v -> Toast.makeText(requireContext(), message, Toast.LENGTH_SHORT).show());
    }
}
