package com.example.btldulichmobile;

import android.graphics.Typeface;
import android.view.View;
import android.widget.TextView;
import android.widget.Toast;
import androidx.activity.EdgeToEdge;
import androidx.annotation.IdRes;
import androidx.annotation.LayoutRes;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public abstract class BaseEdgeToEdgeActivity extends AppCompatActivity {

    protected void initScreen(@LayoutRes int layoutResId, @IdRes int rootId) {
        EdgeToEdge.enable(this);
        setContentView(layoutResId);
        View root = findViewById(rootId);
        ViewCompat.setOnApplyWindowInsetsListener(root, (view, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            view.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }

    protected void setupBackButton(@IdRes int backButtonId) {
        View backButton = findViewById(backButtonId);
        if (backButton != null) {
            backButton.setOnClickListener(v -> getOnBackPressedDispatcher().onBackPressed());
        }
    }

    protected void bindToast(@IdRes int viewId, String message) {
        View target = findViewById(viewId);
        if (target != null) {
            target.setOnClickListener(v -> showToast(message));
        }
    }

    protected void showToast(String message) {
        Toast.makeText(this, message, Toast.LENGTH_SHORT).show();
    }

    protected void selectChip(TextView selectedChip, TextView[] chips) {
        for (TextView chip : chips) {
            boolean isSelected = chip == selectedChip;
            chip.setBackgroundResource(isSelected ? R.drawable.bg_chip_selected : R.drawable.bg_chip_unselected);
            chip.setTextColor(ContextCompat.getColor(this, isSelected ? R.color.white : R.color.traveloka_blue_dark));
            chip.setTypeface(Typeface.DEFAULT, isSelected ? Typeface.BOLD : Typeface.NORMAL);
        }
    }

    protected void selectUnderlineTab(int selectedIndex, TextView[] labels, View[] indicators) {
        for (int i = 0; i < labels.length; i++) {
            boolean isSelected = i == selectedIndex;
            labels[i].setTextColor(ContextCompat.getColor(
                    this,
                    isSelected ? R.color.traveloka_blue_dark : R.color.traveloka_text_secondary
            ));
            labels[i].setTypeface(Typeface.DEFAULT, isSelected ? Typeface.BOLD : Typeface.NORMAL);
            indicators[i].setVisibility(isSelected ? View.VISIBLE : View.INVISIBLE);
        }
    }
}
