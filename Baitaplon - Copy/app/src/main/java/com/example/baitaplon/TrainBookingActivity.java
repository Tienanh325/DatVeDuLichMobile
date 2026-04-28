package com.example.baitaplon;

import android.content.Intent;
import android.os.Bundle;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import com.example.baitaplon.models.Train;

public class TrainBookingActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_train_booking);

        Train train = (Train) getIntent().getSerializableExtra("train");
        // passengerCount is now always 1 as per requirements
        int passengerCount = 1;

        Toolbar toolbar = findViewById(R.id.toolbarTrainBooking);
        toolbar.setNavigationOnClickListener(v -> finish());

        if (train != null) {
            ((TextView) findViewById(R.id.tvTrainBookingName)).setText("Tàu " + train.getType());
            ((TextView) findViewById(R.id.tvTrainBookingRoute)).setText(train.getDepartureStation() + " → " + train.getArrivalStation());
            // Total price for 1 passenger
            double totalPrice = train.getPrice();
            ((TextView) findViewById(R.id.tvTrainBookingTotal)).setText(String.format("%,.0f VND", totalPrice));
        }

        findViewById(R.id.btnProceedPayment).setOnClickListener(v -> {
            Intent intent = new Intent(this, TrainQRPaymentActivity.class);
            intent.putExtra("price", train != null ? train.getPrice() : 0);
            // Pass service details for database entry
            if (train != null) {
                intent.putExtra("service_name", "Tàu " + train.getType() + " (" + train.getDepartureStation() + " - " + train.getArrivalStation() + ")");
                intent.putExtra("service_type", "Train");
            }
            startActivity(intent);
        });
    }
}
