package bitcoin;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import io.restassured.path.json.JsonPath;

import org.testng.annotations.Test;

import static org.testng.Assert.*;

public class MultipleAssertionsTest {

    @Test
    public void validateMultipleAssertions() {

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

        // ✅ Convert response to JSON
        JsonPath json = response.jsonPath();

        // ✅ Perform Multiple Assertions
        assertEquals(response.getStatusCode(), 200, "Invalid Status Code");

        assertNotNull(json.get("bookingid"), "Booking ID is null");

        assertEquals(json.getString("booking.firstname"), "Jim");
        assertEquals(json.getString("booking.lastname"), "Brown");

        assertEquals(json.getInt("booking.totalprice"), 111);
        assertTrue(json.getBoolean("booking.depositpaid"));

        assertEquals(json.getString("booking.bookingdates.checkin"), "2018-01-01");
        assertEquals(json.getString("booking.bookingdates.checkout"), "2019-01-01");

        assertEquals(json.getString("booking.additionalneeds"), "Breakfast");

        System.out.println("✅ All assertions passed successfully");
    }
}