package bitcoin;
import io.restassured.RestAssured;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.Test;

public class BitcoinStatusCode404Test {

    @Test
    public void verifyStatusCode404ForBitcoinRate() {

        // ✅ Use working API but WRONG endpoint
        Response response = RestAssured
                .given()
                .when()
                .get("https://api.coinbase.com/invalid-endpoint");

        // Print response
        System.out.println("Response Body:");
        System.out.println(response.getBody().asString());

        // Get status code
        int actualStatusCode = response.getStatusCode();

        System.out.println("Status Code: " + actualStatusCode);

        // Assertion
        Assert.assertEquals(actualStatusCode, 404,
                "❌ Status Code is NOT 404");

        System.out.println("✅ Test Passed: Status Code is 404");
    }
}