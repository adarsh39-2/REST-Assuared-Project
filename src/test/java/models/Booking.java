package models;

public class Booking {

    public String firstname;
    public String lastname;
    public int totalprice;
    public boolean depositpaid;
    public BookingDates bookingdates;
    public String additionalneeds;

    public Booking(String firstname, String lastname, int totalprice) {
        this.firstname = firstname;
        this.lastname = lastname;
        this.totalprice = totalprice;
        this.depositpaid = true;
        this.bookingdates = new BookingDates();
        this.additionalneeds = "Breakfast";
    }

    public static class BookingDates {
        public String checkin = "2026-12-01";
        public String checkout = "2026-12-05";
    }
}