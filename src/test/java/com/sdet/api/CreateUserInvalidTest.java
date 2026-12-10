package com.sdet.api;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.sdet.apiUtils.APIBase;
import com.sdet.apiUtils.APIEndpoints;
import com.sdet.tests.RetryAnalyzer;

import io.restassured.response.Response;

import static io.restassured.RestAssured.given;

public class CreateUserInvalidTest {

    @Test(retryAnalyzer = RetryAnalyzer.class)
    public void verifyCreateUserWithoutEmail() {

        // Given: Prepare request with missing email
        String requestBody = "{"
                + "\"name\":\"Sapna\","
                + "\"username\":\"sdetuser\""
                + "}";

        // When: Send POST request
        Response response = given()
                .spec(APIBase.getRequestSpecification())
                .body(requestBody)
                .when()
                .post(APIEndpoints.USERS);

        // Print actual API response
        System.out.println("Status Code: " + response.getStatusCode());
        System.out.println("Response Body: " + response.asPrettyString());
        
        Assert.assertEquals(response.getStatusCode(), 400);
    }
}