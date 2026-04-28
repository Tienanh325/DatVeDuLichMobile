package com.example.baitaplon;

import android.app.DatePickerDialog;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.ArrayAdapter;
import android.text.Editable;
import android.text.TextWatcher;
import android.widget.AutoCompleteTextView;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

import com.example.baitaplon.database.DatabaseHelper;
import com.example.baitaplon.models.Activity;
import com.example.baitaplon.models.AdminService;
import com.google.android.material.switchmaterial.SwitchMaterial;
import java.util.Calendar;

public class AdminTourFormActivity extends AppCompatActivity {

    private TextView tvFormTitle;
    private EditText etTourName, etTourCode, etDeparture, etDestination, etDescription, etIncludes, etExcludes, etStartDate, etEndDate, etTourPrice, etTourSlots, etTourTypeManual;
    private TextView btnSave;
    private SwitchMaterial swStatus;
    private DatabaseHelper dbHelper;
    
    private AdminService editingService;
    private boolean isEditMode = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_admin_tour_form);

        dbHelper = DatabaseHelper.getInstance(this);
        initViews();
        setupDateFormatting();
        checkIntentData();

        findViewById(R.id.btnBack).setOnClickListener(v -> finish());
        btnSave.setOnClickListener(v -> handleSave());
    }

    private void initViews() {
        tvFormTitle = findViewById(R.id.tvFormTitle);
        etTourName = findViewById(R.id.etTourName);
        etTourCode = findViewById(R.id.etTourCode);
        etDeparture = findViewById(R.id.etDeparture);
        etDestination = findViewById(R.id.etDestination);
        etDescription = findViewById(R.id.etDescription);
        etIncludes = findViewById(R.id.etIncludes);
        etExcludes = findViewById(R.id.etExcludes);
        etStartDate = findViewById(R.id.etStartDate);
        etEndDate = findViewById(R.id.etEndDate);
        
        // Cần ánh xạ thêm các ô giá và chỗ trống trong layout (vì hiện tại đang nằm trong LinearLayout con)
        // Lưu ý: Trong XML hiện tại các EditText này chưa có ID, tôi sẽ giả định IDs nếu bạn cập nhật XML hoặc tìm theo cấu trúc
        // Để an toàn, tôi sẽ sửa layout XML để thêm IDs cho các ô này.
        // Tạm thời lấy các IDs mà tôi sẽ thêm vào XML
        etTourTypeManual = findViewById(R.id.etTourTypeManual);
        etTourPrice = findViewById(R.id.etTourPrice);
        etTourSlots = findViewById(R.id.etTourSlots);

        swStatus = findViewById(R.id.swStatus);
        btnSave = findViewById(R.id.btnSave);
    }

    private void setupDateFormatting() {
        setupDateInput(etStartDate);
        setupDateInput(etEndDate);
    }

    private void setupDateInput(EditText editText) {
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
                    formatted.append(input.charAt(i));
                }

                if (formatted.length() > 10) formatted.setLength(10);

                editText.setText(formatted.toString());
                editText.setSelection(editText.getText().length());
                isFormatting = false;
            }
        });

        // Hỗ trợ chọn ngày bằng Dialog để tránh nhập sai
        editText.setFocusable(true);
        editText.setLongClickable(false);
        editText.setOnClickListener(v -> {
            Calendar calendar = Calendar.getInstance();
            int year = calendar.get(Calendar.YEAR);
            int month = calendar.get(Calendar.MONTH);
            int day = calendar.get(Calendar.DAY_OF_MONTH);

            DatePickerDialog datePickerDialog = new DatePickerDialog(this,
                    (view, year1, month1, dayOfMonth) -> {
                        String date = String.format(java.util.Locale.getDefault(), "%02d/%02d/%d", dayOfMonth, month1 + 1, year1);
                        editText.setText(date);
                    }, year, month, day);
            datePickerDialog.show();
        });
    }

    private void checkIntentData() {
        Intent intent = getIntent();
        if (intent != null && intent.hasExtra("SERVICE_DATA")) {
            editingService = (AdminService) intent.getSerializableExtra("SERVICE_DATA");
            isEditMode = true;
            populateData();
        } else {
            isEditMode = false;
            tvFormTitle.setText("Thêm Vé Tour");
        }
    }

    private void populateData() {
        if (editingService != null) {
            tvFormTitle.setText("Chỉnh sửa #" + editingService.getId());
            etTourCode.setText(editingService.getId());
            etTourCode.setEnabled(false); // Không cho sửa ID
            
            // Tìm Activity trong DB để lấy full data
            Activity activity = dbHelper.getActivityById(editingService.getId());
            if (activity != null) {
                etTourName.setText(activity.getName());
                etDeparture.setText(activity.getLocation());
                etDestination.setText(activity.getLocation());
                etDescription.setText(activity.getDescription());
                etTourTypeManual.setText(activity.getCategory());
                etTourPrice.setText(String.valueOf((int)activity.getPrice()));
                etTourSlots.setText(String.valueOf(activity.getReviewCount())); 
                swStatus.setChecked(activity.isActive());
                // Mock dates for now
                etStartDate.setText("01/01/2024");
                etEndDate.setText("05/01/2024");
            } else {
                etTourName.setText(editingService.getName());
                swStatus.setChecked(editingService.isActive());
            }
        }
    }

    private void handleSave() {
        String name = etTourName.getText().toString().trim();
        String code = etTourCode.getText().toString().trim();
        String type = etTourTypeManual.getText().toString().trim();
        String departure = etDeparture.getText().toString().trim();
        String destination = etDestination.getText().toString().trim();
        String desc = etDescription.getText().toString().trim();
        String startDate = etStartDate.getText().toString().trim();
        String endDate = etEndDate.getText().toString().trim();
        String priceStr = etTourPrice.getText().toString().trim();
        String slotsStr = etTourSlots.getText().toString().trim();
        boolean isActive = swStatus.isChecked();

        if (name.isEmpty() || code.isEmpty() || type.isEmpty() || departure.isEmpty() || 
            destination.isEmpty() || startDate.contains("D") || endDate.contains("D") || 
            priceStr.isEmpty() || slotsStr.isEmpty()) {
            Toast.makeText(this, "Vui lòng nhập đầy đủ và đúng định dạng", Toast.LENGTH_SHORT).show();
            return;
        }

        Activity activity = new Activity();
        activity.setId(code);
        activity.setName(name);
        activity.setLocation(destination);
        activity.setDescription(desc);
        activity.setCategory(type);
        activity.setPrice(Double.parseDouble(priceStr));
        activity.setOriginalPrice(Double.parseDouble(priceStr) * 1.2);
        activity.setDiscount(20);
        activity.setDuration("5 ngày"); // Giả định
        activity.setRating(5.0);
        activity.setReviewCount(Integer.parseInt(slotsStr));
        activity.setActive(isActive);

        Log.d("AdminTourForm", "Saving Activity: " + activity.toString());

        dbHelper.insertActivity(activity);

        setResult(RESULT_OK);
        Toast.makeText(this, isEditMode ? "Đã cập nhật tour" : "Đã thêm tour mới", Toast.LENGTH_SHORT).show();
        finish();
    }
}
