package testcases;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;
import static org.hamcrest.Matchers.greaterThan;

import org.testng.annotations.Test;

import routers.Routes;

public class Products extends Baseclass {

    @Test(priority=1)
    public void testGetAllProducts() {
        given()
        .when()
            .get(Routes.GET_ALL_PRODUCTS)
        .then()
            .statusCode(200)
            .body("size()", greaterThan(0))
            .log().body();
    }

    @Test(priority=2)
    public void testGetSingleProduct() {
        given()
            .pathParam("id", 1)
        .when()
            .get(Routes.GET_PRODUCT_BY_ID)
        .then()
            .statusCode(200)
            .body("id", equalTo(1))
            .log().body();
    }
    
    
    //GET_PRODUCTS_WITH_LIMIT
    
    @Test(priority=3)
    public void testGET_PRODUCTS_WITH_LIMIT() {
    	
    	given()
    	.pathParam("limit", 4)
    	
    	.when()
    	
    	.get(Routes.GET_PRODUCTS_WITH_LIMIT)
    	
    	.then()
    	.statusCode(200)
    	.log().body()
    	.body("size()", equalTo(4));
    	
    	System.out.println("Test case is pass");
    	
    	
    }
}