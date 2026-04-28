package com.example.baitaplon;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.example.baitaplon.adapters.AdminServiceAdapter;
import com.example.baitaplon.database.DatabaseHelper;
import com.example.baitaplon.models.AdminService;
import com.example.baitaplon.models.Activity;
import com.example.baitaplon.models.Flight;
import com.example.baitaplon.models.Hotel;
import com.example.baitaplon.models.Train;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class AdminServicesFragment extends Fragment {

    private RecyclerView rvServices;
    private AdminServiceAdapter adapter;
    private List<AdminService> allServices = new ArrayList<>();
    private String currentFilter = "TOUR";
    private DatabaseHelper dbHelper;

    private TextView tabTour, tabHotel, tabFlight, tabTrain;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_admin_services, container, false);

        dbHelper = DatabaseHelper.getInstance(getContext());
        rvServices = view.findViewById(R.id.rvAdminServices);
        tabTour = view.findViewById(R.id.tabTour);
        tabHotel = view.findViewById(R.id.tabHotel);
        tabFlight = view.findViewById(R.id.tabFlight);
        tabTrain = view.findViewById(R.id.tabTrain);

        setupRecyclerView();
        setupTabs();
        loadMockData();
        filterServices("TOUR");

        view.findViewById(R.id.fabAddService).setOnClickListener(this::showAddServiceMenu);

        return view;
    }

    private void setupRecyclerView() {
        adapter = new AdminServiceAdapter(new ArrayList<>(), new AdminServiceAdapter.OnServiceActionListener() {
            @Override
            public void onEdit(AdminService service) {
                Intent intent;
                if ("FLIGHT".equals(service.getType())) {
                    intent = new Intent(getContext(), AdminFlightFormActivity.class);
                } else if ("TOUR".equals(service.getType())) {
                    intent = new Intent(getContext(), AdminTourFormActivity.class);
                } else if ("HOTEL".equals(service.getType())) {
                    intent = new Intent(getContext(), AdminHotelFormActivity.class);
                } else if ("TRAIN".equals(service.getType())) {
                    intent = new Intent(getContext(), AdminTrainFormActivity.class);
                } else {
                    Toast.makeText(getContext(), "Chỉnh sửa: " + service.getName(), Toast.LENGTH_SHORT).show();
                    return;
                }
                intent.putExtra("SERVICE_DATA", service);
                startActivity(intent);
            }

            @Override
            public void onDelete(AdminService service) {
                if ("FLIGHT".equals(service.getType())) {
                    dbHelper.deleteFlight(service.getId());
                } else if ("HOTEL".equals(service.getType())) {
                    dbHelper.deleteHotel(service.getId());
                } else if ("TRAIN".equals(service.getType())) {
                    dbHelper.deleteTrain(Integer.parseInt(service.getId()));
                } else if ("TOUR".equals(service.getType())) {
                    dbHelper.deleteActivity(service.getId());
                }
                Toast.makeText(getContext(), "Đã xóa: " + service.getName(), Toast.LENGTH_SHORT).show();
                refreshData();
            }

            @Override
            public void onStatusChanged(AdminService service, boolean isActive) {
                // Update in database logic
            }
        });
        rvServices.setLayoutManager(new LinearLayoutManager(getContext()));
        rvServices.setAdapter(adapter);
    }

    private void setupTabs() {
        View.OnClickListener tabClickListener = v -> {
            resetTabs();
            v.setBackgroundResource(R.drawable.bg_tab_selected);
            ((TextView) v).setTextColor(getResources().getColor(R.color.white));

            if (v.getId() == R.id.tabTour) filterServices("TOUR");
            else if (v.getId() == R.id.tabHotel) filterServices("HOTEL");
            else if (v.getId() == R.id.tabFlight) filterServices("FLIGHT");
            else if (v.getId() == R.id.tabTrain) filterServices("TRAIN");
        };

        tabTour.setOnClickListener(tabClickListener);
        tabHotel.setOnClickListener(tabClickListener);
        tabFlight.setOnClickListener(tabClickListener);
        tabTrain.setOnClickListener(tabClickListener);
    }

    private void showAddServiceMenu(View v) {
        com.google.android.material.bottomsheet.BottomSheetDialog bottomSheetDialog = 
            new com.google.android.material.bottomsheet.BottomSheetDialog(getContext());
        View sheetView = getLayoutInflater().inflate(R.layout.layout_add_service_sheet, null);
        
        sheetView.findViewById(R.id.btnAddTour).setOnClickListener(view -> {
            Intent intent = new Intent(getActivity(), AdminTourFormActivity.class);
            startActivity(intent);
            bottomSheetDialog.dismiss();
        });

        sheetView.findViewById(R.id.btnAddHotel).setOnClickListener(view -> {
            Intent intent = new Intent(getActivity(), AdminHotelFormActivity.class);
            startActivity(intent);
            Toast.makeText(getContext(), "Thêm Khách sạn thành công", Toast.LENGTH_SHORT).show();
            bottomSheetDialog.dismiss();
        });

        // Đảm bảo id btnAddFlight trong layout_add_service_sheet.xml mở đúng Activity
        sheetView.findViewById(R.id.btnAddFlight).setOnClickListener(view -> {
            Intent intent = new Intent(getActivity(), AdminFlightFormActivity.class);
            startActivity(intent);
            bottomSheetDialog.dismiss();
        });

        sheetView.findViewById(R.id.btnAddTrain).setOnClickListener(view -> {
            Intent intent = new Intent(getActivity(), AdminTrainFormActivity.class);
            startActivity(intent);
            Toast.makeText(getContext(), "Thêm Vé tàu", Toast.LENGTH_SHORT).show();
            bottomSheetDialog.dismiss();
        });

        bottomSheetDialog.setContentView(sheetView);
        bottomSheetDialog.show();
    }

    private void resetTabs() {
        int unselectedColor = android.graphics.Color.parseColor("#718096");
        tabTour.setBackgroundResource(R.drawable.bg_tab_unselected);
        tabTour.setTextColor(unselectedColor);
        tabHotel.setBackgroundResource(R.drawable.bg_tab_unselected);
        tabHotel.setTextColor(unselectedColor);
        tabFlight.setBackgroundResource(R.drawable.bg_tab_unselected);
        tabFlight.setTextColor(unselectedColor);
        tabTrain.setBackgroundResource(R.drawable.bg_tab_unselected);
        tabTrain.setTextColor(unselectedColor);
    }

    @Override
    public void onResume() {
        super.onResume();
        refreshData();
    }

    private void refreshData() {
        allServices.clear();
        new Thread(() -> {
            loadMockData(); // Vẫn giữ lại dữ liệu mẫu nếu cần
            loadDataFromDatabase();
            
            if (getActivity() != null) {
                getActivity().runOnUiThread(() -> {
                    filterServices(currentFilter);
                });
            }
        }).start();
    }

    private void loadDataFromDatabase() {
        // Load Flights
        List<Flight> flights = dbHelper.getAllFlights();
        for (Flight f : flights) {
            allServices.add(new AdminService(
                    f.getId(),
                    f.getAirlineName() + " " + f.getId(),
                    f.getAirlineName(),
                    f.getPrice(),
                    0, // current slots
                    180, // max slots giả định
                    "FLIGHT",
                    "",
                    true
            ));
        }
        
        // Load Hotels
        List<Hotel> hotels = dbHelper.getAllHotels();
        for (Hotel h : hotels) {
            allServices.add(new AdminService(
                    h.getId(),
                    h.getName(),
                    h.getAddress(),
                    h.getPrice(),
                    0,
                    50,
                    "HOTEL",
                    h.getImage(),
                    true
            ));
        }

        // Load Tours (Activities)
        List<Activity> activities = dbHelper.getAllActivities();
        for (Activity a : activities) {
            allServices.add(new AdminService(
                    a.getId(),
                    a.getName(),
                    a.getCategory(),
                    a.getPrice(),
                    0,
                    a.getReviewCount(),
                    "TOUR",
                    a.getImage(),
                    true
            ));
        }

        // Load Trains
        List<Train> trains = dbHelper.getAllTrains();
        for (Train t : trains) {
            allServices.add(new AdminService(
                    String.valueOf(t.getId()),
                    t.getType(),
                    t.getName(),
                    t.getPrice(),
                    0,
                    t.getAvailableSeats(),
                    "TRAIN",
                    "",
                    t.isActive()
            ));
        }
    }

    private void filterServices(String type) {
        currentFilter = type;
        List<AdminService> filtered = allServices.stream()
                .filter(s -> s.getType().equals(type))
                .collect(Collectors.toList());
        adapter.updateData(filtered);
    }

    private void loadMockData() {
        // Mock data removed
    }
}
