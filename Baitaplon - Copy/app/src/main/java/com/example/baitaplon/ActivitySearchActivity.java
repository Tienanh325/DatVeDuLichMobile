package com.example.baitaplon;

import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.view.inputmethod.EditorInfo;
import android.widget.EditText;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.example.baitaplon.adapters.SearchHistoryAdapter;
import com.example.baitaplon.adapters.UniversalSearchAdapter;
import com.example.baitaplon.database.DatabaseHelper;
import com.example.baitaplon.models.Activity;
import com.example.baitaplon.models.Flight;
import com.example.baitaplon.models.Hotel;
import com.example.baitaplon.models.Train;
import com.example.baitaplon.utils.SearchHistoryManager;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class ActivitySearchActivity extends BaseEdgeToEdgeActivity {
    private EditText searchBar;
    private RecyclerView resultsRecyclerView;
    private RecyclerView historyRecyclerView;
    private UniversalSearchAdapter adapter;
    private SearchHistoryAdapter historyAdapter;
    private TextView noResultsText;
    private View historySection;
    private List<UniversalSearchAdapter.SearchItem> allItems = new ArrayList<>();
    private SearchHistoryManager historyManager;

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        initScreen(R.layout.fragment_search, R.id.activitySearchRoot);
        setupBackButton(R.id.btnBackSearch);

        historyManager = new SearchHistoryManager(this);
        searchBar = findViewById(R.id.exploreSearchBar);
        resultsRecyclerView = findViewById(R.id.searchResultsRecyclerView);
        historyRecyclerView = findViewById(R.id.historyRecyclerView);
        noResultsText = findViewById(R.id.noResultsText);
        historySection = findViewById(R.id.historySection);

        setupRecyclerView();
        setupHistoryRecyclerView();
        loadData();
        loadHistory();
        setupSearchLogic();
    }

    private void setupRecyclerView() {
        resultsRecyclerView.setLayoutManager(new LinearLayoutManager(this));
        adapter = new UniversalSearchAdapter();
        adapter.setOnItemClickListener(item -> {
            historyManager.addHistory(item.name);
            Intent intent;
            switch (item.type) {
                case "Hotel":
                    intent = HotelDetailActivity.createIntent(this, (Hotel) item.originalObject);
                    break;
                case "Flight":
                    intent = FlightDetailActivity.createIntent(this, (Flight) item.originalObject);
                    break;
                case "Train":
                    // Assuming you have a TrainDetailActivity or similar
                    showToast("Chi tiết tàu hỏa: " + item.name);
                    return;
                case "Activity":
                default:
                    intent = ActivityDetailActivity.createIntent(this, (Activity) item.originalObject);
                    break;
            }
            startActivity(intent);
        });
        resultsRecyclerView.setAdapter(adapter);
    }

    private void setupHistoryRecyclerView() {
        historyRecyclerView.setLayoutManager(new LinearLayoutManager(this));
        historyAdapter = new SearchHistoryAdapter();
        historyAdapter.setOnHistoryClickListener(query -> {
            searchBar.setText(query);
            searchBar.setSelection(query.length());
            filterResults(query);
        });
        historyRecyclerView.setAdapter(historyAdapter);
    }

    private void loadData() {
        new Thread(() -> {
            DatabaseHelper db = DatabaseHelper.getInstance(this);
            List<Hotel> hotels = db.getAllHotels();
            List<Flight> flights = db.getAllFlights();
            List<Train> trains = db.getAllTrains();
            List<Activity> activities = db.getAllActivities();

            allItems = new ArrayList<>();
            
            for (Hotel h : hotels) {
                allItems.add(new UniversalSearchAdapter.SearchItem(h.getId(), h.getName(), h.getLocation(), h.getPrice(), "Hotel", h));
            }
            for (Flight f : flights) {
                allItems.add(new UniversalSearchAdapter.SearchItem(f.getId(), f.getAirlineName(), f.getDepartureCity() + " -> " + f.getArrivalCity(), f.getPrice(), "Flight", f));
            }
            for (Train t : trains) {
                allItems.add(new UniversalSearchAdapter.SearchItem(String.valueOf(t.getId()), t.getName(), t.getDepartureStation() + " -> " + t.getArrivalStation(), t.getPrice(), "Train", t));
            }
            for (Activity a : activities) {
                allItems.add(new UniversalSearchAdapter.SearchItem(a.getId(), a.getName(), a.getLocation(), a.getPrice(), "Activity", a));
            }

            runOnUiThread(() -> {
                adapter.setItems(new ArrayList<>());
            });
        }).start();
    }

    private void loadHistory() {
        List<String> history = historyManager.getHistory();
        if (history.isEmpty()) {
            historySection.setVisibility(View.GONE);
        } else {
            historySection.setVisibility(View.VISIBLE);
            historyAdapter.setHistory(history);
        }
    }

    private void setupSearchLogic() {
        searchBar.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {}

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                filterResults(s.toString());
            }

            @Override
            public void afterTextChanged(Editable s) {}
        });

        searchBar.setOnEditorActionListener((v, actionId, event) -> {
            if (actionId == EditorInfo.IME_ACTION_SEARCH) {
                String query = searchBar.getText().toString();
                if (!query.isEmpty()) {
                    historyManager.addHistory(query);
                    loadHistory();
                }
                return true;
            }
            return false;
        });
    }

    private void filterResults(String query) {
        if (query.isEmpty()) {
            adapter.setItems(new ArrayList<>());
            noResultsText.setVisibility(View.GONE);
            resultsRecyclerView.setVisibility(View.GONE);
            loadHistory();
            return;
        }

        historySection.setVisibility(View.GONE);

        List<UniversalSearchAdapter.SearchItem> filteredList = allItems.stream()
                .filter(item -> item.name.toLowerCase().contains(query.toLowerCase()) 
                        || item.description.toLowerCase().contains(query.toLowerCase()))
                .collect(Collectors.toList());

        adapter.setItems(filteredList);

        if (filteredList.isEmpty()) {
            noResultsText.setVisibility(View.VISIBLE);
            resultsRecyclerView.setVisibility(View.GONE);
        } else {
            noResultsText.setVisibility(View.GONE);
            resultsRecyclerView.setVisibility(View.VISIBLE);
        }
    }
}
