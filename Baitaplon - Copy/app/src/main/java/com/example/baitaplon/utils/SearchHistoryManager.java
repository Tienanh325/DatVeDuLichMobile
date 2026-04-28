package com.example.baitaplon.utils;

import android.content.Context;
import android.content.SharedPreferences;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.List;

public class SearchHistoryManager {
    private static final String PREF_NAME = "search_history_pref";
    private static final String KEY_HISTORY = "search_history";
    private static final int MAX_HISTORY = 5;
    private final SharedPreferences sharedPreferences;
    private final Gson gson;

    public SearchHistoryManager(Context context) {
        sharedPreferences = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE);
        gson = new Gson();
    }

    public void addHistory(String query) {
        if (query == null || query.trim().isEmpty()) return;
        List<String> history = getHistory();
        
        // Remove if exists to move to top
        history.remove(query);
        history.add(0, query);
        
        if (history.size() > MAX_HISTORY) {
            history = history.subList(0, MAX_HISTORY);
        }
        
        String json = gson.toJson(history);
        sharedPreferences.edit().putString(KEY_HISTORY, json).apply();
    }

    public List<String> getHistory() {
        String json = sharedPreferences.getString(KEY_HISTORY, null);
        if (json == null) {
            return new ArrayList<>();
        }
        Type type = new TypeToken<List<String>>() {}.getType();
        return gson.fromJson(json, type);
    }
    
    public void clearHistory() {
        sharedPreferences.edit().remove(KEY_HISTORY).apply();
    }
}
