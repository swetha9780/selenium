package bitcoin;


import io.restassured.RestAssured;
import io.restassured.response.Response;

import org.testng.annotations.Test;

import java.util.HashMap;
import java.util.Map;

import static org.testng.Assert.*;

public class HeadersMapTest {

    @Test
    public void getAuthTokenUsingHeadersMap() {

        // ✅ Optional SSL fix
        RestAssured.useRelaxedHTTPSValidation();

        // ✅ Request body
        String requestBody = "{\n" +
                "    \"username\" : \"admin\",\n" +
                "    \"password\" : \"password123\"\n" +
                "}";

        // ✅ Create headers using Map
        Map<String, String> headers = new HashMap<>();
        headers.put("Content-Type", "application/json");
        headers.put("Accept", "application/json");

        // ✅ Send POST request
        Response response = RestAssured
                .given()
                .headers(headers)        // ✅ pass headers as map
                .body(requestBody)
                .when()
                .post("https://restful-booker.herokuapp.com/auth");

        // ✅ Print response
        System.out.println("Status Code: " + response.getStatusCode());
        System.out.println("Response Body:");
        System.out.println(response.asPrettyString());

        // ✅ Validate response
        assertEquals(response.getStatusCode(), 200);

        // ✅ Validate token exists
        String token = response.jsonPath().getString("token");
        assertNotNull(token, "Token not found in response");

        System.out.println("✅ Token generated: " + token);
    }
}
