package tests;

import base.BaseTest;
import org.junit.jupiter.api.Test;

import static io.restassured.RestAssured.given;

public class ApiHealthTest extends BaseTest {

    @Test
    public void checkApiHealth() {

        given()
                .spec(requestSpec())

                .when()
                .get("/ping")

                .then()
                .log().all()
                .statusCode(201);
    }
}