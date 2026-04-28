package com.example.baitaplon;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import androidx.recyclerview.widget.ItemTouchHelper;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.example.baitaplon.adapters.SavedAdapter;
import com.example.baitaplon.utils.SavedManager;
import java.util.List;

public class SavedFragment extends Fragment {

    private RecyclerView recyclerView;
    private SavedAdapter adapter;
    private SavedManager savedManager;
    private View emptyText;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_saved, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        // Redirect to global search
        view.findViewById(R.id.searchBarBackground).setOnClickListener(v -> {
            startActivity(new Intent(requireContext(), ActivitySearchActivity.class));
        });

        savedManager = new SavedManager(requireContext());
        recyclerView = view.findViewById(R.id.savedRecyclerView);
        emptyText = view.findViewById(R.id.emptySavedText);

        recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));
        adapter = new SavedAdapter();
        adapter.setSavedManager(savedManager);
        recyclerView.setAdapter(adapter);

        setupSwipeToDelete();
        loadSavedItems();
    }

    private void setupSwipeToDelete() {
        ItemTouchHelper.SimpleCallback swipeCallback = new ItemTouchHelper.SimpleCallback(0, ItemTouchHelper.LEFT) {
            @Override
            public boolean onMove(@NonNull RecyclerView recyclerView, @NonNull RecyclerView.ViewHolder viewHolder, @NonNull RecyclerView.ViewHolder target) {
                return false;
            }

            @Override
            public void onSwiped(@NonNull RecyclerView.ViewHolder viewHolder, int direction) {
                int position = viewHolder.getAdapterPosition();
                adapter.deleteItem(position, recyclerView);
            }
        };

        new ItemTouchHelper(swipeCallback).attachToRecyclerView(recyclerView);
    }

    private void loadSavedItems() {
        List<SavedManager.SavedItem> items = savedManager.getSavedItems();
        if (items.isEmpty()) {
            emptyText.setVisibility(View.VISIBLE);
            recyclerView.setVisibility(View.GONE);
        } else {
            emptyText.setVisibility(View.GONE);
            recyclerView.setVisibility(View.VISIBLE);
            adapter.setItems(items);
        }
    }
}
