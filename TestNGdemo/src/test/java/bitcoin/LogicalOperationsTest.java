package bitcoin;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import io.restassured.path.json.JsonPath;

import org.testng.annotations.Test;

import static org.testng.Assert.*;

public class LogicalOperationsTest {

    @Test
    public void validateLogicalConditions() {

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

        // ✅ Parse JSON
        JsonPath json = response.jsonPath();

        // ✅ Extract values
        String firstname = json.getString("booking.firstname");
        String lastname = json.getString("booking.lastname");
        int totalprice = json.getInt("booking.totalprice");
        boolean depositpaid = json.getBoolean("booking.depositpaid");

        // ✅ AND condition
        assertTrue(firstname.equals("Jim") && lastname.equals("Brown"),
                "AND condition failed");

        // ✅ OR condition
        assertTrue(totalprice == 111 || totalprice == 100,
                "OR condition failed");

        // ✅ NOT condition
        assertFalse(!depositpaid,
                "NOT condition failed"); // depositpaid should be true

        System.out.println("✅ Logical conditions (AND, OR, NOT) passed");
    }
}
