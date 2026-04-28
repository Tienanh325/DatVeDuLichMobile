package com.example.baitaplon.utils;

import android.content.Context;
import android.content.SharedPreferences;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.List;

public class SavedManager {
    private static final String PREF_NAME = "saved_items_pref";
    private static final String KEY_SAVED_ITEMS = "saved_items";
    private final SharedPreferences sharedPreferences;
    private final Gson gson;

    public static class SavedItem {
        public String id;
        public String type; // "Hotel" hoặc "Activity"
        public String name;
        public String location;
        public double price;
        public double rating;

        public SavedItem(String id, String type, String name, String location, double price, double rating) {
            this.id = id;
            this.type = type;
            this.name = name;
            this.location = location;
            this.price = price;
            this.rating = rating;
        }
    }

    public SavedManager(Context context) {
        sharedPreferences = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE);
        gson = new Gson();
    }

    public void saveItem(SavedItem item) {
        List<SavedItem> items = getSavedItems();
        // Kiểm tra xem đã tồn tại chưa
        for (SavedItem existing : items) {
            if (existing.id.equals(item.id) && existing.type.equals(item.type)) {
                return; // Đã lưu rồi
            }
        }
        items.add(item);
        String json = gson.toJson(items);
        sharedPreferences.edit().putString(KEY_SAVED_ITEMS, json).apply();
    }

    public List<SavedItem> getSavedItems() {
        String json = sharedPreferences.getString(KEY_SAVED_ITEMS, null);
        if (json == null) {
            return new ArrayList<>();
        }
        Type type = new TypeToken<List<SavedItem>>() {}.getType();
        return gson.fromJson(json, type);
    }

    public void removeSavedItem(String id) {
        List<SavedItem> items = getSavedItems();
        SavedItem toRemove = null;
        for (SavedItem item : items) {
            if (item.id.equals(id)) {
                toRemove = item;
                break;
            }
        }
        if (toRemove != null) {
            items.remove(toRemove);
            String json = gson.toJson(items);
            sharedPreferences.edit().putString(KEY_SAVED_ITEMS, json).apply();
        }
    }
}
