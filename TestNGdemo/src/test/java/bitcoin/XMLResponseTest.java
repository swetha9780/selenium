package bitcoin;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import io.restassured.path.xml.XmlPath;

import org.testng.annotations.Test;

public class XMLResponseTest {

    @Test
    public void getBookingInXML() {

        // ✅ Optional SSL fix
        RestAssured.useRelaxedHTTPSValidation();

        // ✅ Send GET request with path param and XML headers
        Response response = RestAssured
                .given()
                .pathParam("id", 119)
                .header("Content-Type", "application/xml")
                .header("Accept", "application/xml")
                .when()
                .get("https://restful-booker.herokuapp.com/booking/{id}");

        // ✅ Print Status Code
        System.out.println("Status Code: " + response.getStatusCode());

        // ✅ Get response as String
        String xmlResponse = response.asString();

        // ✅ Print full XML response
        System.out.println("\nFull XML Response:");
        System.out.println(xmlResponse);

        // ✅ Parse XML
        XmlPath xml = new XmlPath(xmlResponse);

        // ✅ Extract values
        String firstName = xml.getString("booking.firstname");
        String lastName = xml.getString("booking.lastname");
        int totalPrice = xml.getInt("booking.totalprice");

        // ✅ Print extracted values
        System.out.println("\nFirst Name: " + firstName);
        System.out.println("Last Name: " + lastName);
        System.out.println("Total Price: " + totalPrice);
    }
}

