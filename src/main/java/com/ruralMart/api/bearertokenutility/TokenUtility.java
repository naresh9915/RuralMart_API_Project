package com.ruralMart.api.bearertokenutility;

import org.json.JSONObject;

import io.restassured.response.Response;
import io.restassured.http.ContentType;

import static io.restassured.RestAssured.*;

public class TokenUtility {

    public static String getToken() {

        JSONObject obj = new JSONObject();

        obj.put("email", "naresh9915@gmail.com");
        obj.put("password", "Patna@0608");
        obj.put("role", "SHOPPER");

        Response res = given()
        		.relaxedHTTPSValidation()
                .contentType(ContentType.JSON)
                .body(obj.toString())
        .when()
                .post("https://www.shoppersstack.com/shopping/users/login")

        .then()
        .statusCode(200)
        .extract().response();

        String token = res.jsonPath().getString("data.jwtToken");

        return token;
    }
}
