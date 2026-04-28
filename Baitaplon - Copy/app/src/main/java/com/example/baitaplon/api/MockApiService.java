package com.example.baitaplon.api;

import com.example.baitaplon.models.Activity;
import com.example.baitaplon.models.Booking;
import com.example.baitaplon.models.Flight;
import com.example.baitaplon.models.Hotel;
import com.example.baitaplon.models.Train;
import com.example.baitaplon.models.User;
import java.util.ArrayList;
import java.util.List;

public class MockApiService {

    public static List<Hotel> getMockHotels() {
        return new ArrayList<>();
    }

    public static List<Flight> getMockFlights() {
        return new ArrayList<>();
    }

    public static List<Activity> getMockActivities() {
        return new ArrayList<>();
    }

    public static List<Train> getMockTrains() {
        return new ArrayList<>();
    }

    public static List<Booking> getMockBookings() {
        return new ArrayList<>();
    }

    public List<Hotel> getHotels() {
        return getMockHotels();
    }

    public List<Flight> getFlights() {
        return getMockFlights();
    }

    public List<Activity> getActivities() {
        return getMockActivities();
    }

    public List<Train> getTrains() {
        return getMockTrains();
    }

    public List<Booking> getBookings() {
        return getMockBookings();
    }
}
