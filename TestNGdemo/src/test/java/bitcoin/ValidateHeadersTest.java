package bitcoin;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;

public class ValidateHeadersTest {

    @Test
    public void validateMultipleHeaders() {

        // Base URI
        RestAssured.baseURI = "https://restful-booker.herokuapp.com";

        // Request Body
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

        // Send POST request and validate headers
        Response response =
                given()
                        .header("Content-Type", "application/json")
                        .body(requestBody)
                        .when()
                        .post("/booking")
                        .then()
                        .statusCode(200)

                        // ✅ Validate multiple headers correctly
                        .headers(
                                "Content-Type", containsString("application/json"),
                                "Server", containsString("Heroku"),
                                "Content-Length", notNullValue(),
                                "X-Powered-By", equalTo("Express")
                        )

                        .extract()
                        .response();

        // ✅ Print response body
        System.out.println("===== RESPONSE BODY =====");
        response.prettyPrint();

        // ✅ Print headers
        System.out.println("\n===== RESPONSE HEADERS =====");
        response.getHeaders().forEach(header ->
                System.out.println(header.getName() + " : " + header.getValue())
        );
    }
}