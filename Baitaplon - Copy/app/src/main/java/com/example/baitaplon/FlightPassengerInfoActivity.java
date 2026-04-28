package com.example.baitaplon;

import android.app.DatePickerDialog;
import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.util.Patterns;
import android.view.View;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;
import androidx.annotation.Nullable;
import com.example.baitaplon.utils.TravelFormatUtils;
import com.google.android.material.switchmaterial.SwitchMaterial;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;

public class FlightPassengerInfoActivity extends BaseEdgeToEdgeActivity {

    private double basePrice;
    private double currentTotal;
    private double baggagePrice = 450000;
    private double insurancePrice = 120000;
    
    private TextView tvTotalPrice;
    private SwitchMaterial switchBaggage;
    private SwitchMaterial switchInsurance;
    
    private EditText etEmail, etPhone;
    private TextView tvErrorEmail, tvErrorPhone;
    private final List<PassengerViewHolder> passengerViews = new ArrayList<>();

    private static class PassengerViewHolder {
        EditText etName, etDob, etId;
        TextView tvErrorName, tvErrorDob, tvErrorId;
    }

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        initScreen(R.layout.activity_flight_passenger_info, R.id.passengerInfoRoot);
        setupBackButton(R.id.passengerInfoBack);

        basePrice = getIntent().getDoubleExtra("price", 0);
        currentTotal = basePrice;

        tvTotalPrice = findViewById(R.id.tvBottomTotalPrice);
        switchBaggage = findViewById(R.id.switchBaggage);
        switchInsurance = findViewById(R.id.switchInsurance);
        
        etEmail = findViewById(R.id.etEmail);
        etPhone = findViewById(R.id.etPhone);
        tvErrorEmail = findViewById(R.id.tvErrorEmail);
        tvErrorPhone = findViewById(R.id.tvErrorPhone);

        setupPassengerForms();
        setupAddons();
        setupRealTimeValidation();
        updatePrice();

