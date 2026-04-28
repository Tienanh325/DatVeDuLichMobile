package com.example.baitaplon;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.EditText;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;
import androidx.core.util.Pair;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.example.baitaplon.adapters.HotelAdapter;
import com.example.baitaplon.adapters.SearchHistoryAdapter;
import com.example.baitaplon.api.MockApiService;
import com.example.baitaplon.models.Hotel;
import com.google.android.material.datepicker.CalendarConstraints;
import com.google.android.material.datepicker.DateValidatorPointForward;
import com.google.android.material.datepicker.MaterialDatePicker;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collections;
import java.util.Date;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Set;

public class HotelSearchActivity extends BaseEdgeToEdgeActivity {

    private List<Hotel> hotels;
    private TextView allStayTab;
    private TextView foreignStayTab;
    private TextView screenTitle;
    private EditText destinationEditText;
    private TextView nightsField;
    private String selectedNights = "1 đêm";
    private Pair<Long, Long> selectedDateRange;
    private SearchHistoryAdapter historyAdapter;
    private List<String> searchHistoryList;
    private static final String PREFS_NAME = "HotelSearchPrefs";
    private static final String KEY_HISTORY = "search_history";

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        initScreen(R.layout.activity_hotel_search, R.id.hotelSearchRoot);
        setupBackButton(R.id.hotelSearchBack);

        hotels = new MockApiService().getHotels();
        screenTitle = findViewById(R.id.hotelSearchTitle);
        destinationEditText = findViewById(R.id.hotelDestinationField);
        nightsField = findViewById(R.id.hotelDateNightsField);

        setupRecentRecyclerView();
        setupActions();
    }

    private void setupRecentRecyclerView() {
        RecyclerView recyclerView = findViewById(R.id.hotelRecentRecyclerView);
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
        Collections.reverse(searchHistoryList); // Show newest first
    }

    private void saveSearchHistory(String query) {
        if (query == null || query.isEmpty()) return;
        
        SharedPreferences prefs = getSharedPreferences(PREFS_NAME, MODE_PRIVATE);
        Set<String> historySet = new HashSet<>(prefs.getStringSet(KEY_HISTORY, new HashSet<>()));
        
        historySet.add(query);
        
        // Limit history to 5 items
        if (historySet.size() > 5) {
            List<String> list = new ArrayList<>(historySet);
            historySet.remove(list.get(0));
        }

        prefs.edit().putStringSet(KEY_HISTORY, historySet).apply();
        
        // Refresh UI
        loadSearchHistory();
        if (historyAdapter != null) {
            historyAdapter.setHistory(searchHistoryList);
            historyAdapter.notifyDataSetChanged();
        }
    }

    private void setupActions() {
        bindToast(R.id.hotelDestinationRow, "Chọn điểm đến");
        
        findViewById(R.id.hotelDateRow).setOnClickListener(v -> showDatePicker());
        
        findViewById(R.id.hotelMapButton).setOnClickListener(v -> {
            startActivity(new android.content.Intent(this, HotelMapActivity.class));
        });

        // bindToast(R.id.hotelAllDealButton, "Xem tất cả ưu đãi khách sạn");

        findViewById(R.id.hotelSearchButton).setOnClickListener(v -> {
            String destination = destinationEditText.getText().toString().trim();
            if (destination.isEmpty()) {
                showToast("Vui lòng nhập địa điểm muốn đến");
                return;
            }
            
            saveSearchHistory(destination);
            
            android.content.Intent intent = new android.content.Intent(this, HotelResultsActivity.class);
            intent.putExtra("destination", destination);
            intent.putExtra("nights", selectedNights);
            startActivity(intent);
        });
    }

    private void showDatePicker() {
        if (selectedDateRange == null) {
            selectedDateRange = new Pair<>(
                    MaterialDatePicker.todayInUtcMilliseconds(),
                    MaterialDatePicker.todayInUtcMilliseconds() + 86400000L
            );
        }

        CalendarConstraints constraints = new CalendarConstraints.Builder()
                .setValidator(DateValidatorPointForward.now())
                .build();

        MaterialDatePicker<Pair<Long, Long>> dateRangePicker = MaterialDatePicker.Builder.dateRangePicker()
                .setTitleText("Chọn ngày nhận và trả phòng")
                .setSelection(selectedDateRange)
                .setCalendarConstraints(constraints)
                .build();

        dateRangePicker.addOnPositiveButtonClickListener(selection -> {
            if (selection != null && selection.first != null && selection.second != null) {
                selectedDateRange = selection;
                
                SimpleDateFormat sdf = new SimpleDateFormat("EEE, dd 'thg' MM yyyy", new Locale("vi", "VN"));
                String startDate = sdf.format(new Date(selection.first));
                String endDate = sdf.format(new Date(selection.second));
                
                TextView dateField = (TextView) findViewById(R.id.hotelDateField);
                if (dateField != null) {
                    dateField.setText(startDate + " - " + endDate);
                }

                // Tính số đêm
                long diff = selection.second - selection.first;
                long nights = diff / (24 * 60 * 60 * 1000);
                selectedNights = nights + " đêm";
                if (nightsField != null) {
                    nightsField.setText(selectedNights);
                }
            }
        });

        dateRangePicker.show(getSupportFragmentManager(), "DATE_RANGE_PICKER");
    }
}
