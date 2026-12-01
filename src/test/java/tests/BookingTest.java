package tests;

import base.BaseTest;
import org.junit.jupiter.api.Test;
import utils.TestData;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;
import static utils.TestData.getBookingBody;

public class BookingTest extends BaseTest {

    // CREATE BOOKING
    @Test
    public void createBooking() {

        given()
                .spec(requestSpec())
                .body(getBookingBody())
                .when()
                .post("/booking")

                .then()
                .log().all()
                .statusCode(200)
                .body("booking.firstname", equalTo("Adarsh"));
    }


    // GET ALL BOOKING IDS
    @Test
    public void getAllBookingIds() {

        given().spec(requestSpec())

                .when().get("/booking")

                .then().log().all().statusCode(200);
    }


    // GET BOOKING BY ID
    @Test
    public void getBookingById() {

        int bookingId = createBookingAndGetId();

        given()
                .spec(requestSpec())

                .when()
                .get("/booking/" + bookingId)

                .then()
                .log().all()
                .statusCode(200).body("firstname", equalTo("Adarsh")).body("lastname", equalTo("Gupta"));
    }


    // UPDATE BOOKING USING PUT
    @Test
    public void updateBooking() {

        int bookingId = createBookingAndGetId();
        String token = generateToken();

        String updateBody = """
                {
                    "firstname": "Adarsh",
                    "lastname": "Gupta",
                    "totalprice": 5000,
                    "depositpaid": true,
                    "bookingdates": {
                        "checkin": "2026-12-01",
                        "checkout": "2026-12-05"
                    },
                    "additionalneeds": "Dinner"
                }
                """;

        given()
                .spec(requestSpec())
                .cookie("token", token)
                .body(updateBody)

                .when()
                .put("/booking/" + bookingId)

                .then()
                .log().all()
                .statusCode(200).body("totalprice", equalTo(5000));
    }


    // PARTIALLY UPDATE BOOKING USING PATCH
    @Test
    public void patchBooking() {

        int bookingId = createBookingAndGetId();
        String token = generateToken();

        String patchBody = """
                {
                    "firstname": "Dev"
                }
                """;

        given().spec(requestSpec()).cookie("token", token).body(patchBody)

                .when().patch("/booking/" + bookingId)

                .then().log().all().statusCode(200).body("firstname", equalTo("Dev"));
    }


    // DELETE BOOKING
    @Test
    public void deleteBooking() {

        int bookingId = createBookingAndGetId();
        String token = generateToken();

        given().spec(requestSpec()).cookie("token", token)

                .when().delete("/booking/" + bookingId)

                .then().log().all().statusCode(201);
    }


    // REUSABLE METHOD TO CREATE BOOKING AND GET ID
    private int createBookingAndGetId() {

        return given().spec(requestSpec()).body(getBookingBody())

                .when().post("/booking")

                .then().statusCode(200).extract().path("bookingid");
    }


    // REUSABLE METHOD TO GENERATE TOKEN
    private String generateToken() {

        return given().spec(requestSpec()).body(TestData.getAuthBody())

                .when().post("/auth")

                .then().statusCode(200).extract().path("token");
    }
}