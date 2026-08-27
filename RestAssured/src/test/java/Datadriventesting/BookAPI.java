

package Datadriventesting;

import static io.restassured.RestAssured.given;

import io.restassured.http.ContentType;
import io.restassured.response.Response;
import org.json.JSONObject;
import org.testng.annotations.Test;

public class BookAPI {

    private static final String BASE_URL =
            "https://simple-books-api.glitch.me/orders";

    @Test
    public void submitAndDelete() {

        JSONObject data = new JSONObject()
                .put("bookId", 1)
                .put("customerName", "Muni");

        Response orderResponse = given()
                .baseUri(BASE_URL)
                .contentType(ContentType.JSON)
                .body(data.toString())
                .when()
                .post(BASE_URL)
                .then()
                .statusCode(201)
                .extract().response();

        String orderId = orderResponse.jsonPath()
                .getString("orderId");

        given()
                .baseUri(BASE_URL)
                .when()
                .delete("/order/{orderId}", orderId)
                .then()
                .statusCode(204);
    }
}
