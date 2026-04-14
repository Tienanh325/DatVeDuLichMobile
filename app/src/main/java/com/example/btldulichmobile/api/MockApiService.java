package com.example.btldulichmobile.api;

import com.example.btldulichmobile.models.Activity;
import com.example.btldulichmobile.models.Booking;
import com.example.btldulichmobile.models.Deal;
import com.example.btldulichmobile.models.Flight;
import com.example.btldulichmobile.models.Hotel;
import com.example.btldulichmobile.models.User;
import java.util.ArrayList;
import java.util.List;

public class MockApiService {

    public static List<Hotel> getMockHotels() {
        List<Hotel> hotels = new ArrayList<>();
        hotels.add(new Hotel(
                "1",
                "Mộc Hotel Hưng Yên",
                "Bần Yên Nhân",
                "",
                "Khách sạn trung tâm Mỹ Hào, thuận tiện cho kỳ nghỉ ngắn và công tác.",
                433.247,
                398.306,
                25,
                9.6,
                5,
                "3 Ngõ 1 Nguyễn Văn Linh, TT. Bần Yên Nhân, Mỹ Hào, Hưng Yên"
        ));
        hotels.add(new Hotel(
                "2",
                "Paradise Bay Hotel - Vinhomes Ocean Park",
                "Văn Giang",
                "",
                "Lưu trú hiện đại, gần khu vui chơi và phố đi bộ.",
                623.370,
                556.815,
                10,
                10.0,
                1,
                "Vinhomes Ocean Park 2, Văn Giang, Hưng Yên"
        ));
        hotels.add(new Hotel(
                "3",
                "SWAN BY KAT",
                "Văn Giang",
                "",
                "Homestay tối giản với ban công thoáng và dịch vụ tự nhận phòng.",
                888.890,
                666.667,
                25,
                10.0,
                2,
                "K-Town Ocean Park, Văn Giang, Hưng Yên"
        ));
        hotels.add(new Hotel(
                "4",
                "Emiii House - Homestay Near The Bay",
                "Văn Giang",
                "",
                "Phù hợp nhóm bạn và gia đình muốn ở gần khu giải trí.",
                536.862,
                402.647,
                25,
                8.5,
                1,
                "The Bay, Ocean Park, Văn Giang, Hưng Yên"
        ));
        return hotels;
    }

    public static List<Flight> getMockFlights() {
        List<Flight> flights = new ArrayList<>();
        flights.add(new Flight("1", "Vietravel Airlines", "Hà Nội", "TP HCM",
                "08:35", "10:45", "2h10m", 950000, 851240, 10, "2026-09-24", 0));
        flights.add(new Flight("2", "Vietravel Airlines", "Hà Nội", "TP HCM",
                "09:55", "12:05", "2h10m", 950000, 851240, 10, "2026-09-24", 0));
        flights.add(new Flight("3", "Vietravel Airlines", "Hà Nội", "TP HCM",
                "15:35", "17:45", "2h10m", 950000, 851240, 10, "2026-09-24", 0));
        flights.add(new Flight("4", "Vietravel Airlines", "Hà Nội", "TP HCM",
                "21:05", "23:15", "2h10m", 950000, 851240, 10, "2026-09-24", 0));
        flights.add(new Flight("5", "VietJet Air", "Hà Nội", "TP HCM",
                "18:05", "20:10", "2h05m", 1180000, 1004600, 15, "2026-09-24", 0));
        return flights;
    }

    public static List<Activity> getMockActivities() {
        List<Activity> activities = new ArrayList<>();
        activities.add(new Activity(
                "1",
                "Sun World Ba Den Mountain",
                "Tây Ninh",
                "",
                "Tổ hợp cáp treo, chùa và cảnh quan mây trời nổi bật của Tây Ninh.",
                "Vé vào cửa",
                250000,
                237113,
                5,
                "06:00-20:00",
                9.2,
                20564
        ));
        activities.add(new Activity(
                "2",
                "Mega Grand World Hà Nội",
                "Văn Giang",
                "",
                "Không gian phố hội, biểu diễn và vui chơi cuối tuần tại Ocean City.",
                "Vui chơi",
                320000,
                249486,
                22,
                "Cả ngày",
                8.3,
                5000
        ));
        activities.add(new Activity(
                "3",
                "Vé VinWonders Hà Nội Water Park",
                "Văn Giang",
                "",
                "Công viên nước với nhiều đường trượt và khu vui chơi gia đình.",
                "Công viên nước",
                300000,
                249800,
                17,
                "Cả ngày",
                9.1,
                1500
        ));
        activities.add(new Activity(
                "4",
                "Vé VinWonders Wave Park",
                "Văn Giang",
                "",
                "Bãi biển tạo sóng và loạt hoạt động ngoài trời ngay gần Hà Nội.",
                "Công viên sóng",
                320000,
                249800,
                22,
                "Cả ngày",
                9.7,
                1100
        ));
        return activities;
    }

    public static List<Deal> getMockDeals() {
        List<Deal> deals = new ArrayList<>();
        deals.add(new Deal(
                "1",
                "[BTS] Giảm đến 700K vé máy bay",
                "",
                20,
                "Flight",
                "Tặng các A.R.M.Y ưu đãi bay Hàn, Nhật, Singapore, Thái dịp đại lễ.",
                "BAYCUNGARMY",
                "700K",
                "2026-04-30"
        ));
        deals.add(new Deal(
                "2",
                "Giảm đến 600K khách sạn Malaysia",
                "",
                40,
                "Hotel",
                "Áp dụng cho khách sạn quốc tế, đặt từ 4,5 triệu VND.",
                "VNSTAYMALAYSIA",
                "600K",
                "2026-04-15"
        ));
        deals.add(new Deal(
                "3",
                "[VINWONDERS] Giảm đến 2 triệu",
                "",
                25,
                "Package",
                "Flash sale 11H và 20H cho vé vui chơi và công viên nước.",
                "VINWONDERS26",
                "2TR",
                "2026-04-20"
        ));
        return deals;
    }

    public static List<Booking> getMockBookings() {
        List<Booking> bookings = new ArrayList<>();
        bookings.add(new Booking("1", "Hotel", "h1", "Mộc Hotel Hưng Yên",
                "", "2026-04-08", "2026-05-10", "2026-05-11", 460.043, "Confirmed", 2));
        bookings.add(new Booking("2", "Flight", "f2", "Vietravel Airlines HAN-SGN",
                "", "2026-04-08", "2026-09-24", "2026-09-24", 851240, "Completed", 1));
        return bookings;
    }

    public static User getMockUser() {
        return new User("1", "Anh Dương", "anhdv@example.com", "+84 912345678",
                "", "Google", 0, "Bronze Priority");
    }

    public List<Hotel> getHotels() {
        return getMockHotels();
    }

    public List<Flight> getFlights() {
        return getMockFlights();
    }

    public List<Deal> getDeals() {
        return getMockDeals();
    }

    public List<Activity> getActivities() {
        return getMockActivities();
    }

    public List<Booking> getBookings() {
        return getMockBookings();
    }

    public User getUser() {
        return getMockUser();
    }
}
