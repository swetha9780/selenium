package bitcoin;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import org.testng.annotations.Test;

import static org.testng.Assert.assertEquals;

public class JenkinsIntegrationTest {

    @Test
    public void verifyGetAPI() {

        RestAssured.useRelaxedHTTPSValidation();

        // ✅ Replace YOUR_REAL_API_KEY below
        String apiKey = "YOUR_REAL_API_KEY";

        Response response = RestAssured
                .given()
                .header("x-api-key", apiKey)   // ✅ REQUIRED
                .when()
                .get("https://reqres.in/api/users?page=2");

        System.out.println("Status Code: " + response.getStatusCode());
        System.out.println(response.asPrettyString());

        assertEquals(response.getStatusCode(), 200);
    }
}