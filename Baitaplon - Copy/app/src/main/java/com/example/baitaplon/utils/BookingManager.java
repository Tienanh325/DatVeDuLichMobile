package com.example.baitaplon.utils;

import android.content.Context;
import android.content.SharedPreferences;
import com.example.baitaplon.models.Booking;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.List;

public class BookingManager {
    private static final String PREF_NAME = "bookings_pref";
    private static final String KEY_BOOKINGS = "bookings_list";
    private static BookingManager instance;
    private SharedPreferences sharedPreferences;
    private Gson gson;

    private BookingManager(Context context) {
        sharedPreferences = context.getApplicationContext().getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE);
        gson = new Gson();
    }

    public static synchronized BookingManager getInstance(Context context) {
        if (instance == null) {
            instance = new BookingManager(context);
        }
        return instance;
    }

    public void addBooking(Booking booking) {
        List<Booking> bookings = getBookings();
        bookings.add(0, booking); // Add to the top
        saveBookings(bookings);
    }

    public List<Booking> getBookings() {
        String json = sharedPreferences.getString(KEY_BOOKINGS, null);
        if (json == null) {
            return new ArrayList<>();
        }
        Type type = new TypeToken<List<Booking>>() {}.getType();
        return gson.fromJson(json, type);
    }

    private void saveBookings(List<Booking> bookings) {
        String json = gson.toJson(bookings);
        sharedPreferences.edit().putString(KEY_BOOKINGS, json).apply();
    }
}
