package bitcoin;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import org.testng.annotations.Test;

import static org.testng.Assert.assertEquals;

public class hi {

    @Test
    public void validateStatusCode200() {

        // ✅ (Optional fix if SSL issue occurs)
        RestAssured.useRelaxedHTTPSValidation();

        // ✅ Send GET request
        Response response = RestAssured
                .given()
                .when()
                .get("https://the-internet.herokuapp.com/status_codes/200");

        // ✅ Print status code
        int statusCode = response.getStatusCode();
        System.out.println("Status Code: " + statusCode);

        // ✅ Validate status code
        assertEquals(statusCode, 200, "Status code is not 200");
    }
}