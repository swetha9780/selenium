package bitcoin;

import io.restassured.RestAssured;
import io.restassured.response.Response;

import org.testng.annotations.Test;

import static org.testng.Assert.assertTrue;

public class ExistenceCheckTest {

    @Test
    public void validateKeyExists() {

        // ✅ Optional SSL fix
        RestAssured.useRelaxedHTTPSValidation();

        // ✅ Request Body
        String requestBody = "{\n" +
                "    \"firstname\": \"Jim\",\n" +
                "    \"lastname\": \"Brown\",\n" +
                "    \"totalprice\": 111,\n" +
                "    \"depositpaid\": true,\n" +
                "    \"bookingdates\": {\n" +
                "        \"checkin\": \"2018-01-01\",\n" +
                "        \"checkout\": \"2019-01-01\"\n" +
                "    },\n" +
                "    \"additionalneeds\": \"Breakfast\"\n" +
                "}";

        // ✅ Send POST request
        Response response = RestAssured
                .given()
                .header("Content-Type", "application/json")
                .body(requestBody)
                .when()
                .post("https://restful-booker.herokuapp.com/booking");

        // ✅ Print response
        System.out.println("Status Code: " + response.getStatusCode());
        System.out.println("Response Body:");
        System.out.println(response.asPrettyString());

        // ✅ Convert response to string
        String responseBody = response.asString();

        // ✅ Existence Check (check if key exists)
        boolean bookingIdExists = responseBody.contains("bookingid");
        boolean firstNameExists = responseBody.contains("firstname");

        // ✅ Assertions
        assertTrue(bookingIdExists, "bookingid not found in response");
        assertTrue(firstNameExists, "firstname not found in response");

        System.out.println("✅ bookingid exists");
        System.out.println("✅ firstname exists");
    }
}
