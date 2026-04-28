package com.example.baitaplon.database;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import com.example.baitaplon.models.Flight;
import com.example.baitaplon.models.Hotel;
import com.example.baitaplon.models.Train;
import com.example.baitaplon.models.Activity;
import com.example.baitaplon.models.Booking;
import java.util.ArrayList;
import java.util.List;

public class DatabaseHelper extends SQLiteOpenHelper {
    private static DatabaseHelper instance;
    private static final String DATABASE_NAME = "TravelokaClone.db";
    private static final int DATABASE_VERSION = 8;

    public static synchronized DatabaseHelper getInstance(Context context) {
        if (instance == null) {
            instance = new DatabaseHelper(context.getApplicationContext());
        }
        return instance;
    }

    // Table Names
    public static final String TABLE_USERS = "users";
    public static final String TABLE_BOOKINGS = "bookings";
    public static final String TABLE_FLIGHTS = "flights";
    public static final String TABLE_HOTELS = "hotels";
    public static final String TABLE_TRAINS = "trains";
    public static final String TABLE_ACTIVITIES = "activities";
    public static final String TABLE_SAVED = "saved_items";

    // Common column names
    public static final String COLUMN_ID = "id";

    // USERS Table
    public static final String COLUMN_USER_NAME = "full_name";
    public static final String COLUMN_USER_EMAIL = "email";
    public static final String COLUMN_USER_PHONE = "phone";
    public static final String COLUMN_USER_PASSWORD = "password";
    public static final String COLUMN_USER_ROLE = "role"; // "admin" or "user"

    // FLIGHTS Table
    public static final String COLUMN_FLIGHT_AIRLINE = "airline_name";
    public static final String COLUMN_FLIGHT_DEP_CITY = "departure_city";
    public static final String COLUMN_FLIGHT_ARR_CITY = "arrival_city";
    public static final String COLUMN_FLIGHT_DEP_TIME = "departure_time";
    public static final String COLUMN_FLIGHT_ARR_TIME = "arrival_time";
    public static final String COLUMN_FLIGHT_DURATION = "duration";
    public static final String COLUMN_FLIGHT_PRICE = "price";
    public static final String COLUMN_FLIGHT_ORIGINAL_PRICE = "original_price";
    public static final String COLUMN_FLIGHT_DISCOUNT = "discount";
    public static final String COLUMN_FLIGHT_DATE = "departure_date";
    public static final String COLUMN_FLIGHT_STOPS = "stops";
    public static final String COLUMN_FLIGHT_STATUS = "status";

    // HOTELS Table
    public static final String COLUMN_HOTEL_NAME = "name";
    public static final String COLUMN_HOTEL_LOCATION = "location";
    public static final String COLUMN_HOTEL_IMAGE = "image";
    public static final String COLUMN_HOTEL_DESCRIPTION = "description";
    public static final String COLUMN_HOTEL_ORIGINAL_PRICE = "original_price";
    public static final String COLUMN_HOTEL_PRICE = "price";
    public static final String COLUMN_HOTEL_DISCOUNT = "discount";
    public static final String COLUMN_HOTEL_RATING = "rating";
    public static final String COLUMN_HOTEL_REVIEWS = "review_count";
    public static final String COLUMN_HOTEL_ADDRESS = "address";
    public static final String COLUMN_HOTEL_STATUS = "status";

    // TRAINS Table
    public static final String COLUMN_TRAIN_NAME = "name";
    public static final String COLUMN_TRAIN_TYPE = "type";
    public static final String COLUMN_TRAIN_DEP_TIME = "dep_time";
    public static final String COLUMN_TRAIN_ARR_TIME = "arr_time";
    public static final String COLUMN_TRAIN_DURATION = "duration";
    public static final String COLUMN_TRAIN_DEP_STATION = "dep_station";
    public static final String COLUMN_TRAIN_ARR_STATION = "arr_station";
    public static final String COLUMN_TRAIN_PRICE = "price";
    public static final String COLUMN_TRAIN_RATING = "rating";
    public static final String COLUMN_TRAIN_SEAT_TYPE = "seat_type";
    public static final String COLUMN_TRAIN_AVAILABLE_SEATS = "available_seats";
    public static final String COLUMN_TRAIN_STATUS = "status";

    // ACTIVITIES Table
    public static final String COLUMN_ACTIVITY_NAME = "name";
    public static final String COLUMN_ACTIVITY_LOCATION = "location";
    public static final String COLUMN_ACTIVITY_IMAGE = "image";
    public static final String COLUMN_ACTIVITY_DESCRIPTION = "description";
    public static final String COLUMN_ACTIVITY_CATEGORY = "category";
    public static final String COLUMN_ACTIVITY_ORIGINAL_PRICE = "original_price";
    public static final String COLUMN_ACTIVITY_PRICE = "price";
    public static final String COLUMN_ACTIVITY_DISCOUNT = "discount";
    public static final String COLUMN_ACTIVITY_DURATION = "duration";
    public static final String COLUMN_ACTIVITY_RATING = "rating";
    public static final String COLUMN_ACTIVITY_REVIEWS = "review_count";
    public static final String COLUMN_ACTIVITY_STATUS = "status";

