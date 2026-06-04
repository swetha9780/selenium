package bitcoin;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import org.testng.annotations.Test;

public class PathParamTest {

    @Test
    public void getPostWithPathParam() {

        // ✅ Optional (fix SSL issue if any)
        RestAssured.useRelaxedHTTPSValidation();

        // ✅ Send GET request with path parameter (id = 5)
        Response response = RestAssured
                .given()
                .pathParam("id", 5)
                .when()
                .get("https://jsonplaceholder.typicode.com/posts/{id}");

        // ✅ Print Status Code
        System.out.println("Status Code: " + response.getStatusCode());

        // ✅ Print Response Body
        System.out.println("Response Body:");
        System.out.println(response.asPrettyString());
    }
}