        findViewById(R.id.btnContinue).setOnClickListener(v -> {
            if (validateInfo()) {
                Intent intent = new Intent(this, FlightCheckoutActivity.class);
                intent.putExtra("price", currentTotal);
                intent.putExtra("route", getIntent().getStringExtra("route"));
                startActivity(intent);
            }
        });
    }

    private void setupRealTimeValidation() {
        etEmail.addTextChangedListener(new SimpleTextWatcher() {
            @Override
            public void afterTextChanged(Editable s) {
                String email = s.toString().trim();
                if (!email.isEmpty() && Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
                    tvErrorEmail.setVisibility(View.GONE);
                }
            }
        });

        etPhone.addTextChangedListener(new SimpleTextWatcher() {
            @Override
            public void afterTextChanged(Editable s) {
                if (!s.toString().trim().isEmpty()) {
                    tvErrorPhone.setVisibility(View.GONE);
                }
            }
        });
    }

    private void setupPassengerForms() {
        LinearLayout container = findViewById(R.id.passengerListContainer);
        int count = getIntent().getIntExtra("passenger_count", 1);
        passengerViews.clear();
        
        for (int i = 1; i <= count; i++) {
            View formView = getLayoutInflater().inflate(R.layout.item_flight_passenger_form, container, false);
            TextView tvTitle = formView.findViewById(R.id.tvPassengerTitle);
            tvTitle.setText("Hành khách " + i + " (Người lớn)");
            
            LinearLayout.LayoutParams params = (LinearLayout.LayoutParams) formView.getLayoutParams();
            params.topMargin = (int) (16 * getResources().getDisplayMetrics().density);
            formView.setLayoutParams(params);
            
            PassengerViewHolder holder = new PassengerViewHolder();
            holder.etName = formView.findViewById(R.id.etPassengerName);
            holder.etDob = formView.findViewById(R.id.etPassengerDob);
            holder.etId = formView.findViewById(R.id.etPassengerId);
            holder.tvErrorName = formView.findViewById(R.id.tvErrorName);
            holder.tvErrorDob = formView.findViewById(R.id.tvErrorDob);
            holder.tvErrorId = formView.findViewById(R.id.tvErrorId);
            
            holder.etDob.setFocusable(false);
            holder.etDob.setOnClickListener(v -> showDatePicker(holder.etDob, holder.tvErrorDob));
            
            holder.etName.addTextChangedListener(new SimpleTextWatcher() {
                @Override
                public void afterTextChanged(Editable s) {
                    if (!s.toString().trim().isEmpty()) holder.tvErrorName.setVisibility(View.GONE);
                }
            });
            holder.etId.addTextChangedListener(new SimpleTextWatcher() {
                @Override
                public void afterTextChanged(Editable s) {
                    if (!s.toString().trim().isEmpty()) holder.tvErrorId.setVisibility(View.GONE);
                }
            });

            passengerViews.add(holder);
            container.addView(formView, i);
        }
    }

    private void showDatePicker(EditText editText, TextView errorView) {
        Calendar calendar = Calendar.getInstance();
        new DatePickerDialog(this, (view, year, month, dayOfMonth) -> {
            Calendar selected = Calendar.getInstance();
            selected.set(year, month, dayOfMonth);

            // Tính tuổi
            Calendar today = Calendar.getInstance();
            int age = today.get(Calendar.YEAR) - selected.get(Calendar.YEAR);
            if (today.get(Calendar.DAY_OF_YEAR) < selected.get(Calendar.DAY_OF_YEAR)) {
                age--; // chưa tới sinh nhật năm nay
            }

            // Ràng buộc: vé người lớn >= 12 tuổi
            if (age < 12) {
                errorView.setVisibility(View.VISIBLE);
                errorView.setText("Ngày sinh không hợp lệ. Hành khách người lớn phải từ 12 tuổi trở lên.");
                editText.setText(""); // reset
            } else {
                String date = String.format("%02d/%02d/%04d", dayOfMonth, month + 1, year);
                editText.setText(date);
                if (errorView != null) errorView.setVisibility(View.GONE);
            }
        }, calendar.get(Calendar.YEAR), calendar.get(Calendar.MONTH), calendar.get(Calendar.DAY_OF_MONTH)).show();
    }


    private boolean validateInfo() {
        boolean isValid = true;

        // Validate Contact
        String email = etEmail.getText().toString().trim();
        if (email.isEmpty() || !email.matches("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$")) {
            tvErrorEmail.setVisibility(View.VISIBLE);
            tvErrorEmail.setText(email.isEmpty() ? "Vui lòng nhập email !" : "Email không hợp lệ (ví dụ: ten@gmail.com)");
            isValid = false;
        }

        String phone = etPhone.getText().toString().trim();
        if (phone.isEmpty() || !phone.matches("^0[3|5|7|8|9]\\d{8}$")) {
            tvErrorPhone.setVisibility(View.VISIBLE);
            tvErrorPhone.setText(phone.isEmpty() ? "Vui lòng nhập số điện thoại !" : "Số điện thoại không hợp lệ (10 số, bắt đầu bằng 0)");
            isValid = false;
        }

        // Validate Passengers
        for (PassengerViewHolder holder : passengerViews) {
            String fullName = holder.etName.getText().toString().trim();
            String dob = holder.etDob.getText().toString().trim();
            String passport = holder.etId.getText().toString().trim();

            if (fullName.isEmpty()) {
                holder.tvErrorName.setVisibility(View.VISIBLE);
                holder.tvErrorName.setText("Vui lòng nhập họ và tên");
                isValid = false;
            }

            if (dob.isEmpty()) {
                holder.tvErrorDob.setVisibility(View.VISIBLE);
                holder.tvErrorDob.setText("Vui lòng chọn ngày sinh");
                isValid = false;
            }

            if (passport.isEmpty() || !passport.matches("^[A-Z]\\d{7,8}$")) {
                holder.tvErrorId.setVisibility(View.VISIBLE);
                holder.tvErrorId.setText(passport.isEmpty() ? "Vui lòng nhập số hộ chiếu !" : "Số hộ chiếu không hợp lệ (ví dụ: B1234567)");
                isValid = false;
            }
        }

        if (!isValid) {
            Toast.makeText(this, "Vui lòng điền đầy đủ thông tin bắt buộc", Toast.LENGTH_SHORT).show();
        }
        return isValid;
    }


    private void setupAddons() {
        switchBaggage.setOnCheckedChangeListener((buttonView, isChecked) -> updatePrice());
        switchInsurance.setOnCheckedChangeListener((buttonView, isChecked) -> updatePrice());
    }

    private void updatePrice() {
        currentTotal = basePrice;
        if (switchBaggage.isChecked()) currentTotal += baggagePrice;
        if (switchInsurance.isChecked()) currentTotal += insurancePrice;
        tvTotalPrice.setText(TravelFormatUtils.formatCurrency(currentTotal));
    }

    private abstract static class SimpleTextWatcher implements TextWatcher {
        @Override public void beforeTextChanged(CharSequence s, int start, int count, int after) {}
        @Override public void onTextChanged(CharSequence s, int start, int before, int count) {}
        @Override public abstract void afterTextChanged(Editable s);
    }
}
