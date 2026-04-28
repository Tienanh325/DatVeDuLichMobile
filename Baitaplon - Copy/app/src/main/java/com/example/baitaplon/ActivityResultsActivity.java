package com.example.baitaplon;

import android.os.Bundle;
import android.util.Log;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.example.baitaplon.adapters.ActivityOfferAdapter;
import com.example.baitaplon.database.DatabaseHelper;
import com.example.baitaplon.api.MockApiService;
import com.example.baitaplon.models.Activity;
import java.util.ArrayList;
import java.util.List;

public class ActivityResultsActivity extends BaseEdgeToEdgeActivity {

    private DatabaseHelper dbHelper;

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        initScreen(R.layout.activity_activity_results, R.id.activityResultsRoot);
        setupBackButton(R.id.activityResultsBack);

        dbHelper = DatabaseHelper.getInstance(this);
        RecyclerView recyclerView = findViewById(R.id.activityResultsRecyclerView);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        
        String destination = getIntent().getStringExtra("destination");
        
        android.widget.TextView titleTv = findViewById(R.id.activityResultsTitle);
        
        if (destination != null) {
            titleTv.setText(destination);
        }

        ActivityOfferAdapter adapter = new ActivityOfferAdapter();
        adapter.setOnActivityClickListener(activityItem ->
                startActivity(ActivityDetailActivity.createIntent(this, activityItem))
        );
        recyclerView.setAdapter(adapter);

        new Thread(() -> {
            List<Activity> allActivities = dbHelper.getAllActivities();
            Log.d("ActivityResultsActivity", "getAllActivities from DB: " + allActivities.size());
            
            if (allActivities.isEmpty()) {
                allActivities = new MockApiService().getActivities();
                for (Activity a : allActivities) {
                    dbHelper.insertActivity(a);
                }
            }

            List<Activity> filteredActivities = new ArrayList<>();
            String query = (destination != null) ? destination.trim().toLowerCase() : "";
            Log.d("ActivityResultsActivity", "Searching for: '" + query + "'");
            
            if (!query.isEmpty()) {
                for (Activity activity : allActivities) {
                    String name = (activity.getName() != null) ? activity.getName().toLowerCase() : "";
                    String loc = (activity.getLocation() != null) ? activity.getLocation().toLowerCase() : "";
                    if (name.contains(query) || loc.contains(query)) {
                        filteredActivities.add(activity);
                    }
                }
            } else {
                filteredActivities = allActivities;
            }

            Log.d("ActivityResultsActivity", "Final filtered size: " + filteredActivities.size());
            final List<Activity> resultActivities = filteredActivities;
            runOnUiThread(() -> {
                adapter.setActivities(resultActivities);
            });
        }).start();
    }
}