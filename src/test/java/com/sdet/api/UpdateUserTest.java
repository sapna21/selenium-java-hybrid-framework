package com.sdet.api;

import org.testng.annotations.Test;

import com.sdet.apiUtils.APIBase;
import com.sdet.apiUtils.APIEndpoints;

import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;

public class UpdateUserTest {

    @Test
    public void verifyUpdateUser() {

        String requestBody = "{"
                + "\"email\":\"updated@example.com\""
                + "}";

        given()
            .spec(APIBase.getRequestSpecification())
            .body(requestBody)

        .when()
            .patch(APIEndpoints.SINGLE_USER,1)

        .then()
            .statusCode(200)
            .body("email", equalTo("updated@example.com"));
    }
}




/*
 * @Test public void verifyUpdateUser() {
 * 
 * String requestBody = "{" + "\"email\":\"updated@example.com\"" + "}";
 * 
 * given() .header("Content-Type", "application/json") .body(requestBody)
 * 
 * .when() .patch("https://jsonplaceholder.typicode.com/users/1")
 * 
 * .then() .statusCode(200) .body("email", equalTo("updated@example.com")); }
 */