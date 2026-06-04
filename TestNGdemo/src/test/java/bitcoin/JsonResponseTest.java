package bitcoin;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import io.restassured.path.json.JsonPath;

import org.testng.annotations.Test;

public class JsonResponseTest {

    @Test
    public void getBookingDetails() {

        // ✅ Optional SSL fix
        RestAssured.useRelaxedHTTPSValidation();

        // ✅ Send GET request
        Response response = RestAssured
                .given()
                .when()
                .get("https://restful-booker.herokuapp.com/booking");

        // ✅ Print Status Code
        System.out.println("Status Code: " + response.getStatusCode());

        // ✅ Get response body
        String responseBody = response.getBody().asString();

        // ✅ Parse response into JSON
        JsonPath json = new JsonPath(responseBody);

        // ✅ Print full JSON
        System.out.println("\nFull JSON Response:");
        System.out.println(responseBody);

        // ✅ Print some JSON values (example: first booking id)
        int firstBookingId = json.getInt("bookingid[0]");
        System.out.println("\nFirst Booking ID: " + firstBookingId);

        // ✅ Print total number of bookings
        int size = json.getList("$").size();
        System.out.println("Total Bookings Count: " + size);
    }
}

