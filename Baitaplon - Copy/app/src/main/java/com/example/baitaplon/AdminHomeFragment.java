package com.example.baitaplon;

import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.Spinner;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.baitaplon.database.DatabaseHelper;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;

public class AdminHomeFragment extends Fragment {

    private Spinner spinnerTimePeriod;
    private RecyclerView rvTopServices;
    private TextView tvTotalRevenue, tvNewBookings, tvCancelledBookings, tvPendingBookings, tvDonutCenterText;
    private TextView tvCountUsers, tvCountHotels, tvCountFlights, tvCountTrains, tvCountActivities;
    private ProgressBar donutProgress;
    private DatabaseHelper dbHelper;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_admin_home, container, false);
        dbHelper = DatabaseHelper.getInstance(requireContext());
        initViews(view);
        setupTimePeriodSpinner();
        return view;
    }

    private void initViews(View view) {
        spinnerTimePeriod = view.findViewById(R.id.spinnerTimePeriod);
        rvTopServices = view.findViewById(R.id.rvTopServices);
        rvTopServices.setLayoutManager(new LinearLayoutManager(getContext()));
        
        tvTotalRevenue = view.findViewById(R.id.tvTotalRevenue);
        tvNewBookings = view.findViewById(R.id.tvNewBookings);
        tvCancelledBookings = view.findViewById(R.id.tvCancelledBookings);
        tvPendingBookings = view.findViewById(R.id.tvPendingBookings);
        tvDonutCenterText = view.findViewById(R.id.tvDonutCenterText);
        donutProgress = view.findViewById(R.id.donutProgress);

        tvCountUsers = view.findViewById(R.id.tvCountUsers);
        tvCountHotels = view.findViewById(R.id.tvCountHotels);
        tvCountFlights = view.findViewById(R.id.tvCountFlights);
        tvCountTrains = view.findViewById(R.id.tvCountTrains);
        tvCountActivities = view.findViewById(R.id.tvCountActivities);
    }

    private void setupTimePeriodSpinner() {
        String[] periods = {"Hôm nay", "Tuần này", "Tháng này", "Quý này"};
        ArrayAdapter<String> adapter = new ArrayAdapter<>(requireContext(), android.R.layout.simple_spinner_item, periods);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerTimePeriod.setAdapter(adapter);

        spinnerTimePeriod.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                updateDashboard(periods[position]);
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {}
        });
    }

    private void updateDashboard(String period) {
        String dateCondition = getDateRangeCondition(period);
        
        new Thread(() -> {
            // Get database counts
            int userCount = dbHelper.getCount(DatabaseHelper.TABLE_USERS);
            int hotelCount = dbHelper.getCount(DatabaseHelper.TABLE_HOTELS);
            int flightCount = dbHelper.getCount(DatabaseHelper.TABLE_FLIGHTS);
            int trainCount = dbHelper.getCount(DatabaseHelper.TABLE_TRAINS);
            int activityCount = dbHelper.getCount(DatabaseHelper.TABLE_ACTIVITIES);

            double totalRevenue = 0;
            int confirmedCount = 0;
            int cancelledCount = 0;
            int pendingCount = 0;

            Cursor cursor = dbHelper.getBookingStatistics(dateCondition);
            
            Map<String, Double> revenueByType = new HashMap<>();
            Map<String, Integer> countByType = new HashMap<>();
            Map<String, Integer> serviceSalesCount = new HashMap<>();
            Map<String, String> serviceTypeMap = new HashMap<>();

            if (cursor.moveToFirst()) {
                do {
                    String status = cursor.getString(0);
                    double price = cursor.getDouble(1);
                    String type = cursor.getString(2);
                    String name = cursor.getString(3);

                    if ("Confirmed".equalsIgnoreCase(status)) {
                        totalRevenue += price;
                        confirmedCount++;
                        revenueByType.put(type, revenueByType.getOrDefault(type, 0.0) + price);
                        countByType.put(type, countByType.getOrDefault(type, 0) + 1);
                        
                        serviceSalesCount.put(name, serviceSalesCount.getOrDefault(name, 0) + 1);
                        serviceTypeMap.put(name, type);
                    } else if ("Cancelled".equalsIgnoreCase(status)) {
                        cancelledCount++;
                    } else if ("Pending".equalsIgnoreCase(status)) {
                        pendingCount++;
                    }
                } while (cursor.moveToNext());
            }
            cursor.close();

            final double finalTotalRevenue = totalRevenue;
            final int finalConfirmedCount = confirmedCount;
            final int finalCancelledCount = cancelledCount;
            final int finalPendingCount = pendingCount;
            
            if (getActivity() != null) {
                getActivity().runOnUiThread(() -> {
                    tvTotalRevenue.setText(String.format("%,.0f VNĐ", finalTotalRevenue));
                    tvNewBookings.setText(String.valueOf(finalConfirmedCount));
                    tvCancelledBookings.setText(String.valueOf(finalCancelledCount));
                    tvPendingBookings.setText(String.valueOf(finalPendingCount));

                    if (tvCountUsers != null) tvCountUsers.setText(String.valueOf(userCount));
                    if (tvCountHotels != null) tvCountHotels.setText(String.valueOf(hotelCount));
                    if (tvCountFlights != null) tvCountFlights.setText(String.valueOf(flightCount));
                    if (tvCountTrains != null) tvCountTrains.setText(String.valueOf(trainCount));
                    if (tvCountActivities != null) tvCountActivities.setText(String.valueOf(activityCount));

                    int totalBookingsCount = finalConfirmedCount + finalCancelledCount + finalPendingCount;
                    updateDonutChart(revenueByType, countByType, finalConfirmedCount, totalBookingsCount);
                    updateBarChart(revenueByType);
                    updateTopServices(serviceSalesCount, serviceTypeMap);
                });
            }
        }).start();
    }

    private String getDateRangeCondition(String period) {
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault());
        Calendar cal = Calendar.getInstance();
        String today = sdf.format(cal.getTime());

        switch (period) {
            case "Hôm nay":
                return "date(booking_date) = '" + today + "'";
            case "Tuần này":
                cal.set(Calendar.DAY_OF_WEEK, cal.getFirstDayOfWeek());
                return "date(booking_date) >= '" + sdf.format(cal.getTime()) + "'";
            case "Tháng này":
                cal.set(Calendar.DAY_OF_MONTH, 1);
                return "date(booking_date) >= '" + sdf.format(cal.getTime()) + "'";
            case "Quý này":
                int month = cal.get(Calendar.MONTH);
                cal.set(Calendar.MONTH, (month / 3) * 3);
                cal.set(Calendar.DAY_OF_MONTH, 1);
                return "date(booking_date) >= '" + sdf.format(cal.getTime()) + "'";
            default:
                return "1=1";
        }
    }

    private void updateDonutChart(Map<String, Double> revenueByType, Map<String, Integer> countByType, int confirmedCount, int totalBookings) {
        if (totalBookings == 0) {
            tvDonutCenterText.setText("0%");
            tvDonutCenterText.setTextColor(getResources().getColor(R.color.black));
            donutProgress.setProgress(0);
        } else {
            int percentage = (int) ((confirmedCount * 100.0) / totalBookings);
            tvDonutCenterText.setText(percentage + "%");
            tvDonutCenterText.setTextColor(getResources().getColor(R.color.black));
            donutProgress.setProgress(percentage);
        }

        // Standardized types based on actual database values
        String[] types = {"Activity", "Hotel", "Flight", "Train"};
        String[] displayNames = {"Tour & Khu vui chơi", "Khách sạn", "Vé máy bay", "Vé tàu hỏa"};
        int[] colors = {
            getResources().getColor(R.color.traveloka_blue),
            getResources().getColor(R.color.traveloka_orange),
            getResources().getColor(R.color.traveloka_green),
            getResources().getColor(R.color.traveloka_yellow)
        };

        View view = getView();
        if (view == null) return;
        
        LinearLayout legendContainer = null;
        View legend1 = view.findViewById(R.id.legend1);
        if (legend1 != null && legend1.getParent() instanceof LinearLayout) {
            legendContainer = (LinearLayout) legend1.getParent();
        }

        if (legendContainer != null) {
            for (int i = 0; i < types.length; i++) {
                // Try multiple variants of the type string to be safe
                String type = types[i];
                int count = countByType.getOrDefault(type, 0);
                if (count == 0) count = countByType.getOrDefault(type.toUpperCase(), 0);
                if (count == 0) count = countByType.getOrDefault(type.toLowerCase(), 0);
                
                double percent = confirmedCount > 0 ? (count * 100.0 / confirmedCount) : 0;
                
                View legendItem = legendContainer.getChildAt(i);
                if (legendItem != null) {
                    View colorBox = legendItem.findViewById(R.id.viewColor);
                    TextView tvName = legendItem.findViewById(R.id.tvCategoryName);
                    TextView tvPercentage = legendItem.findViewById(R.id.tvPercentage);

                    if (colorBox != null) colorBox.setBackgroundColor(colors[i]);
                    if (tvName != null) tvName.setText(displayNames[i]);
                    if (tvPercentage != null) tvPercentage.setText(String.format(Locale.getDefault(), "%.1f%%", percent));
                }
            }
        }
    }

    private void updateBarChart(Map<String, Double> revenueByType) {
        String[] types = {"Activity", "Hotel", "Flight", "Train"};
        String[] displayNames = {"Tour", "K.Sạn", "M.Bay", "Tàu"};
        
        double maxRevenue = 0;
        for (Map.Entry<String, Double> entry : revenueByType.entrySet()) {
            if (entry.getValue() > maxRevenue) maxRevenue = entry.getValue();
        }

        View view = getView();
        if (view == null) return;
        
        ViewGroup barContainer = view.findViewById(R.id.barContainer);
        if (barContainer == null) return;

        for (int i = 0; i < types.length; i++) {
            View barView = barContainer.getChildAt(i);
            if (barView != null) {
                View bar = barView.findViewById(R.id.barValue);
                TextView label = barView.findViewById(R.id.tvBarLabel);
                
                String type = types[i];
                double revenue = revenueByType.getOrDefault(type, 0.0);
                if (revenue == 0) revenue = revenueByType.getOrDefault(type.toUpperCase(), 0.0);
                if (revenue == 0) revenue = revenueByType.getOrDefault(type.toLowerCase(), 0.0);

                int maxHeightPx = (int) (150 * getResources().getDisplayMetrics().density);
                int barHeight = maxRevenue > 0 ? (int) (maxHeightPx * (revenue / maxRevenue)) : 0;
                
                // Minimum visible height for non-zero values
                if (barHeight < 15 && revenue > 0) barHeight = 15;

                if (bar != null) {
                    ViewGroup.LayoutParams params = bar.getLayoutParams();
                    params.height = barHeight;
                    bar.setLayoutParams(params);
                }
                
                if (label != null) label.setText(displayNames[i]);
            }
        }
    }

    private void updateTopServices(Map<String, Integer> salesCount, Map<String, String> typeMap) {
        List<ServiceItem> items = new ArrayList<>();
        for (Map.Entry<String, Integer> entry : salesCount.entrySet()) {
            items.add(new ServiceItem(entry.getKey(), typeMap.get(entry.getKey()), entry.getValue()));
        }

        Collections.sort(items, (o1, o2) -> o2.sales - o1.sales);

        if (items.size() > 5) {
            items = items.subList(0, 5);
        }

        rvTopServices.setAdapter(new TopServicesAdapter(items));
    }

    private static class ServiceItem {
        String name, category;
        int sales;
        ServiceItem(String n, String c, int s) { name=n; category=c; sales=s; }
    }

    private class TopServicesAdapter extends RecyclerView.Adapter<TopServicesAdapter.ViewHolder> {
        private List<ServiceItem> list;
        TopServicesAdapter(List<ServiceItem> list) { this.list = list; }

        @NonNull
        @Override
        public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
            View v = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_top_service, parent, false);
            return new ViewHolder(v);
        }

        @Override
        public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
            ServiceItem item = list.get(position);
            holder.name.setText(item.name);
            holder.category.setText(item.category);
            holder.sales.setText("Đã bán: " + item.sales + " đơn");
        }

        @Override
        public int getItemCount() { return list.size(); }

        class ViewHolder extends RecyclerView.ViewHolder {
            TextView name, category, sales;
            ViewHolder(View v) {
                super(v);
                name = v.findViewById(R.id.tvServiceName);
                category = v.findViewById(R.id.tvServiceCategory);
                sales = v.findViewById(R.id.tvSalesCount);
            }
        }
    }
}