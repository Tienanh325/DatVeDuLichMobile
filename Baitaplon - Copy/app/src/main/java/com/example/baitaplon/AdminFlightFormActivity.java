package com.example.baitaplon;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.text.Editable;
import android.text.TextWatcher;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import android.content.res.ColorStateList;
import android.graphics.Color;
import androidx.appcompat.app.AppCompatActivity;
import com.example.baitaplon.database.DatabaseHelper;
import com.example.baitaplon.models.AdminService;
import com.example.baitaplon.models.Flight;
import com.google.android.material.switchmaterial.SwitchMaterial;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

public class AdminFlightFormActivity extends AppCompatActivity {

    private TextView tvFormTitle;
    private EditText etAirline, etFlightNumber, etTotalSeats, etDeparture, etArrival;
    private EditText tvDepartureTime, tvArrivalTime;
    private EditText etSeatClass, etTicketPrice;
    private TextView btnSave;
    private SwitchMaterial swStatus;
    
    private AdminService editingService;
    private boolean isEditMode = false;
    private DatabaseHelper dbHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_admin_flight_form);

        dbHelper = DatabaseHelper.getInstance(this);
        initViews();
        setupFlightNumberFormatting();
        setupStatusSwitch();
        checkIntentData();

        findViewById(R.id.btnBack).setOnClickListener(v -> finish());
        btnSave.setOnClickListener(v -> handleSave());
    }

    private void initViews() {
        tvFormTitle = findViewById(R.id.tvFormTitle);
        etAirline = findViewById(R.id.etAirline);
        etFlightNumber = findViewById(R.id.etFlightNumber);
        etTotalSeats = findViewById(R.id.etTotalSeats);
        etDeparture = findViewById(R.id.etDeparture);
        etArrival = findViewById(R.id.etArrival);
        tvDepartureTime = findViewById(R.id.tvDepartureTime);
        tvArrivalTime = findViewById(R.id.tvArrivalTime);
        etSeatClass = findViewById(R.id.etSeatClass);
        etTicketPrice = findViewById(R.id.etTicketPrice);
        swStatus = findViewById(R.id.swStatus);
        btnSave = findViewById(R.id.btnSave);
    }

    private void setupFlightNumberFormatting() {
        etFlightNumber.addTextChangedListener(new TextWatcher() {
            private boolean isFormatting = false;
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {}

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {}

            @Override
            public void afterTextChanged(Editable s) {
                if (isFormatting) return;
                isFormatting = true;

                String input = s.toString().toUpperCase().replaceAll("[^A-Z0-9]", "");
                StringBuilder formatted = new StringBuilder();
                
                for (int i = 0; i < input.length(); i++) {
                    formatted.append(input.charAt(i));
                    if (i == 1 && input.length() > 2) {
                        formatted.append("-");
                    }
                }
                
                if (formatted.length() > 6) { 
                    formatted.setLength(6);
                }

                etFlightNumber.setText(formatted.toString());
                etFlightNumber.setSelection(etFlightNumber.getText().length());
                isFormatting = false;
            }
        });

        TextWatcher dateTimeWatcher = new TextWatcher() {
            private boolean isFormatting = false;
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {}
            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {}
            @Override
            public void afterTextChanged(Editable s) {
                if (isFormatting) return;
                isFormatting = true;

                String input = s.toString().replaceAll("[^0-9]", "");
                StringBuilder formatted = new StringBuilder();
                
                for (int i = 0; i < input.length(); i++) {
                    if (i == 2 || i == 4) formatted.append("/");
                    if (i == 8) formatted.append(" ");
                    if (i == 10) formatted.append(":");
                    formatted.append(input.charAt(i));
                }

                if (formatted.length() > 16) formatted.setLength(16); 

                // Giữ vị trí con trỏ
                int selection = etFlightNumber.getSelectionStart(); // This was intended for the other fields, fixing logic below
                
                s.replace(0, s.length(), formatted.toString());
                isFormatting = false;
            }
        };

        tvDepartureTime.addTextChangedListener(new TextWatcher() {
            private boolean isFormatting = false;
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {}
            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {}
            @Override
            public void afterTextChanged(Editable s) {
                if (isFormatting) return;
                isFormatting = true;
                String input = s.toString().replaceAll("[^0-9]", "");
                StringBuilder formatted = new StringBuilder();
                for (int i = 0; i < input.length(); i++) {
                    if (i == 2 || i == 4) formatted.append("/");
                    if (i == 8) formatted.append(" ");
                    if (i == 10) formatted.append(":");
                    formatted.append(input.charAt(i));
                }
                if (formatted.length() > 16) formatted.setLength(16);
                tvDepartureTime.setText(formatted.toString());
                tvDepartureTime.setSelection(tvDepartureTime.getText().length());
                isFormatting = false;
            }
        });

        tvArrivalTime.addTextChangedListener(new TextWatcher() {
            private boolean isFormatting = false;
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {}
            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {}
            @Override
            public void afterTextChanged(Editable s) {
                if (isFormatting) return;
                isFormatting = true;
                String input = s.toString().replaceAll("[^0-9]", "");
                StringBuilder formatted = new StringBuilder();
                for (int i = 0; i < input.length(); i++) {
                    if (i == 2 || i == 4) formatted.append("/");
                    if (i == 8) formatted.append(" ");
                    if (i == 10) formatted.append(":");
                    formatted.append(input.charAt(i));
                }
                if (formatted.length() > 16) formatted.setLength(16);
                tvArrivalTime.setText(formatted.toString());
                tvArrivalTime.setSelection(tvArrivalTime.getText().length());
                isFormatting = false;
            }
        });
    }

    private void setupStatusSwitch() {
        swStatus.setOnCheckedChangeListener((buttonView, isChecked) -> {
            if (isChecked) {
                swStatus.setThumbTintList(ColorStateList.valueOf(Color.parseColor("#C6E6D7")));
                swStatus.setTrackTintList(ColorStateList.valueOf(Color.parseColor("#2ECC71"))); // traveloka_green logic
            } else {
                swStatus.setThumbTintList(ColorStateList.valueOf(Color.GRAY));
                swStatus.setTrackTintList(ColorStateList.valueOf(Color.LTGRAY));
            }
        });
        // Initial state
        if (!swStatus.isChecked()) {
            swStatus.setThumbTintList(ColorStateList.valueOf(Color.GRAY));
            swStatus.setTrackTintList(ColorStateList.valueOf(Color.LTGRAY));
        }
    }

    private void checkIntentData() {
        Intent intent = getIntent();
        if (intent != null && intent.hasExtra("SERVICE_DATA")) {
            editingService = (AdminService) intent.getSerializableExtra("SERVICE_DATA");
            isEditMode = true;
            tvFormTitle.setText("Sửa vé máy bay");
            populateData();
        } else {
            isEditMode = false;
            tvFormTitle.setText("Thêm Vé Máy Bay");
        }
    }

    private void populateData() {
        if (editingService != null) {
            Flight flight = dbHelper.getFlightById(editingService.getId());
            if (flight != null) {
                etAirline.setText(flight.getAirlineName());
                etFlightNumber.setText(flight.getId());
                etDeparture.setText(flight.getDepartureCity());
                etArrival.setText(flight.getArrivalCity());
                tvDepartureTime.setText(flight.getDepartureTime());
                tvArrivalTime.setText(flight.getArrivalTime());
                etTicketPrice.setText(String.valueOf((int) flight.getPrice()));
                etTotalSeats.setText("180"); // Mặc định
                etSeatClass.setText("Economy"); // Mặc định
            } else {
                etAirline.setText(editingService.getSupplier());
                etFlightNumber.setText(editingService.getName());
            }
            swStatus.setChecked(editingService.isActive());
        }
    }

    private void handleSave() {
        String airline = etAirline.getText().toString().trim();
        String flightNum = etFlightNumber.getText().toString().trim();
        String totalSeats = etTotalSeats.getText().toString().trim();
        String departure = etDeparture.getText().toString().trim();
        String arrival = etArrival.getText().toString().trim();
        String depTimeStr = tvDepartureTime.getText().toString().trim();
        String arrTimeStr = tvArrivalTime.getText().toString().trim();
        String seatClass = etSeatClass.getText().toString().trim();
        String priceStr = etTicketPrice.getText().toString().trim();

        if (airline.isEmpty() || flightNum.isEmpty() || totalSeats.isEmpty() || 
            departure.isEmpty() || arrival.isEmpty() || depTimeStr.isEmpty() || 
            arrTimeStr.isEmpty() || seatClass.isEmpty() || priceStr.isEmpty()) {
            Toast.makeText(this, "Vui lòng nhập đầy đủ thông tin", Toast.LENGTH_SHORT).show();
            return;
        }

        // Validate Flight Number (2 letters - 3 numbers)
        if (!flightNum.matches("^[A-Z]{2}-[0-9]{3}$")) {
            etFlightNumber.setError("Số hiệu phải có 2 chữ hoa và 3 số (VD: VN-123)");
            return;
        }

        // Validate Dates
        SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy HH:mm", Locale.getDefault());
        try {
            Date depTime = sdf.parse(depTimeStr);
            Date arrTime = sdf.parse(arrTimeStr);

            if (arrTime.before(depTime)) {
                tvArrivalTime.setError("Thời gian đến phải lớn hơn thời gian đi");
                Toast.makeText(this, "Thời gian đến không hợp lệ", Toast.LENGTH_SHORT).show();
                return;
            }
        } catch (ParseException e) {
            Toast.makeText(this, "Định dạng thời gian: dd/MM/yyyy HH:mm", Toast.LENGTH_SHORT).show();
            return;
        }

        // Save to SQLite
        Flight flight = new Flight();
        flight.setId(flightNum);
        flight.setAirlineName(airline);
        flight.setDepartureCity(departure);
        flight.setArrivalCity(arrival);
        flight.setDepartureTime(depTimeStr);
        flight.setArrivalTime(arrTimeStr);
        flight.setPrice(Double.parseDouble(priceStr));
        flight.setOriginalPrice(Double.parseDouble(priceStr)); // Default original price
        flight.setDepartureDate(depTimeStr.split(" ")[0]); // Extra date field
        flight.setActive(swStatus.isChecked());
        
        dbHelper.insertFlight(flight);

        String msg = isEditMode ? "Đã cập nhật vé máy bay" : "Đã thêm vé máy bay mới";
        Toast.makeText(this, msg, Toast.LENGTH_SHORT).show();
        
        setResult(RESULT_OK);
        finish();
    }
}
