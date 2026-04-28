package com.example.baitaplon;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import androidx.annotation.Nullable;
import androidx.core.util.Pair;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.example.baitaplon.adapters.ActivityOfferAdapter;
import com.example.baitaplon.adapters.SearchHistoryAdapter;
import com.example.baitaplon.api.MockApiService;
import com.example.baitaplon.models.Activity;
import com.google.android.material.datepicker.CalendarConstraints;
import com.google.android.material.datepicker.DateValidatorPointForward;
import com.google.android.material.datepicker.MaterialDatePicker;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Set;

public class ActivityExploreActivity extends BaseEdgeToEdgeActivity {

    private List<Activity> activities;
    private EditText destinationEditText;
    private TextView dateField;
    private Pair<Long, Long> selectedDate;
    private SearchHistoryAdapter historyAdapter;
    private List<String> searchHistoryList;
    private static final String PREFS_NAME = "ActivityExplorePrefs";
    private static final String KEY_HISTORY = "activity_search_history";

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        initScreen(R.layout.activity_activity_explore, R.id.activityExploreRoot);
        setupBackButton(R.id.activityExploreBack);
        
        activities = new MockApiService().getActivities();
        destinationEditText = findViewById(R.id.activityExploreDestinationField);

        setupRecentRecyclerView();
        setupActions();
    }


    private void setupRecentRecyclerView() {
        RecyclerView recyclerView = findViewById(R.id.activityRecentRecyclerView);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        recyclerView.setNestedScrollingEnabled(false);

        loadSearchHistory();

        historyAdapter = new SearchHistoryAdapter();
        historyAdapter.setHistory(searchHistoryList);
        historyAdapter.setOnHistoryClickListener(item -> {
            destinationEditText.setText(item);
        });
        recyclerView.setAdapter(historyAdapter);
    }

    private void loadSearchHistory() {
        SharedPreferences prefs = getSharedPreferences(PREFS_NAME, MODE_PRIVATE);
        Set<String> historySet = prefs.getStringSet(KEY_HISTORY, new HashSet<>());
        searchHistoryList = new ArrayList<>(historySet);
        Collections.reverse(searchHistoryList);
    }

    private void saveSearchHistory(String query) {
        if (query == null || query.isEmpty()) return;
        
        SharedPreferences prefs = getSharedPreferences(PREFS_NAME, MODE_PRIVATE);
        Set<String> historySet = new HashSet<>(prefs.getStringSet(KEY_HISTORY, new HashSet<>()));
        
        historySet.add(query);
        if (historySet.size() > 5) {
            List<String> list = new ArrayList<>(historySet);
            historySet.remove(list.get(0));
        }

        prefs.edit().putStringSet(KEY_HISTORY, historySet).apply();
        
        loadSearchHistory();
        if (historyAdapter != null) {
            historyAdapter.setHistory(searchHistoryList);
            historyAdapter.notifyDataSetChanged();
        }
    }

    private void setupActions() {
        findViewById(R.id.activityExploreSearchButton).setOnClickListener(v -> {
            String destination = destinationEditText.getText().toString().trim();
            if (destination.isEmpty()) {
                Toast.makeText(this, "Vui lòng nhập địa điểm hoặc tên hoạt động", Toast.LENGTH_SHORT).show();
                return;
            }
            
            saveSearchHistory(destination);
            
            Intent intent = new Intent(this, ActivityResultsActivity.class);
            intent.putExtra("destination", destination);
            startActivity(intent);
        });
    }

    private void showDatePicker() {
        CalendarConstraints constraints = new CalendarConstraints.Builder()
                .setValidator(DateValidatorPointForward.now())
                .build();

        MaterialDatePicker<Long> datePicker = MaterialDatePicker.Builder.datePicker()
                .setTitleText("Chọn ngày tham quan")
                .setCalendarConstraints(constraints)
                .build();

        datePicker.addOnPositiveButtonClickListener(selection -> {
            if (selection != null) {
                SimpleDateFormat sdf = new SimpleDateFormat("dd 'thg' MM yyyy", new Locale("vi", "VN"));
                dateField.setText(sdf.format(new Date(selection)));
            }
        });

        datePicker.show(getSupportFragmentManager(), "DATE_PICKER");
    }
}
