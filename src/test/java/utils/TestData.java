package utils;

import models.Booking;

public class TestData {
//    public static String getBookingBody() {
//
//        return """
//                {
//                    "firstname": "Adarsh",
//                    "lastname": "Gupta",
//                    "totalprice": 1500,
//                    "depositpaid": true,
//                    "bookingdates": {
//                        "checkin": "2026-12-01",
//                        "checkout": "2026-12-05"
//                    },
//                    "additionalneeds": "Breakfast"
//                }
//                """;
//    }


    public static Booking getBookingBody() {
        return new Booking("Adarsh", "Gupta", 1500);
    }

    public static String getAuthBody() {

        return """
                {
                    "username": "admin",
                    "password": "password123"
                }
                """;
    }
}