    // BOOKINGS Table
    public static final String COLUMN_BOOKING_USER_ID = "user_id";
    public static final String COLUMN_BOOKING_SERVICE_TYPE = "service_type"; 
    public static final String COLUMN_BOOKING_SERVICE_ID = "service_id";
    public static final String COLUMN_BOOKING_SERVICE_NAME = "service_name";
    public static final String COLUMN_BOOKING_DATE = "booking_date";
    public static final String COLUMN_BOOKING_STATUS = "status";
    public static final String COLUMN_BOOKING_TOTAL_PRICE = "total_price";
    public static final String COLUMN_BOOKING_IMAGE = "image";
    public static final String COLUMN_BOOKING_CHECKIN = "checkin_date";
    public static final String COLUMN_BOOKING_CHECKOUT = "checkout_date";
    public static final String COLUMN_BOOKING_QUANTITY = "quantity";

    // Create Statements
    private static final String CREATE_TABLE_USERS = "CREATE TABLE " + TABLE_USERS + "("
            + COLUMN_ID + " INTEGER PRIMARY KEY AUTOINCREMENT,"
            + COLUMN_USER_NAME + " TEXT,"
            + COLUMN_USER_EMAIL + " TEXT UNIQUE,"
            + COLUMN_USER_PHONE + " TEXT UNIQUE,"
            + COLUMN_USER_PASSWORD + " TEXT,"
            + COLUMN_USER_ROLE + " TEXT DEFAULT 'user'" + ")";

    private static final String CREATE_TABLE_FLIGHTS = "CREATE TABLE " + TABLE_FLIGHTS + "("
            + COLUMN_ID + " TEXT PRIMARY KEY,"
            + COLUMN_FLIGHT_AIRLINE + " TEXT,"
            + COLUMN_FLIGHT_DEP_CITY + " TEXT,"
            + COLUMN_FLIGHT_ARR_CITY + " TEXT,"
            + COLUMN_FLIGHT_DEP_TIME + " TEXT,"
            + COLUMN_FLIGHT_ARR_TIME + " TEXT,"
            + COLUMN_FLIGHT_DURATION + " TEXT,"
            + COLUMN_FLIGHT_ORIGINAL_PRICE + " REAL,"
            + COLUMN_FLIGHT_PRICE + " REAL,"
            + COLUMN_FLIGHT_DISCOUNT + " INTEGER,"
            + COLUMN_FLIGHT_DATE + " TEXT,"
            + COLUMN_FLIGHT_STOPS + " INTEGER,"
            + COLUMN_FLIGHT_STATUS + " INTEGER" + ")";

    private static final String CREATE_TABLE_HOTELS = "CREATE TABLE " + TABLE_HOTELS + "("
            + COLUMN_ID + " TEXT PRIMARY KEY,"
            + COLUMN_HOTEL_NAME + " TEXT,"
            + COLUMN_HOTEL_LOCATION + " TEXT,"
            + COLUMN_HOTEL_IMAGE + " TEXT,"
            + COLUMN_HOTEL_DESCRIPTION + " TEXT,"
            + COLUMN_HOTEL_ORIGINAL_PRICE + " REAL,"
            + COLUMN_HOTEL_PRICE + " REAL,"
            + COLUMN_HOTEL_DISCOUNT + " INTEGER,"
            + COLUMN_HOTEL_RATING + " REAL,"
            + COLUMN_HOTEL_REVIEWS + " INTEGER,"
            + COLUMN_HOTEL_ADDRESS + " TEXT,"
            + COLUMN_HOTEL_STATUS + " INTEGER" + ")";

    private static final String CREATE_TABLE_TRAINS = "CREATE TABLE " + TABLE_TRAINS + "("
            + COLUMN_ID + " INTEGER PRIMARY KEY AUTOINCREMENT,"
            + COLUMN_TRAIN_NAME + " TEXT,"
            + COLUMN_TRAIN_TYPE + " TEXT,"
            + COLUMN_TRAIN_DEP_TIME + " TEXT,"
            + COLUMN_TRAIN_ARR_TIME + " TEXT,"
            + COLUMN_TRAIN_DURATION + " TEXT,"
            + COLUMN_TRAIN_DEP_STATION + " TEXT,"
            + COLUMN_TRAIN_ARR_STATION + " TEXT,"
            + COLUMN_TRAIN_PRICE + " REAL,"
            + COLUMN_TRAIN_RATING + " REAL,"
            + COLUMN_TRAIN_SEAT_TYPE + " TEXT,"
            + COLUMN_TRAIN_AVAILABLE_SEATS + " INTEGER,"
            + COLUMN_TRAIN_STATUS + " INTEGER" + ")";

    private static final String CREATE_TABLE_ACTIVITIES = "CREATE TABLE " + TABLE_ACTIVITIES + "("
            + COLUMN_ID + " TEXT PRIMARY KEY,"
            + COLUMN_ACTIVITY_NAME + " TEXT,"
            + COLUMN_ACTIVITY_LOCATION + " TEXT,"
            + COLUMN_ACTIVITY_IMAGE + " TEXT,"
            + COLUMN_ACTIVITY_DESCRIPTION + " TEXT,"
            + COLUMN_ACTIVITY_CATEGORY + " TEXT,"
            + COLUMN_ACTIVITY_ORIGINAL_PRICE + " REAL,"
            + COLUMN_ACTIVITY_PRICE + " REAL,"
            + COLUMN_ACTIVITY_DISCOUNT + " INTEGER,"
            + COLUMN_ACTIVITY_DURATION + " TEXT,"
            + COLUMN_ACTIVITY_RATING + " REAL,"
            + COLUMN_ACTIVITY_REVIEWS + " INTEGER,"
            + COLUMN_ACTIVITY_STATUS + " INTEGER" + ")";

