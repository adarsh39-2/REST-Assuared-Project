package tests;

import base.BaseTest;
import org.junit.jupiter.api.Test;

import static io.restassured.RestAssured.given;
import static io.restassured.module.jsv.JsonSchemaValidator.matchesJsonSchemaInClasspath;

public class SchemaTest extends BaseTest {

    @Test
    public void validateBookingSchema() {

        int bookingId = given()
                .spec(requestSpec())
                .body(utils.TestData.getBookingBody())

                .when()
                .post("/booking")

                .then()
                .statusCode(200)
                .extract()
                .path("bookingid");


        given()
                .spec(requestSpec())

                .when()
                .get("/booking/" + bookingId)

                .then()
                .log().all()
                .statusCode(200)
                .body(matchesJsonSchemaInClasspath("booking-schema.json"));
    }
}