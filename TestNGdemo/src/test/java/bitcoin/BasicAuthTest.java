package bitcoin;

import io.restassured.RestAssured;
import io.restassured.response.Response;

import org.testng.annotations.Test;

import static org.testng.Assert.*;

public class BasicAuthTest {

    @Test
    public void verifyBasicAuthAPI() {

        // ✅ Ignore SSL (Fix for PKIX error)
        RestAssured.useRelaxedHTTPSValidation();

        Response response =
                RestAssured.given()
                        .auth().basic("postman", "password")
                        .when()
                        .get("https://postman-echo.com/basic-auth");

        System.out.println("Response: " + response.asString());

        // ✅ Validate status code
        assertEquals(response.getStatusCode(), 200);

        // ✅ Validate response
        boolean authenticated = response.jsonPath().getBoolean("authenticated");

        assertTrue(authenticated);
    }
}
