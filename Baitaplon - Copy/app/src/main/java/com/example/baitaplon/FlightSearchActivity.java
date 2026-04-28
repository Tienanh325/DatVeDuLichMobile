package com.example.baitaplon;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AlertDialog;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.example.baitaplon.adapters.SearchHistoryAdapter;
import com.example.baitaplon.api.MockApiService;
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

public class FlightSearchActivity extends BaseEdgeToEdgeActivity {

    private TextView[] modeLabels;
    private View[] modeIndicators;
    private View singleTripContainer;
    private View multiCityContainer;

    private Long departureDateMillis;
    private Long returnDateMillis;

    private SearchHistoryAdapter historyAdapter;
    private List<String> searchHistoryList;
    private static final String PREFS_NAME = "FlightSearchPrefs";
    private static final String KEY_HISTORY = "flight_search_history";

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        initScreen(R.layout.activity_flight_search, R.id.flightSearchRoot);

        setupBackButton(R.id.flightSearchBack);
        setupModeTabs();
        setupRecentRecyclerView();
        setupActions();
    }

    private void setupRecentRecyclerView() {
        RecyclerView recyclerView = findViewById(R.id.flightRecentRecyclerView);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        recyclerView.setNestedScrollingEnabled(false);

        loadSearchHistory();

        historyAdapter = new SearchHistoryAdapter();
        historyAdapter.setHistory(searchHistoryList);
        historyAdapter.setOnHistoryClickListener(item -> {
            String[] parts = item.split(" → ");
            if (parts.length == 2) {
                ((EditText) findViewById(R.id.flightFieldFrom)).setText(parts[0]);
                ((EditText) findViewById(R.id.flightFieldTo)).setText(parts[1]);
            }
        });
        recyclerView.setAdapter(historyAdapter);
    }

    private void loadSearchHistory() {
        SharedPreferences prefs = getSharedPreferences(PREFS_NAME, MODE_PRIVATE);
        Set<String> historySet = prefs.getStringSet(KEY_HISTORY, new HashSet<>());
        searchHistoryList = new ArrayList<>(historySet);
        Collections.reverse(searchHistoryList);
    }

    private void saveSearchHistory(String from, String to) {
        if (from.isEmpty() || to.isEmpty()) return;
        String query = from + " → " + to;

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


    private void setupModeTabs() {
        TextView singleLabel = findViewById(R.id.flightModeSingleLabel);
        View singleIndicator = findViewById(R.id.flightModeSingleIndicator);

        modeLabels = new TextView[]{singleLabel};
        modeIndicators = new View[]{singleIndicator};
        singleTripContainer = findViewById(R.id.flightSingleTripContainer);

        findViewById(R.id.flightModeSingleTab).setOnClickListener(v -> switchMode(false));
        switchMode(false);
    }

    private void switchMode(boolean multiCity) {
        if (modeLabels == null || modeIndicators == null) return;
        selectUnderlineTab(0, modeLabels, modeIndicators);
        singleTripContainer.setVisibility(View.VISIBLE);
    }
    private void setupActions() {
        findViewById(R.id.flightFieldDate).setOnClickListener(v -> showDatePicker(true));

        findViewById(R.id.flightFieldPassengers).setOnClickListener(v -> showPassengerPicker());
        findViewById(R.id.flightFieldClass).setOnClickListener(v -> showClassPicker());

        findViewById(R.id.flightSearchButton).setOnClickListener(v -> {
            EditText fromView = findViewById(R.id.flightFieldFrom);
            EditText toView = findViewById(R.id.flightFieldTo);
            TextView dateView = findViewById(R.id.flightFieldDate);
            TextView passengerView = findViewById(R.id.flightFieldPassengers);

            String from = fromView.getText().toString();
            String to = toView.getText().toString();
            saveSearchHistory(from, to);

            openResults(
                    from + " → " + to,
                    dateView.getText().toString() + " · " + passengerView.getText().toString(),
                    from,
                    to
            );
        });
    }

    private void showDatePicker(boolean isDeparture) {
        CalendarConstraints constraints = new CalendarConstraints.Builder()
                .setValidator(DateValidatorPointForward.now())
                .build();

        MaterialDatePicker<Long> datePicker = MaterialDatePicker.Builder.datePicker()
                .setTitleText("Chọn ngày đi")
                .setCalendarConstraints(constraints)
                .setSelection(departureDateMillis != null ? departureDateMillis : MaterialDatePicker.todayInUtcMilliseconds())
                .build();

        datePicker.addOnPositiveButtonClickListener(selection -> {
            SimpleDateFormat sdf = new SimpleDateFormat("EEE, dd 'thg' MM yyyy", new Locale("vi", "VN"));
            String dateString = sdf.format(new Date(selection));
            departureDateMillis = selection;
            TextView dateField = (TextView) findViewById(R.id.flightFieldDate);
            if (dateField != null) {
                dateField.setText(dateString);
            }
        });

        datePicker.show(getSupportFragmentManager(), "FLIGHT_DATE_PICKER");
    }

    private void showPassengerPicker() {
        String[] options = {"1 người lớn", "2 người lớn", "2 người lớn, 1 trẻ em", "1 người lớn, 1 em bé"};
        new AlertDialog.Builder(this)
                .setTitle("Chọn số lượng hành khách")
                .setItems(options, (dialog, which) -> {
                    ((TextView) findViewById(R.id.flightFieldPassengers)).setText(options[which]);
                })
                .show();
    }

    private void showClassPicker() {
        String[] classes = {"Economy", "Premium Economy", "Business", "First Class"};
        new AlertDialog.Builder(this)
                .setTitle("Chọn hạng ghế")
                .setItems(classes, (dialog, which) -> {
                    ((TextView) findViewById(R.id.flightFieldClass)).setText(classes[which]);
                })
                .show();
    }

    private void openResults(String title, String subtitle, String fromCity, String toCity) {
        Intent intent = FlightResultsActivity.createIntent(this, title, subtitle, fromCity, toCity);
        // Trích xuất số lượng người lớn từ text (ví dụ: "1 người lớn")
        String passengerText = ((TextView) findViewById(R.id.flightFieldPassengers)).getText().toString();
        int count = 1;
        try {
            count = Integer.parseInt(passengerText.split(" ")[0]);
        } catch (Exception e) {}
        intent.putExtra("passenger_count", count);
        startActivity(intent);
    }
}
