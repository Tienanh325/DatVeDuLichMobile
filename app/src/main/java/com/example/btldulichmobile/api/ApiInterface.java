package com.example.btldulichmobile.api;

import com.example.btldulichmobile.models.Activity;
import com.example.btldulichmobile.models.Booking;
import com.example.btldulichmobile.models.Deal;
import com.example.btldulichmobile.models.Flight;
import com.example.btldulichmobile.models.Hotel;
import com.example.btldulichmobile.models.User;

import java.util.List;

import retrofit2.Call;
import retrofit2.http.GET;
import retrofit2.http.POST;
import retrofit2.http.Path;
import retrofit2.http.Query;

public interface ApiInterface {
    // Hotels
    @GET("/api/hotels")
    Call<List<Hotel>> getHotels();
    
    @GET("/api/hotels/{id}")
    Call<Hotel> getHotelDetails(@Path("id") String id);
    
    @GET("/api/hotels/search")
    Call<List<Hotel>> searchHotels(@Query("location") String location, 
                                   @Query("checkIn") String checkIn,
                                   @Query("checkOut") String checkOut);
    
    // Flights
    @GET("/api/flights")
    Call<List<Flight>> getFlights();
    
    @GET("/api/flights/{id}")
    Call<Flight> getFlightDetails(@Path("id") String id);
    
    @GET("/api/flights/search")
    Call<List<Flight>> searchFlights(@Query("from") String from,
                                     @Query("to") String to,
                                     @Query("date") String date);
    
    // Activities
    @GET("/api/activities")
    Call<List<Activity>> getActivities();
    
    @GET("/api/activities/{id}")
    Call<Activity> getActivityDetails(@Path("id") String id);
    
    @GET("/api/activities/search")
    Call<List<Activity>> searchActivities(@Query("location") String location);
    
    // Deals
    @GET("/api/deals")
    Call<List<Deal>> getDeals();
    
    @GET("/api/deals/{id}")
    Call<Deal> getDealDetails(@Path("id") String id);
    
    // Bookings
    @GET("/api/bookings")
    Call<List<Booking>> getBookings();
    
    @POST("/api/bookings")
    Call<Booking> createBooking(Booking booking);
    
    @GET("/api/bookings/{id}")
    Call<Booking> getBookingDetails(@Path("id") String id);
    
    // User
    @GET("/api/user/{id}")
    Call<User> getUserProfile(@Path("id") String id);
    
    @POST("/api/user/login")
    Call<User> login(User user);
}
