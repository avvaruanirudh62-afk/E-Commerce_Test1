package api;

import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;
import static io.restassured.internal.print.ResponsePrinter.print;


public class ProductApiTests extends BaseApi {

    @Test(description = "Validate products API response")
    public void getProductsTest() {
        Response response =
                given()
                        .when()
                        .get("/products")
                        .then()
                        .extract().response();

        Assert.assertEquals(response.statusCode(), 200);
        Assert.assertTrue(response.jsonPath().getList("$").size() > 0,
                "Product list is empty");

        String firstTitle = response.jsonPath().getString("[0].title");
        Assert.assertNotNull(firstTitle);
    }
}