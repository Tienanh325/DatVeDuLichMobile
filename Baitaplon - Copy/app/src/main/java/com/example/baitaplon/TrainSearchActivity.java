package com.example.baitaplon;

import android.app.DatePickerDialog;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Set;

public class TrainSearchActivity extends AppCompatActivity {

    private EditText etFrom, etTo;
    private TextView tvDepartureDate, tvPassengers;
    private LinearLayout layoutRecentSearches;
    private Calendar calendar;
    private SimpleDateFormat dateFormat;
    private static final String PREFS_NAME = "TrainSearchPrefs";
    private static final String KEY_HISTORY = "search_history";
    private int passengerCount = 1;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_train_search);

        initViews();
        setupDatePicker();
        setupPassengerPicker();
        setupSwapButton();
        loadSearchHistory();

        findViewById(R.id.btnBack).setOnClickListener(v -> finish());
        findViewById(R.id.btnSearchTrains).setOnClickListener(v -> {
            String from = etFrom.getText().toString().trim();
            String to = etTo.getText().toString().trim();
            String date = tvDepartureDate.getText().toString();

            if (from.isEmpty() || to.isEmpty()) {
                Toast.makeText(this, "Vui lòng nhập đầy đủ thông tin", Toast.LENGTH_SHORT).show();
                return;
            }

            saveSearchHistory(from, to, date);

            Intent intent = new Intent(this, TrainResultsActivity.class);
            intent.putExtra("from", from);
            intent.putExtra("to", to);
            intent.putExtra("date", date);
            intent.putExtra("passengerCount", passengerCount);
            startActivity(intent);
        });
    }

    private void initViews() {
        etFrom = findViewById(R.id.etFrom);
        etTo = findViewById(R.id.etTo);
        tvDepartureDate = findViewById(R.id.tvDepartureDate);
        tvPassengers = findViewById(R.id.tvPassengers);
        layoutRecentSearches = findViewById(R.id.layoutRecentSearches);

        calendar = Calendar.getInstance();
        dateFormat = new SimpleDateFormat("EEE, d MMM", new Locale("vi", "VN"));
        tvDepartureDate.setText(dateFormat.format(calendar.getTime()));
    }

    private void setupPassengerPicker() {
        findViewById(R.id.layoutPassengers).setOnClickListener(v -> {
            androidx.appcompat.app.AlertDialog.Builder builder = new androidx.appcompat.app.AlertDialog.Builder(this);
            builder.setTitle("Chọn số hành khách");
            String[] options = {"1 Người", "2 Người", "3 Người", "4 Người"};
            builder.setItems(options, (dialog, which) -> {
                passengerCount = which + 1;
                tvPassengers.setText(passengerCount + " Người");
            });
            builder.show();
        });
    }

    private void setupDatePicker() {
        tvDepartureDate.setOnClickListener(v -> {
            DatePickerDialog dialog = new DatePickerDialog(this, (view, year, month, dayOfMonth) -> {
                calendar.set(Calendar.YEAR, year);
                calendar.set(Calendar.MONTH, month);
                calendar.set(Calendar.DAY_OF_MONTH, dayOfMonth);
                tvDepartureDate.setText(dateFormat.format(calendar.getTime()));
            }, calendar.get(Calendar.YEAR), calendar.get(Calendar.MONTH), calendar.get(Calendar.DAY_OF_MONTH));
            
            // Chỉ cho phép chọn từ ngày hiện tại trở đi
            dialog.getDatePicker().setMinDate(System.currentTimeMillis() - 1000);
            dialog.show();
        });
    }

    private void setupSwapButton() {
        findViewById(R.id.btnSwap).setOnClickListener(v -> {
            String temp = etFrom.getText().toString();
            etFrom.setText(etTo.getText().toString());
            etTo.setText(temp);
        });
    }

    private void saveSearchHistory(String from, String to, String date) {
        SharedPreferences prefs = getSharedPreferences(PREFS_NAME, MODE_PRIVATE);
        Set<String> historySet = prefs.getStringSet(KEY_HISTORY, new HashSet<>());
        Set<String> newHistorySet = new HashSet<>(historySet);
        
        String entry = from + "|" + to + "|" + date;
        newHistorySet.add(entry);
        
        // Giới hạn 3 lịch sử gần nhất
        if (newHistorySet.size() > 3) {
            List<String> list = new ArrayList<>(newHistorySet);
            newHistorySet.clear();
            newHistorySet.addAll(list.subList(list.size() - 3, list.size()));
        }

        prefs.edit().putStringSet(KEY_HISTORY, newHistorySet).apply();
    }

    private void loadSearchHistory() {
        layoutRecentSearches.removeAllViews();
        SharedPreferences prefs = getSharedPreferences(PREFS_NAME, MODE_PRIVATE);
        Set<String> historySet = prefs.getStringSet(KEY_HISTORY, new HashSet<>());

        for (String entry : historySet) {
            String[] parts = entry.split("\\|");
            if (parts.length == 3) {
                addHistoryTag(parts[0], parts[1], parts[2]);
            }
        }
    }

    private void addHistoryTag(String from, String to, String date) {
        View view = LayoutInflater.from(this).inflate(R.layout.item_search_history, layoutRecentSearches, false);
        TextView tvHistory = view.findViewById(R.id.tvHistoryText);
        tvHistory.setText(from + " → " + to + " • " + date);
        
        view.setOnClickListener(v -> {
            etFrom.setText(from);
            etTo.setText(to);
            tvDepartureDate.setText(date);
        });

        layoutRecentSearches.addView(view);
    }
}
