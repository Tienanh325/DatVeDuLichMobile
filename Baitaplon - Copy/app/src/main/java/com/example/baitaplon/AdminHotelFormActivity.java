package com.example.baitaplon;

import android.app.DatePickerDialog;
import android.app.TimePickerDialog;
import android.content.Intent;
import android.content.res.ColorStateList;
import android.graphics.Color;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.AutoCompleteTextView;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.example.baitaplon.database.DatabaseHelper;
import com.example.baitaplon.models.AdminService;
import com.example.baitaplon.models.Hotel;
import com.google.android.material.switchmaterial.SwitchMaterial;
import java.util.Calendar;
import java.util.Locale;

public class AdminHotelFormActivity extends AppCompatActivity {

    private TextView tvFormTitle;
    private EditText etHotelName, etAddress, etDescription, etAmenities;
    private AutoCompleteTextView etStarRating;
    private EditText etCheckIn, etCheckOut;
    private TextView btnSave;
    private SwitchMaterial swStatus;
    private DatabaseHelper dbHelper;
    
    private AdminService editingService;
    private boolean isEditMode = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_admin_hotel_form);

        dbHelper = DatabaseHelper.getInstance(this);
        initViews();
        setupDropdowns();
        setupDateTimePickers();
        setupStatusSwitch();
        checkIntentData();

        findViewById(R.id.btnBack).setOnClickListener(v -> finish());
        btnSave.setOnClickListener(v -> handleSave());
    }

    private void initViews() {
        tvFormTitle = findViewById(R.id.tvFormTitle);
        etHotelName = findViewById(R.id.etHotelName);
        etAddress = findViewById(R.id.etAddress);
        etStarRating = findViewById(R.id.etStarRating);
        etDescription = findViewById(R.id.etDescription);
        etAmenities = findViewById(R.id.etAmenities);
        etCheckIn = findViewById(R.id.etCheckIn);
        etCheckOut = findViewById(R.id.etCheckOut);
        swStatus = findViewById(R.id.swStatus);
        btnSave = findViewById(R.id.btnSave);
    }

    private void setupDropdowns() {
        String[] starOptions = {"1 sao", "2 sao", "3 sao", "4 sao", "5 sao"};
        ArrayAdapter<String> adapter = new ArrayAdapter<>(this, android.R.layout.simple_dropdown_item_1line, starOptions);
        etStarRating.setAdapter(adapter);
    }

    private void setupDateTimePickers() {
        setupDateTimeWatcher(etCheckIn);
        setupDateTimeWatcher(etCheckOut);

        etCheckIn.setOnClickListener(v -> showDateTimePicker(etCheckIn));
        etCheckOut.setOnClickListener(v -> showDateTimePicker(etCheckOut));
    }

    private void setupDateTimeWatcher(EditText editText) {
        editText.addTextChangedListener(new TextWatcher() {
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

                editText.setText(formatted.toString());
                editText.setSelection(editText.getText().length());
                isFormatting = false;
            }
        });
    }

    private void showDateTimePicker(EditText editText) {
        Calendar calendar = Calendar.getInstance();
        new DatePickerDialog(this, (view, year, month, dayOfMonth) -> {
            new TimePickerDialog(this, (view1, hourOfDay, minute) -> {
                String dateTime = String.format(Locale.getDefault(), "%02d/%02d/%d %02d:%02d", 
                        dayOfMonth, month + 1, year, hourOfDay, minute);
                editText.setText(dateTime);
            }, calendar.get(Calendar.HOUR_OF_DAY), calendar.get(Calendar.MINUTE), true).show();
        }, calendar.get(Calendar.YEAR), calendar.get(Calendar.MONTH), calendar.get(Calendar.DAY_OF_MONTH)).show();
    }

    private void setupStatusSwitch() {
        swStatus.setOnCheckedChangeListener((buttonView, isChecked) -> {
            updateSwitchColors(isChecked);
        });
        updateSwitchColors(swStatus.isChecked());
    }

    private void updateSwitchColors(boolean isChecked) {
        if (isChecked) {
            swStatus.setThumbTintList(ColorStateList.valueOf(Color.parseColor("#2ECC71")));
            swStatus.setTrackTintList(ColorStateList.valueOf(Color.parseColor("#C6E6D7")));
        } else {
            swStatus.setThumbTintList(ColorStateList.valueOf(Color.GRAY));
            swStatus.setTrackTintList(ColorStateList.valueOf(Color.LTGRAY));
        }
    }

    private void checkIntentData() {
        Intent intent = getIntent();
        if (intent != null && intent.hasExtra("SERVICE_DATA")) {
            editingService = (AdminService) intent.getSerializableExtra("SERVICE_DATA");
            isEditMode = true;
            tvFormTitle.setText("Sửa Khách sạn");
            populateData();
        } else {
            isEditMode = false;
            tvFormTitle.setText("Thêm Khách sạn");
        }
    }

    private void populateData() {
        if (editingService != null) {
            Hotel hotel = dbHelper.getHotelById(editingService.getId());
            if (hotel != null) {
                etHotelName.setText(hotel.getName());
                etAddress.setText(hotel.getAddress());
                etDescription.setText(hotel.getDescription());
                etStarRating.setText(hotel.getRating() + " sao", false);
                EditText etPrice = findViewById(R.id.etHotelPrice);
                if (etPrice != null) etPrice.setText(String.valueOf((int)hotel.getPrice()));
                // Mock amenities and times if not in DB yet
                etAmenities.setText("Hồ bơi, Wifi, Buffet");
                etCheckIn.setText("10/10/2023 14:00");
                etCheckOut.setText("11/10/2023 12:00");
            } else {
                etHotelName.setText(editingService.getName());
            }
            swStatus.setChecked(editingService.isActive());
            updateSwitchColors(editingService.isActive());
        }
    }

    private void handleSave() {
        String name = etHotelName.getText().toString().trim();
        String address = etAddress.getText().toString().trim();
        String star = etStarRating.getText().toString().trim();
        String desc = etDescription.getText().toString().trim();
        String amenities = etAmenities.getText().toString().trim();
        String checkIn = etCheckIn.getText().toString().trim();
        String checkOut = etCheckOut.getText().toString().trim();
        boolean status = swStatus.isChecked();


        if (name.isEmpty() || address.isEmpty() || star.isEmpty() || 
            checkIn.length() < 16 || checkOut.length() < 16) {
            Toast.makeText(this, "Vui lòng nhập đủ thông tin và đúng định dạng ngày giờ", Toast.LENGTH_SHORT).show();
            return;
        }

        Hotel hotel = new Hotel();
        hotel.setId(isEditMode ? editingService.getId() : "HOTEL_" + System.currentTimeMillis());
        hotel.setName(name);
        hotel.setAddress(address);
        hotel.setLocation(address.contains(",") ? address.split(",")[address.split(",").length-1].trim() : address);
        hotel.setDescription(desc);
        hotel.setRating(Double.parseDouble(star.split(" ")[0]));
        
        // Cố định giá giả định hoặc lấy từ input nếu có
        double price = 1500000;
        try {
             // Thử tìm EditText giá nếu có (trong code trước tôi có nhắc đến việc thêm ID)
             EditText etPrice = findViewById(R.id.etHotelPrice); 
             if (etPrice != null) price = Double.parseDouble(etPrice.getText().toString());
        } catch (Exception e) {}
        
        hotel.setPrice(price);
        hotel.setOriginalPrice(price * 1.2);
        hotel.setDiscount(20);
        hotel.setReviewCount(100);
        hotel.setImage("ic_hotel_placeholder");
        hotel.setActive(status);


        dbHelper.insertHotel(hotel);

        Toast.makeText(this, isEditMode ? "Đã cập nhật khách sạn" : "Đã thêm khách sạn mới", Toast.LENGTH_SHORT).show();
        setResult(RESULT_OK);
        finish();
    }
}
