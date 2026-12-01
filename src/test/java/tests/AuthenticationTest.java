package tests;

import base.BaseTest;
import org.junit.jupiter.api.Test;

import static io.restassured.RestAssured.given;
import static org.junit.jupiter.api.Assertions.assertNotNull;

public class AuthenticationTest extends BaseTest {

    @Test
    public void generateToken() {

        String token = given()
                              .spec(requestSpec())
                               .body(utils.TestData.getAuthBody())

                .when()
                       .post("/auth")

                .then()
                       .log().all()
                       .statusCode(200)
                       .extract().path("token");

        assertNotNull(token);
    }
}