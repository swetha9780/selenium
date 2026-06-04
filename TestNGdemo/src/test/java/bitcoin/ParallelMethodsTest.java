package bitcoin;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import org.testng.annotations.Test;

import static org.testng.Assert.assertEquals;

public class ParallelMethodsTest {

    @Test
    public void testGetUsers() {

        RestAssured.useRelaxedHTTPSValidation();

        Response response = RestAssured
                .given()
                .when()
                .get("https://jsonplaceholder.typicode.com/users");

        System.out.println("Thread: " + Thread.currentThread().getId() + " - testGetUsers");
        System.out.println(response.getStatusCode());

        assertEquals(response.getStatusCode(), 200);
    }

    @Test
    public void testGetPosts() {

        RestAssured.useRelaxedHTTPSValidation();

        Response response = RestAssured
                .given()
                .when()
                .get("https://jsonplaceholder.typicode.com/posts");

        System.out.println("Thread: " + Thread.currentThread().getId() + " - testGetPosts");
        System.out.println(response.getStatusCode());

        assertEquals(response.getStatusCode(), 200);
    }

    @Test
    public void testGetComments() {

        RestAssured.useRelaxedHTTPSValidation();

        Response response = RestAssured
                .given()
                .when()
                .get("https://jsonplaceholder.typicode.com/comments");

        System.out.println("Thread: " + Thread.currentThread().getId() + " - testGetComments");
        System.out.println(response.getStatusCode());

        assertEquals(response.getStatusCode(), 200);
    }
}