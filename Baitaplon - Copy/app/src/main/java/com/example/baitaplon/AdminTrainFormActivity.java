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
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.example.baitaplon.database.DatabaseHelper;
import com.example.baitaplon.models.AdminService;
import com.example.baitaplon.models.Train;
import com.google.android.material.switchmaterial.SwitchMaterial;
import java.util.Calendar;
import java.util.Locale;

public class AdminTrainFormActivity extends AppCompatActivity {

    private TextView tvFormTitle;
    private AutoCompleteTextView etTrainLine;
    private EditText etTrainNumber, etTotalSeats, etDepartureStation, etArrivalStation, etNotes;
    private EditText tvDepartureTime, tvArrivalTime, etSeatType, etSeatPrice, etSeatCount;
    private TextView btnSave;
    private SwitchMaterial swStatus;
    private DatabaseHelper dbHelper;

    private AdminService editingService;
    private boolean isEditMode = false;
    private int trainId = 0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_admin_train_form);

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
        etTrainLine = findViewById(R.id.etTrainLine);
        etTrainNumber = findViewById(R.id.etTrainNumber);
        etTotalSeats = findViewById(R.id.etTotalSeats);
        etDepartureStation = findViewById(R.id.etDepartureStation);
        etArrivalStation = findViewById(R.id.etArrivalStation);
        etNotes = findViewById(R.id.etNotes);
        tvDepartureTime = findViewById(R.id.tvDepartureTime);
        tvArrivalTime = findViewById(R.id.tvArrivalTime);
        etSeatType = findViewById(R.id.etSeatType);
        etSeatPrice = findViewById(R.id.etSeatPrice);
        etSeatCount = findViewById(R.id.etSeatCount);
        btnSave = findViewById(R.id.btnSave);
        swStatus = findViewById(R.id.swStatus);
    }

    private void setupDropdowns() {
        String[] lines = {"Đường sắt Việt Nam (VNR)", "Sapa Express", "Oriental Express"};
        ArrayAdapter<String> adapter = new ArrayAdapter<>(this, android.R.layout.simple_dropdown_item_1line, lines);
        etTrainLine.setAdapter(adapter);
    }

    private void setupDateTimePickers() {
        setupDateTimeWatcher(tvDepartureTime);
        setupDateTimeWatcher(tvArrivalTime);
    }

    private void setupDateTimeWatcher(EditText editText) {
        editText.addTextChangedListener(new TextWatcher() {
            private boolean isFormatting = false;

            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {
            }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
            }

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

    private void showDateTimePicker(TextView targetView) {
        Calendar calendar = Calendar.getInstance();
        new DatePickerDialog(this, (view, year, month, dayOfMonth) -> {
            new TimePickerDialog(this, (timeView, hourOfDay, minute) -> {
                String dateTime = String.format(Locale.getDefault(), "%02d/%02d/%04d %02d:%02d", 
                        dayOfMonth, month + 1, year, hourOfDay, minute);
                targetView.setText(dateTime);
            }, calendar.get(Calendar.HOUR_OF_DAY), calendar.get(Calendar.MINUTE), true).show();
        }, calendar.get(Calendar.YEAR), calendar.get(Calendar.MONTH), calendar.get(Calendar.DAY_OF_MONTH)).show();
    }

    private void setupStatusSwitch() {
        swStatus.setOnCheckedChangeListener((buttonView, isChecked) -> updateSwitchColors(isChecked));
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
            tvFormTitle.setText("Sửa vé tàu");
            try {
                trainId = Integer.parseInt(editingService.getId().replaceAll("[^0-9]", ""));
            } catch (Exception e) {
                trainId = 0;
            }
            populateData();
        } else {
            isEditMode = false;
            tvFormTitle.setText("Thêm Vé Tàu");
        }
    }

    private void populateData() {
        if (editingService != null) {
            Train train = dbHelper.getTrainById(trainId);
            if (train != null) {
                etTrainLine.setText(train.getName(), false);
                etTrainNumber.setText(train.getType());
                etTotalSeats.setText(String.valueOf(train.getAvailableSeats()));
                etDepartureStation.setText(train.getDepartureStation());
                etArrivalStation.setText(train.getArrivalStation());
                tvDepartureTime.setText(train.getDepartureTime());
                tvArrivalTime.setText(train.getArrivalTime());
                etSeatType.setText(train.getSeatType());
                etSeatPrice.setText(String.valueOf((int)train.getPrice()));
                etSeatCount.setText(String.valueOf(train.getAvailableSeats()));
                etNotes.setText(""); // Or some other field if available
                swStatus.setChecked(train.isActive());
                updateSwitchColors(train.isActive());
            } else {
                etTrainLine.setText(editingService.getSupplier(), false);
                etTrainNumber.setText(editingService.getName());
                etTotalSeats.setText(String.valueOf(editingService.getMaxSlots()));
                swStatus.setChecked(editingService.isActive());
                updateSwitchColors(editingService.isActive());
            }
        }
    }

    private void handleSave() {
        String line = etTrainLine.getText().toString().trim();
        String number = etTrainNumber.getText().toString().trim();
        String totalSeatsStr = etSeatCount.getText().toString().trim();
        String depStation = etDepartureStation.getText().toString().trim();
        String arrStation = etArrivalStation.getText().toString().trim();
        String depTime = tvDepartureTime.getText().toString().trim();
        String arrTime = tvArrivalTime.getText().toString().trim();
        String priceStr = etSeatPrice.getText().toString().trim();
        String seatType = etSeatType.getText().toString().trim();
        boolean status = swStatus.isChecked();

        if (line.isEmpty() || number.isEmpty() || totalSeatsStr.isEmpty() || 
            depStation.isEmpty() || arrStation.isEmpty() || 
            depTime.isEmpty() || arrTime.isEmpty() || priceStr.isEmpty()) {
            Toast.makeText(this, "Vui lòng nhập đầy đủ thông tin", Toast.LENGTH_SHORT).show();
            return;
        }

        Train t = new Train();
        if (isEditMode) t.setId(trainId);
        t.setName(line);
        t.setType(number);
        t.setAvailableSeats(Integer.parseInt(totalSeatsStr));
        t.setDepartureStation(depStation);
        t.setArrivalStation(arrStation);
        t.setDepartureTime(depTime);
        t.setArrivalTime(arrTime);
        t.setDuration("8h 00m"); // Could calculate this
        t.setPrice(Double.parseDouble(priceStr));
        t.setRating(4.5);
        t.setSeatType(seatType);
        t.setActive(status);

        if (isEditMode) {
            dbHelper.updateTrain(t);
            Toast.makeText(this, "Đã cập nhật vé tàu", Toast.LENGTH_SHORT).show();
        } else {
            dbHelper.insertTrain(t);
            Toast.makeText(this, "Đã thêm vé tàu mới", Toast.LENGTH_SHORT).show();
        }

        setResult(RESULT_OK);
        finish();
    }
}
