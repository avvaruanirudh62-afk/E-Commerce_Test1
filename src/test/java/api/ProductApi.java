package api;

import io.restassured.RestAssured;
import io.restassured.response.Response;

import static io.restassured.RestAssured.given;

public class ProductApi {

    static {
        RestAssured.baseURI = "https://fakestoreapi.com";
    }

//    public static boolean isProductPresent(String productName) {
//
//        Response response =
//                given()
//                        .when()
//                        .get("/products");
//
//        return response.jsonPath()
//                .getList("title")
//                .stream()
//                .anyMatch(title -> title.toString()
//                        .toLowerCase()
//                        .contains(productName.toLowerCase()));
//    }

    public static boolean isProductServiceUp() {

        Response response =
                given()
                        .when()
                        .get("/products");

        return response.statusCode() == 200
                && response.jsonPath().getList("$").size() > 0;
    }

}