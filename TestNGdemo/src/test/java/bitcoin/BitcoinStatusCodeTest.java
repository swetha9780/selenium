package bitcoin;
import io.restassured.RestAssured;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.Test;

public class BitcoinStatusCodeTest {

    @Test
    public void verifyStatusCode200ForBitcoinRate() {

        // ✅ Working API (Coinbase)
        Response response = RestAssured
                .given()
                .when()
                .get("https://api.coinbase.com/v2/exchange-rates?currency=BTC");

        // Print response
        System.out.println("Response Body:");
        System.out.println(response.getBody().asString());

        // Get status code
        int statusCode = response.getStatusCode();

        System.out.println("Status Code: " + statusCode);

        // Assert
        Assert.assertEquals(statusCode, 200, "Status Code is NOT 200");

        System.out.println("✅ Test Passed: Status Code is 200");
    }
}

