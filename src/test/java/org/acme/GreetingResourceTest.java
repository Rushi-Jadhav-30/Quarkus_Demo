package org.acme;

import io.quarkus.test.junit.QuarkusTest;
import org.junit.jupiter.api.Test;

import static io.restassured.RestAssured.given;
import static org.hamcrest.CoreMatchers.containsString;

@QuarkusTest
class GreetingResourceTest {

    @Test
    void testMobileCrudFlow() {
        given()
                .contentType("text/plain")
                .body("Pixel")
                .when().post("/mobile")
                .then()
                .statusCode(201)
                .body(containsString("Pixel"));

        given()
                .when().get("/mobile")
                .then()
                .statusCode(200)
                .body(containsString("Pixel"));

        given()
                .when().delete("/mobile/Pixel")
                .then()
                .statusCode(200);
    }
}
