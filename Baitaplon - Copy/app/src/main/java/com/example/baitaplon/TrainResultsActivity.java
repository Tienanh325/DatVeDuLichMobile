package com.example.baitaplon;

import android.content.Intent;
import android.os.Bundle;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.baitaplon.adapters.TrainAdapter;
import com.example.baitaplon.database.DatabaseHelper;
import com.example.baitaplon.models.Train;

import java.util.ArrayList;
import java.util.List;

public class TrainResultsActivity extends AppCompatActivity {

    private Toolbar toolbar;
    private RecyclerView rvTrainResults;
    private TextView tvResultsRoute, tvResultsDate;
    private TrainAdapter trainAdapter;
    private List<Train> trainList;
    private DatabaseHelper dbHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_train_results);

        dbHelper = DatabaseHelper.getInstance(this);
        initViews();
        initToolbar();
        setupRecyclerView();
        loadData();
    }

    private void initViews() {
        toolbar = findViewById(R.id.toolbarTrainResults);
        rvTrainResults = findViewById(R.id.rvTrainResults);
        tvResultsRoute = findViewById(R.id.tvResultsRoute);
        tvResultsDate = findViewById(R.id.tvResultsDate);
    }

    private void initToolbar() {
        setSupportActionBar(toolbar);
        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayShowTitleEnabled(false);
        }
        // Fix lỗi: Sử dụng Toolbar của androidx để gọi setNavigationOnClickListener
        toolbar.setNavigationOnClickListener(v -> finish());
    }

    private void setupRecyclerView() {
        trainList = new ArrayList<>();
        rvTrainResults.setLayoutManager(new LinearLayoutManager(this));
        
        trainAdapter = new TrainAdapter(trainList, new TrainAdapter.OnTrainClickListener() {
            @Override
            public void onTrainClick(Train train) {
                // Xử lý khi click vào item (xem chi tiết)
            }

            @Override
            public void onBookClick(Train train) {
                // Chuyển sang màn hình đặt vé
                Intent intent = new Intent(TrainResultsActivity.this, TrainBookingActivity.class);
                intent.putExtra("train", train);
                intent.putExtra("passengerCount", getIntent().getIntExtra("passengerCount", 1));
                startActivity(intent);
            }
        });
        
        rvTrainResults.setAdapter(trainAdapter);
    }

    private void loadData() {
        // Nhận dữ liệu từ Intent
        String from = getIntent().getStringExtra("from");
        String to = getIntent().getStringExtra("to");
        String date = getIntent().getStringExtra("date");

        if (from != null && to != null) {
            tvResultsRoute.setText(from + " → " + to);
        }
        if (date != null) {
            tvResultsDate.setText(date);
        }

        new Thread(() -> {
            List<Train> dbTrains = dbHelper.getAllTrains();
            if (dbTrains.isEmpty()) {
                // Dữ liệu mẫu (Giả lập Style Traveloka)
                dbTrains.add(new Train("Đường sắt Việt Nam", "SE1", "04:30", "14:15", "9giờ 45phút", from != null ? "Ga " + from : "Ga Hà Nội", to != null ? "Ga " + to : "Ga Đà Nẵng", 345000, 4.5, "Ghế mềm điều hòa", 22));
                dbTrains.add(new Train("Đường sắt Việt Nam", "SE3", "19:25", "11:30", "16giờ 05phút", from != null ? "Ga " + from : "Ga Hà Nội", to != null ? "Ga " + to : "Ga Đà Nẵng", 450000, 4.2, "Giường nằm khoang 4", 10));
                dbTrains.add(new Train("Đường sắt Việt Nam", "SE5", "08:50", "01:20", "16giờ 30phút", from != null ? "Ga " + from : "Ga Hà Nội", to != null ? "Ga " + to : "Ga Đà Nẵng", 380000, 4.0, "Ghế mềm điều hòa", 15));
                for (Train t : dbTrains) {
                    dbHelper.insertTrain(t);
                }
            }

            final List<Train> filteredTrains = new ArrayList<>();
            if (from != null && to != null) {
                String searchFrom = from.toLowerCase();
                String searchTo = to.toLowerCase();
                for (Train t : dbTrains) {
                    if (t.getDepartureStation().toLowerCase().contains(searchFrom) && 
                        t.getArrivalStation().toLowerCase().contains(searchTo)) {
                        filteredTrains.add(t);
                    }
                }
            } else {
                filteredTrains.addAll(dbTrains);
            }

            runOnUiThread(() -> {
                trainList.clear();
                trainList.addAll(filteredTrains);
                trainAdapter.notifyDataSetChanged();
            });
        }).start();
    }
}