    private static final String CREATE_TABLE_BOOKINGS = "CREATE TABLE " + TABLE_BOOKINGS + "("
            + COLUMN_ID + " INTEGER PRIMARY KEY AUTOINCREMENT,"
            + COLUMN_BOOKING_USER_ID + " INTEGER,"
            + COLUMN_BOOKING_SERVICE_TYPE + " TEXT,"
            + COLUMN_BOOKING_SERVICE_ID + " TEXT,"
            + COLUMN_BOOKING_SERVICE_NAME + " TEXT,"
            + COLUMN_BOOKING_IMAGE + " TEXT,"
            + COLUMN_BOOKING_DATE + " DATETIME DEFAULT CURRENT_TIMESTAMP,"
            + COLUMN_BOOKING_CHECKIN + " TEXT,"
            + COLUMN_BOOKING_CHECKOUT + " TEXT,"
            + COLUMN_BOOKING_STATUS + " TEXT,"
            + COLUMN_BOOKING_QUANTITY + " INTEGER,"
            + COLUMN_BOOKING_TOTAL_PRICE + " REAL" + ")";

    public DatabaseHelper(Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        db.execSQL(CREATE_TABLE_USERS);
        db.execSQL(CREATE_TABLE_FLIGHTS);
        db.execSQL(CREATE_TABLE_HOTELS);
        db.execSQL(CREATE_TABLE_TRAINS);
        db.execSQL(CREATE_TABLE_ACTIVITIES);
        db.execSQL(CREATE_TABLE_BOOKINGS);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_USERS);
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_FLIGHTS);
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_HOTELS);
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_TRAINS);
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_ACTIVITIES);
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_BOOKINGS);
        onCreate(db);
    }

    // --- User Operations ---
    public boolean checkPhoneExists(String phone) {
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.query(TABLE_USERS, new String[]{COLUMN_ID},
                COLUMN_USER_PHONE + "=?", new String[]{phone}, null, null, null);
        boolean exists = cursor.getCount() > 0;
        cursor.close();
        return exists;
    }

    public boolean checkEmailExists(String email) {
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.query(TABLE_USERS, new String[]{COLUMN_ID},
                COLUMN_USER_EMAIL + "=?", new String[]{email}, null, null, null);
        boolean exists = cursor.getCount() > 0;
        cursor.close();
        return exists;
    }

    public long registerUser(String name, String email, String phone, String password) {
        return registerUser(name, email, phone, password, "user");
    }

    public long registerUser(String name, String email, String phone, String password, String role) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(COLUMN_USER_NAME, name);
        values.put(COLUMN_USER_EMAIL, email);
        values.put(COLUMN_USER_PHONE, phone);
        values.put(COLUMN_USER_PASSWORD, password);
        values.put(COLUMN_USER_ROLE, role);
        return db.insert(TABLE_USERS, null, values);
    }

    public boolean checkUser(String account, String password) {
        SQLiteDatabase db = this.getReadableDatabase();
        String selection = "(" + COLUMN_USER_EMAIL + "=? OR " + COLUMN_USER_PHONE + "=?) AND " + COLUMN_USER_PASSWORD + "=?";
        Cursor cursor = db.query(TABLE_USERS, new String[]{COLUMN_ID},
                selection,
                new String[]{account, account, password}, null, null, null);
        boolean exists = cursor.getCount() > 0;
        cursor.close();
        return exists;
    }

    public android.database.Cursor getUserByAccount(String account, String password) {
        SQLiteDatabase db = this.getReadableDatabase();
        String selection = "(" + COLUMN_USER_EMAIL + "=? OR " + COLUMN_USER_PHONE + "=?) AND " + COLUMN_USER_PASSWORD + "=?";
        return db.query(TABLE_USERS, null,
                selection,
                new String[]{account, account, password}, null, null, null);
    }

    // --- Hotel Operations ---
    public void insertHotel(Hotel hotel) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues v = new ContentValues();
        v.put(COLUMN_ID, hotel.getId());
        v.put(COLUMN_HOTEL_NAME, hotel.getName());
        v.put(COLUMN_HOTEL_LOCATION, hotel.getLocation());
        v.put(COLUMN_HOTEL_IMAGE, hotel.getImage());
        v.put(COLUMN_HOTEL_DESCRIPTION, hotel.getDescription());
        v.put(COLUMN_HOTEL_ORIGINAL_PRICE, hotel.getOriginalPrice());
        v.put(COLUMN_HOTEL_PRICE, hotel.getPrice());
        v.put(COLUMN_HOTEL_DISCOUNT, hotel.getDiscount());
        v.put(COLUMN_HOTEL_RATING, hotel.getRating());
        v.put(COLUMN_HOTEL_REVIEWS, hotel.getReviewCount());
        v.put(COLUMN_HOTEL_ADDRESS, hotel.getAddress());
        v.put(COLUMN_HOTEL_STATUS, hotel.isActive() ? 1 : 0);
        db.insertWithOnConflict(TABLE_HOTELS, null, v, SQLiteDatabase.CONFLICT_REPLACE);
    }

    public Hotel getHotelById(String id) {
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor c = db.query(TABLE_HOTELS, null, COLUMN_ID + "=?", new String[]{id}, null, null, null);
        if (c != null && c.moveToFirst()) {
            Hotel h = new Hotel();
            h.setId(c.getString(c.getColumnIndexOrThrow(COLUMN_ID)));
            h.setName(c.getString(c.getColumnIndexOrThrow(COLUMN_HOTEL_NAME)));
            h.setLocation(c.getString(c.getColumnIndexOrThrow(COLUMN_HOTEL_LOCATION)));
            h.setImage(c.getString(c.getColumnIndexOrThrow(COLUMN_HOTEL_IMAGE)));
            h.setDescription(c.getString(c.getColumnIndexOrThrow(COLUMN_HOTEL_DESCRIPTION)));
            h.setOriginalPrice(c.getDouble(c.getColumnIndexOrThrow(COLUMN_HOTEL_ORIGINAL_PRICE)));
            h.setPrice(c.getDouble(c.getColumnIndexOrThrow(COLUMN_HOTEL_PRICE)));
            h.setDiscount(c.getInt(c.getColumnIndexOrThrow(COLUMN_HOTEL_DISCOUNT)));
            h.setRating(c.getDouble(c.getColumnIndexOrThrow(COLUMN_HOTEL_RATING)));
            h.setReviewCount(c.getInt(c.getColumnIndexOrThrow(COLUMN_HOTEL_REVIEWS)));
            h.setAddress(c.getString(c.getColumnIndexOrThrow(COLUMN_HOTEL_ADDRESS)));
            h.setActive(c.getInt(c.getColumnIndexOrThrow(COLUMN_HOTEL_STATUS)) == 1);
            c.close();
            return h;
        }
        if (c != null) c.close();
        return null;
    }

    public void deleteHotel(String id) {
        SQLiteDatabase db = this.getWritableDatabase();
        db.delete(TABLE_HOTELS, COLUMN_ID + "=?", new String[]{id});
    }

    public void deleteFlight(String id) {
        SQLiteDatabase db = this.getWritableDatabase();
        db.delete(TABLE_FLIGHTS, COLUMN_ID + "=?", new String[]{id});
    }

    public void deleteTrain(int id) {
        SQLiteDatabase db = this.getWritableDatabase();
        db.delete(TABLE_TRAINS, COLUMN_ID + "=?", new String[]{String.valueOf(id)});
    }

    public void deleteActivity(String id) {
        SQLiteDatabase db = this.getWritableDatabase();
        db.delete(TABLE_ACTIVITIES, COLUMN_ID + "=?", new String[]{id});
    }

    public List<Hotel> getAllHotels() {
        List<Hotel> list = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor c = db.query(TABLE_HOTELS, null, null, null, null, null, null);
        if (c != null && c.moveToFirst()) {
            do {
                Hotel h = new Hotel();
                h.setId(c.getString(c.getColumnIndexOrThrow(COLUMN_ID)));
                h.setName(c.getString(c.getColumnIndexOrThrow(COLUMN_HOTEL_NAME)));
                h.setLocation(c.getString(c.getColumnIndexOrThrow(COLUMN_HOTEL_LOCATION)));
                h.setImage(c.getString(c.getColumnIndexOrThrow(COLUMN_HOTEL_IMAGE)));
                h.setDescription(c.getString(c.getColumnIndexOrThrow(COLUMN_HOTEL_DESCRIPTION)));
                h.setOriginalPrice(c.getDouble(c.getColumnIndexOrThrow(COLUMN_HOTEL_ORIGINAL_PRICE)));
                h.setPrice(c.getDouble(c.getColumnIndexOrThrow(COLUMN_HOTEL_PRICE)));
                h.setDiscount(c.getInt(c.getColumnIndexOrThrow(COLUMN_HOTEL_DISCOUNT)));
                h.setRating(c.getDouble(c.getColumnIndexOrThrow(COLUMN_HOTEL_RATING)));
                h.setReviewCount(c.getInt(c.getColumnIndexOrThrow(COLUMN_HOTEL_REVIEWS)));
                h.setAddress(c.getString(c.getColumnIndexOrThrow(COLUMN_HOTEL_ADDRESS)));
                h.setActive(c.getInt(c.getColumnIndexOrThrow(COLUMN_HOTEL_STATUS)) == 1);
                list.add(h);
            } while (c.moveToNext());
        }
        if (c != null) c.close();
        return list;
    }

    // --- Flight Operations ---
    public void insertFlight(Flight f) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues v = new ContentValues();
        v.put(COLUMN_ID, f.getId());
        v.put(COLUMN_FLIGHT_AIRLINE, f.getAirlineName());
        v.put(COLUMN_FLIGHT_DEP_CITY, f.getDepartureCity());
        v.put(COLUMN_FLIGHT_ARR_CITY, f.getArrivalCity());
        v.put(COLUMN_FLIGHT_DEP_TIME, f.getDepartureTime());
        v.put(COLUMN_FLIGHT_ARR_TIME, f.getArrivalTime());
        v.put(COLUMN_FLIGHT_DURATION, f.getDuration());
        v.put(COLUMN_FLIGHT_ORIGINAL_PRICE, f.getOriginalPrice());
        v.put(COLUMN_FLIGHT_PRICE, f.getPrice());
        v.put(COLUMN_FLIGHT_DISCOUNT, f.getDiscount());
        v.put(COLUMN_FLIGHT_DATE, f.getDepartureDate());
        v.put(COLUMN_FLIGHT_STOPS, f.getStops());
        v.put(COLUMN_FLIGHT_STATUS, f.isActive() ? 1 : 0);
        db.insertWithOnConflict(TABLE_FLIGHTS, null, v, SQLiteDatabase.CONFLICT_REPLACE);
    }

    public List<Flight> getAllFlights() {
        List<Flight> list = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor c = db.query(TABLE_FLIGHTS, null, null, null, null, null, null);
        if (c.moveToFirst()) {
            do {
                Flight f = new Flight();
                f.setId(c.getString(c.getColumnIndexOrThrow(COLUMN_ID)));
                f.setAirlineName(c.getString(c.getColumnIndexOrThrow(COLUMN_FLIGHT_AIRLINE)));
                f.setDepartureCity(c.getString(c.getColumnIndexOrThrow(COLUMN_FLIGHT_DEP_CITY)));
                f.setArrivalCity(c.getString(c.getColumnIndexOrThrow(COLUMN_FLIGHT_ARR_CITY)));
                f.setDepartureTime(c.getString(c.getColumnIndexOrThrow(COLUMN_FLIGHT_DEP_TIME)));
                f.setArrivalTime(c.getString(c.getColumnIndexOrThrow(COLUMN_FLIGHT_ARR_TIME)));
                f.setDuration(c.getString(c.getColumnIndexOrThrow(COLUMN_FLIGHT_DURATION)));
                f.setOriginalPrice(c.getDouble(c.getColumnIndexOrThrow(COLUMN_FLIGHT_ORIGINAL_PRICE)));
                f.setPrice(c.getDouble(c.getColumnIndexOrThrow(COLUMN_FLIGHT_PRICE)));
                f.setDiscount(c.getInt(c.getColumnIndexOrThrow(COLUMN_FLIGHT_DISCOUNT)));
                f.setDepartureDate(c.getString(c.getColumnIndexOrThrow(COLUMN_FLIGHT_DATE)));
                f.setStops(c.getInt(c.getColumnIndexOrThrow(COLUMN_FLIGHT_STOPS)));
                f.setActive(c.getInt(c.getColumnIndexOrThrow(COLUMN_FLIGHT_STATUS)) == 1);
                list.add(f);
            } while (c.moveToNext());
        }
        c.close();
        return list;
    }

    public Flight getFlightById(String id) {
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor c = db.query(TABLE_FLIGHTS, null, COLUMN_ID + "=?", new String[]{id}, null, null, null);
        if (c != null && c.moveToFirst()) {
            Flight f = new Flight();
            f.setId(c.getString(c.getColumnIndexOrThrow(COLUMN_ID)));
            f.setAirlineName(c.getString(c.getColumnIndexOrThrow(COLUMN_FLIGHT_AIRLINE)));
            f.setDepartureCity(c.getString(c.getColumnIndexOrThrow(COLUMN_FLIGHT_DEP_CITY)));
            f.setArrivalCity(c.getString(c.getColumnIndexOrThrow(COLUMN_FLIGHT_ARR_CITY)));
            f.setDepartureTime(c.getString(c.getColumnIndexOrThrow(COLUMN_FLIGHT_DEP_TIME)));
            f.setArrivalTime(c.getString(c.getColumnIndexOrThrow(COLUMN_FLIGHT_ARR_TIME)));
            f.setDuration(c.getString(c.getColumnIndexOrThrow(COLUMN_FLIGHT_DURATION)));
            f.setOriginalPrice(c.getDouble(c.getColumnIndexOrThrow(COLUMN_FLIGHT_ORIGINAL_PRICE)));
            f.setPrice(c.getDouble(c.getColumnIndexOrThrow(COLUMN_FLIGHT_PRICE)));
            f.setDiscount(c.getInt(c.getColumnIndexOrThrow(COLUMN_FLIGHT_DISCOUNT)));
            f.setDepartureDate(c.getString(c.getColumnIndexOrThrow(COLUMN_FLIGHT_DATE)));
            f.setStops(c.getInt(c.getColumnIndexOrThrow(COLUMN_FLIGHT_STOPS)));
            f.setActive(c.getInt(c.getColumnIndexOrThrow(COLUMN_FLIGHT_STATUS)) == 1);
            c.close();
            return f;
        }
        if (c != null) c.close();
        return null;
    }

    public void insertActivity(Activity activity) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues v = new ContentValues();
        v.put(COLUMN_ID, activity.getId());
        v.put(COLUMN_ACTIVITY_NAME, activity.getName());
        v.put(COLUMN_ACTIVITY_LOCATION, activity.getLocation());
        v.put(COLUMN_ACTIVITY_IMAGE, activity.getImage());
        v.put(COLUMN_ACTIVITY_DESCRIPTION, activity.getDescription());
        v.put(COLUMN_ACTIVITY_CATEGORY, activity.getCategory());
        v.put(COLUMN_ACTIVITY_ORIGINAL_PRICE, activity.getOriginalPrice());
        v.put(COLUMN_ACTIVITY_PRICE, activity.getPrice());
        v.put(COLUMN_ACTIVITY_DISCOUNT, activity.getDiscount());
        v.put(COLUMN_ACTIVITY_DURATION, activity.getDuration());
        v.put(COLUMN_ACTIVITY_RATING, activity.getRating());
        v.put(COLUMN_ACTIVITY_REVIEWS, activity.getReviewCount());
        v.put(COLUMN_ACTIVITY_STATUS, activity.isActive() ? 1 : 0);
        db.insertWithOnConflict(TABLE_ACTIVITIES, null, v, SQLiteDatabase.CONFLICT_REPLACE);
    }

    public List<Activity> getAllActivities() {
        List<Activity> list = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor c = db.query(TABLE_ACTIVITIES, null, null, null, null, null, null);
        if (c.moveToFirst()) {
            do {
                Activity a = new Activity();
                a.setId(c.getString(c.getColumnIndexOrThrow(COLUMN_ID)));
                a.setName(c.getString(c.getColumnIndexOrThrow(COLUMN_ACTIVITY_NAME)));
                a.setLocation(c.getString(c.getColumnIndexOrThrow(COLUMN_ACTIVITY_LOCATION)));
                a.setImage(c.getString(c.getColumnIndexOrThrow(COLUMN_ACTIVITY_IMAGE)));
                a.setDescription(c.getString(c.getColumnIndexOrThrow(COLUMN_ACTIVITY_DESCRIPTION)));
                a.setCategory(c.getString(c.getColumnIndexOrThrow(COLUMN_ACTIVITY_CATEGORY)));
                a.setOriginalPrice(c.getDouble(c.getColumnIndexOrThrow(COLUMN_ACTIVITY_ORIGINAL_PRICE)));
                a.setPrice(c.getDouble(c.getColumnIndexOrThrow(COLUMN_ACTIVITY_PRICE)));
                a.setDiscount(c.getInt(c.getColumnIndexOrThrow(COLUMN_ACTIVITY_DISCOUNT)));
                a.setDuration(c.getString(c.getColumnIndexOrThrow(COLUMN_ACTIVITY_DURATION)));
                a.setRating(c.getDouble(c.getColumnIndexOrThrow(COLUMN_ACTIVITY_RATING)));
                a.setReviewCount(c.getInt(c.getColumnIndexOrThrow(COLUMN_ACTIVITY_REVIEWS)));
                a.setActive(c.getInt(c.getColumnIndexOrThrow(COLUMN_ACTIVITY_STATUS)) == 1);
                list.add(a);
            } while (c.moveToNext());
        }
        c.close();
        return list;
    }

    public Activity getActivityById(String id) {
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor c = db.query(TABLE_ACTIVITIES, null, COLUMN_ID + "=?", new String[]{id}, null, null, null);
        if (c != null && c.moveToFirst()) {
            Activity a = new Activity();
            a.setId(c.getString(c.getColumnIndexOrThrow(COLUMN_ID)));
            a.setName(c.getString(c.getColumnIndexOrThrow(COLUMN_ACTIVITY_NAME)));
            a.setLocation(c.getString(c.getColumnIndexOrThrow(COLUMN_ACTIVITY_LOCATION)));
            a.setImage(c.getString(c.getColumnIndexOrThrow(COLUMN_ACTIVITY_IMAGE)));
            a.setDescription(c.getString(c.getColumnIndexOrThrow(COLUMN_ACTIVITY_DESCRIPTION)));
            a.setCategory(c.getString(c.getColumnIndexOrThrow(COLUMN_ACTIVITY_CATEGORY)));
            a.setOriginalPrice(c.getDouble(c.getColumnIndexOrThrow(COLUMN_ACTIVITY_ORIGINAL_PRICE)));
            a.setPrice(c.getDouble(c.getColumnIndexOrThrow(COLUMN_ACTIVITY_PRICE)));
            a.setDiscount(c.getInt(c.getColumnIndexOrThrow(COLUMN_ACTIVITY_DISCOUNT)));
            a.setDuration(c.getString(c.getColumnIndexOrThrow(COLUMN_ACTIVITY_DURATION)));
            a.setRating(c.getDouble(c.getColumnIndexOrThrow(COLUMN_ACTIVITY_RATING)));
            a.setReviewCount(c.getInt(c.getColumnIndexOrThrow(COLUMN_ACTIVITY_REVIEWS)));
            a.setActive(c.getInt(c.getColumnIndexOrThrow(COLUMN_ACTIVITY_STATUS)) == 1);
            c.close();
            return a;
        }
        if (c != null) c.close();
        return null;
    }
    public long addBooking(int userId, String serviceType, String serviceId, String serviceName, String status, double totalPrice) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(COLUMN_BOOKING_USER_ID, userId);
        values.put(COLUMN_BOOKING_SERVICE_TYPE, serviceType);
        values.put(COLUMN_BOOKING_SERVICE_ID, serviceId);
        values.put(COLUMN_BOOKING_SERVICE_NAME, serviceName);
        values.put(COLUMN_BOOKING_STATUS, status);
        values.put(COLUMN_BOOKING_TOTAL_PRICE, totalPrice);
        return db.insert(TABLE_BOOKINGS, null, values);
    }

    public long addBooking(int userId, Booking booking) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(COLUMN_BOOKING_USER_ID, userId);
        values.put(COLUMN_BOOKING_SERVICE_TYPE, booking.getBookingType());
        values.put(COLUMN_BOOKING_SERVICE_ID, booking.getItemId());
        values.put(COLUMN_BOOKING_SERVICE_NAME, booking.getItemName());
        values.put(COLUMN_BOOKING_IMAGE, booking.getImage());
        values.put(COLUMN_BOOKING_CHECKIN, booking.getCheckInDate());
        values.put(COLUMN_BOOKING_CHECKOUT, booking.getCheckOutDate());
        values.put(COLUMN_BOOKING_STATUS, booking.getStatus());
        values.put(COLUMN_BOOKING_QUANTITY, booking.getGuests());
        values.put(COLUMN_BOOKING_TOTAL_PRICE, booking.getTotalPrice());
        return db.insert(TABLE_BOOKINGS, null, values);
    }

    // Lấy tất cả các đơn đặt chỗ (Dành cho Admin)
    public List<Booking> getAllBookings() {
        List<Booking> bookings = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.query(TABLE_BOOKINGS, null, null, null, null, null, COLUMN_BOOKING_DATE + " DESC");

        if (cursor.moveToFirst()) {
            do {
                Booking booking = new Booking(
                        cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_ID)),
                        cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_BOOKING_SERVICE_TYPE)),
                        cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_BOOKING_SERVICE_ID)),
                        cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_BOOKING_SERVICE_NAME)),
                        cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_BOOKING_IMAGE)),
                        cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_BOOKING_DATE)),
                        cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_BOOKING_CHECKIN)),
                        cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_BOOKING_CHECKOUT)),
                        cursor.getDouble(cursor.getColumnIndexOrThrow(COLUMN_BOOKING_TOTAL_PRICE)),
                        cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_BOOKING_STATUS)),
                        cursor.getInt(cursor.getColumnIndexOrThrow(COLUMN_BOOKING_QUANTITY))
                );
                bookings.add(booking);
            } while (cursor.moveToNext());
        }
        cursor.close();
        return bookings;
    }

    public void updateBookingStatus(String bookingId, String status) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(COLUMN_BOOKING_STATUS, status);
        db.update(TABLE_BOOKINGS, values, COLUMN_ID + "=?", new String[]{bookingId});
    }

    public Cursor getBookingsByUser(int userId) {
        SQLiteDatabase db = this.getReadableDatabase();
        return db.rawQuery("SELECT * FROM " + TABLE_BOOKINGS + " WHERE " + COLUMN_BOOKING_USER_ID + "=?",
                new String[]{String.valueOf(userId)});
    }

    // --- Train Operations ---
    public void insertTrain(Train t) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues v = new ContentValues();
        if (t.getId() != 0) v.put(COLUMN_ID, t.getId());
        v.put(COLUMN_TRAIN_NAME, t.getName());
        v.put(COLUMN_TRAIN_TYPE, t.getType());
        v.put(COLUMN_TRAIN_DEP_TIME, t.getDepartureTime());
        v.put(COLUMN_TRAIN_ARR_TIME, t.getArrivalTime());
        v.put(COLUMN_TRAIN_DURATION, t.getDuration());
        v.put(COLUMN_TRAIN_DEP_STATION, t.getDepartureStation());
        v.put(COLUMN_TRAIN_ARR_STATION, t.getArrivalStation());
        v.put(COLUMN_TRAIN_PRICE, t.getPrice());
        v.put(COLUMN_TRAIN_RATING, t.getRating());
        v.put(COLUMN_TRAIN_SEAT_TYPE, t.getSeatType());
        v.put(COLUMN_TRAIN_AVAILABLE_SEATS, t.getAvailableSeats());
        v.put(COLUMN_TRAIN_STATUS, t.isActive() ? 1 : 0);
        db.insertWithOnConflict(TABLE_TRAINS, null, v, SQLiteDatabase.CONFLICT_REPLACE);
    }

    public Train getTrainById(int id) {
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor c = db.query(TABLE_TRAINS, null, COLUMN_ID + "=?", new String[]{String.valueOf(id)}, null, null, null);
        if (c != null && c.moveToFirst()) {
            Train t = new Train();
            t.setId(c.getInt(c.getColumnIndexOrThrow(COLUMN_ID)));
            t.setName(c.getString(c.getColumnIndexOrThrow(COLUMN_TRAIN_NAME)));
            t.setType(c.getString(c.getColumnIndexOrThrow(COLUMN_TRAIN_TYPE)));
            t.setDepartureTime(c.getString(c.getColumnIndexOrThrow(COLUMN_TRAIN_DEP_TIME)));
            t.setArrivalTime(c.getString(c.getColumnIndexOrThrow(COLUMN_TRAIN_ARR_TIME)));
            t.setDuration(c.getString(c.getColumnIndexOrThrow(COLUMN_TRAIN_DURATION)));
            t.setDepartureStation(c.getString(c.getColumnIndexOrThrow(COLUMN_TRAIN_DEP_STATION)));
            t.setArrivalStation(c.getString(c.getColumnIndexOrThrow(COLUMN_TRAIN_ARR_STATION)));
            t.setPrice(c.getDouble(c.getColumnIndexOrThrow(COLUMN_TRAIN_PRICE)));
            t.setRating(c.getDouble(c.getColumnIndexOrThrow(COLUMN_TRAIN_RATING)));
            t.setSeatType(c.getString(c.getColumnIndexOrThrow(COLUMN_TRAIN_SEAT_TYPE)));
            t.setAvailableSeats(c.getInt(c.getColumnIndexOrThrow(COLUMN_TRAIN_AVAILABLE_SEATS)));
            t.setActive(c.getInt(c.getColumnIndexOrThrow(COLUMN_TRAIN_STATUS)) == 1);
            c.close();
            return t;
        }
        if (c != null) c.close();
        return null;
    }

    public List<Train> getAllTrains() {
        List<Train> list = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor c = db.query(TABLE_TRAINS, null, null, null, null, null, null);
        if (c != null && c.moveToFirst()) {
            do {
                Train t = new Train();
                t.setId(c.getInt(c.getColumnIndexOrThrow(COLUMN_ID)));
                t.setName(c.getString(c.getColumnIndexOrThrow(COLUMN_TRAIN_NAME)));
                t.setType(c.getString(c.getColumnIndexOrThrow(COLUMN_TRAIN_TYPE)));
                t.setDepartureTime(c.getString(c.getColumnIndexOrThrow(COLUMN_TRAIN_DEP_TIME)));
                t.setArrivalTime(c.getString(c.getColumnIndexOrThrow(COLUMN_TRAIN_ARR_TIME)));
                t.setDuration(c.getString(c.getColumnIndexOrThrow(COLUMN_TRAIN_DURATION)));
                t.setDepartureStation(c.getString(c.getColumnIndexOrThrow(COLUMN_TRAIN_DEP_STATION)));
                t.setArrivalStation(c.getString(c.getColumnIndexOrThrow(COLUMN_TRAIN_ARR_STATION)));
                t.setPrice(c.getDouble(c.getColumnIndexOrThrow(COLUMN_TRAIN_PRICE)));
                t.setRating(c.getDouble(c.getColumnIndexOrThrow(COLUMN_TRAIN_RATING)));
                t.setSeatType(c.getString(c.getColumnIndexOrThrow(COLUMN_TRAIN_SEAT_TYPE)));
                t.setAvailableSeats(c.getInt(c.getColumnIndexOrThrow(COLUMN_TRAIN_AVAILABLE_SEATS)));
                t.setActive(c.getInt(c.getColumnIndexOrThrow(COLUMN_TRAIN_STATUS)) == 1);
                list.add(t);
            } while (c.moveToNext());
        }
        if (c != null) c.close();
        return list;
    }

    public void updateTrain(Train t) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues v = new ContentValues();
        v.put(COLUMN_TRAIN_NAME, t.getName());
        v.put(COLUMN_TRAIN_TYPE, t.getType());
        v.put(COLUMN_TRAIN_DEP_TIME, t.getDepartureTime());
        v.put(COLUMN_TRAIN_ARR_TIME, t.getArrivalTime());
        v.put(COLUMN_TRAIN_DURATION, t.getDuration());
        v.put(COLUMN_TRAIN_DEP_STATION, t.getDepartureStation());
        v.put(COLUMN_TRAIN_ARR_STATION, t.getArrivalStation());
        v.put(COLUMN_TRAIN_PRICE, t.getPrice());
        v.put(COLUMN_TRAIN_RATING, t.getRating());
        v.put(COLUMN_TRAIN_SEAT_TYPE, t.getSeatType());
        v.put(COLUMN_TRAIN_AVAILABLE_SEATS, t.getAvailableSeats());
        v.put(COLUMN_TRAIN_STATUS, t.isActive() ? 1 : 0);
        db.update(TABLE_TRAINS, v, COLUMN_ID + "=?", new String[]{String.valueOf(t.getId())});
    }

    // --- Dashboard Statistics Operations ---
    public Cursor getBookingStatistics(String dateCondition) {
        SQLiteDatabase db = this.getReadableDatabase();
        String query = "SELECT " + COLUMN_BOOKING_STATUS + ", " 
                + COLUMN_BOOKING_TOTAL_PRICE + ", " 
                + COLUMN_BOOKING_SERVICE_TYPE + ", " 
                + COLUMN_BOOKING_SERVICE_NAME 
                + " FROM " + TABLE_BOOKINGS 
                + " WHERE " + dateCondition;
        return db.rawQuery(query, null);
    }

    public int getCount(String table) {
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT COUNT(*) FROM " + table, null);
        int count = 0;
        if (cursor.moveToFirst()) {
            count = cursor.getInt(0);
        }
        cursor.close();
        return count;
    }
}
