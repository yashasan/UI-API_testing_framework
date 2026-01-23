package api;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

public class APIClient {

    private static RequestSpecification request;

    /* Initialize base request */
    public static void init(String baseUri) {
        RestAssured.baseURI = baseUri;
        request = RestAssured.given()
                .header("Content-Type", "application/json");
    }

    /* GET request */
    public static Response get(String endpoint) {
        return request
                .when()
                .get(endpoint)
                .then()
                .extract()
                .response();
    }

    /* POST request */
    public static Response post(String endpoint, Object body) {
        return request
                .body(body)
                .when()
                .post(endpoint)
                .then()
                .extract()
                .response();
    }

    /* PUT request */
    public static Response put(String endpoint, Object body) {
        return request
                .body(body)
                .when()
                .put(endpoint)
                .then()
                .extract()
                .response();
    }

    /* DELETE request */
    public static Response delete(String endpoint) {
        return request
                .when()
                .delete(endpoint)
                .then()
                .extract()
                .response();
    }
}
