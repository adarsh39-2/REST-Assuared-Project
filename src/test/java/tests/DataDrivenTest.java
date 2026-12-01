package tests;

import base.BaseTest;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.MethodSource;
import org.junit.jupiter.params.provider.ValueSource;

import java.util.stream.Stream;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;

public class DataDrivenTest extends BaseTest {

    @ParameterizedTest
    @ValueSource(strings = {"Adarsh", "Rahul", "Amit"})
    public void createBookingWithValueSource(String firstname) {

        String body = """
                {
                    "firstname": "%s",
                    "lastname": "Gupta",
                    "totalprice": 1500,
                    "depositpaid": true,
                    "bookingdates": {
                        "checkin": "2026-12-01",
                        "checkout": "2026-12-05"
                    },
                    "additionalneeds": "Breakfast"
                }
                """.formatted(firstname);

        given().spec(requestSpec()).body(body)

                .when().post("/booking")

                .then().statusCode(200).body("booking.firstname", equalTo(firstname)).log().all();
    }


    @ParameterizedTest
    @CsvSource({"Adarsh, Gupta, 1500", "Rahul, Sharma, 2000", "Amit, Kumar, 3000"})
    public void createBookingWithCSVResource(String firstname, String lastname, int price) {

        String body = """
                {
                    "firstname": "%s",
                    "lastname": "%s",
                    "totalprice": %d,
                    "depositpaid": true,
                    "bookingdates": {
                        "checkin": "2026-12-01",
                        "checkout": "2026-12-05"
                    },
                    "additionalneeds": "Breakfast"
                }
                """.formatted(firstname, lastname, price);

        given().spec(requestSpec()).body(body)

                .when().post("/booking")

                .then().statusCode(200).body("booking.firstname", equalTo(firstname)).body("booking.lastname", equalTo(lastname)).body("booking.totalprice", equalTo(price));
    }



}
