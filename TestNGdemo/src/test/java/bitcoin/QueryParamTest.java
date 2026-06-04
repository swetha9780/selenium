package bitcoin;
import io.restassured.RestAssured;
import io.restassured.response.Response;
import org.testng.annotations.Test;

public class QueryParamTest {

    @Test
    public void getUsersWithQueryParams() {

        // ✅ Ignore SSL (optional safety)
        RestAssured.useRelaxedHTTPSValidation();

        // ✅ Send GET request with double query params
        Response response = RestAssured
                .given()
                .queryParam("page", 2)
                .queryParam("id", 5)
                .when()
                .get("https://reqres.in/api/users");

        // ✅ Print full response
        System.out.println("Response Body:");
        System.out.println(response.asPrettyString());

        // ✅ Print status code
        System.out.println("Status Code: " + response.getStatusCode());
    }
}