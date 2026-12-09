package com.sdet.api;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.sdet.apiUtils.APIBase;
import com.sdet.apiUtils.APIEndpoints;
import com.sdet.apiUtils.APIExtentReport;

import io.restassured.response.Response;

import static io.restassured.RestAssured.given;

public class UpdateUserTest {

    @Test
    public void verifyUpdateUser() {

        // Given: Prepare request body
        String requestBody = "{"
                + "\"email\":\"updated@example.com\""
                + "}";

        
        APIExtentReport.logRequestBody(requestBody);

        // When: Send PATCH request
        Response response = given()
                .spec(APIBase.getRequestSpecification())
                .body(requestBody)
                .when()
                .patch(APIEndpoints.SINGLE_USER, 1);

        // Log API details in Extent Report
        
        APIExtentReport.logResponseBody(response.asPrettyString());
        
        APIExtentReport.logAPIDetails(
                "PATCH",
                "/users/1",
                response.getStatusCode()
        );
        
        APIExtentReport.logResponseTime(response.getTime());
        
        APIExtentReport.validateResponseTime(response.getTime());

        APIExtentReport.logInfo(
                "Updated Email: "
                + response.jsonPath().getString("email")
        );

        // Then: Validate response
        Assert.assertEquals(response.getStatusCode(), 200);

        Assert.assertEquals(
                response.jsonPath().getString("email"),
                "updated@example.com"
        );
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