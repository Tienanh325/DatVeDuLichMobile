package com.example.baitaplon.utils;

import android.content.Context;
import android.content.SharedPreferences;
import com.example.baitaplon.models.User;
import com.google.gson.Gson;

public class UserManager {
    private static final String PREF_NAME = "UserPrefs";
    private static final String KEY_USER = "user_data";
    private static UserManager instance;
    private SharedPreferences sharedPreferences;
    private Gson gson;

    private UserManager(Context context) {
        sharedPreferences = context.getApplicationContext().getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE);
        gson = new Gson();
    }

    public static synchronized UserManager getInstance(Context context) {
        if (instance == null) {
            instance = new UserManager(context);
        }
        return instance;
    }

    public void saveUser(User user) {
        String json = gson.toJson(user);
        sharedPreferences.edit().putString(KEY_USER, json).apply();
    }

    public User getUser() {
        String json = sharedPreferences.getString(KEY_USER, null);
        if (json == null) {
            return null;
        }
        return gson.fromJson(json, User.class);
    }

    public boolean isLoggedIn() {
        return sharedPreferences.contains(KEY_USER);
    }

    public void logout() {
        sharedPreferences.edit().remove(KEY_USER).apply();
    }
}
