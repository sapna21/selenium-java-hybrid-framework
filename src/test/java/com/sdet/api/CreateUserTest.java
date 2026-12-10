
package com.sdet.api;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.sdet.apiUtils.APIBase;
import com.sdet.apiUtils.APIEndpoints;
import com.sdet.apiUtils.APIExtentReport;
import com.sdet.tests.RetryAnalyzer;

import io.restassured.response.Response;

import static io.restassured.RestAssured.given;

public class CreateUserTest {

    @Test(retryAnalyzer = RetryAnalyzer.class)
    public void verifyCreateUser() {

        // Given: Prepare request body
        String requestBody = "{"
                + "\"name\":\"Sapna\","
                + "\"username\":\"sdetuser\","
                + "\"email\":\"sdetuser@example.com\""
                + "}";
        
        APIExtentReport.logRequestBody(requestBody);

        // When: Send POST request
        Response response = given()
                .spec(APIBase.getRequestSpecification())
                .body(requestBody)
                .when()
                .post(APIEndpoints.USERS);
        
        APIExtentReport.logResponseBody(response.asPrettyString());//It formats the JSON response with indentation, making it easier to read in the HTML report.

        // Extract generated user ID
        int userId = response.jsonPath().getInt("id");

        System.out.println("Created User ID: " + userId);

        // Log API details in Extent Report
        APIExtentReport.logAPIDetails(
                "POST",
                APIEndpoints.USERS,
                response.getStatusCode()
        );
        
        APIExtentReport.logResponseTime(response.getTime());
        
        APIExtentReport.validateResponseTime(response.getTime());

        APIExtentReport.logInfo("Created User ID: " + userId);

        // Then: Validate response
        Assert.assertEquals(response.statusCode(), 201);

        Assert.assertTrue(userId > 0);
    }
}



//response stores the API response.
//jsonPath() reads JSON response data.
//getInt("id") extracts the ID as an integer.
//userId stores that extracted value.



/*
 * @Test public void verifyCreateUser() {
 * 
 * String requestBody = "{" + "\"name\":\"Sapna\"," +
 * "\"username\":\"sdetuser\"," + "\"email\":\"sdetuser@example.com\"" + "}";
 * 
 * Response response = given() .header("Content-Type", "application/json")
 * .body(requestBody)
 * 
 * .when() .post("https://jsonplaceholder.typicode.com/users");
 * 
 * int userId = response.jsonPath().getInt("id");
 * 
 * System.out.println("Created User ID: " + userId);
 * Assert.assertEquals(response.statusCode(), 201); Assert.assertTrue(userId >
 * 0);
 * 
 * 
 * 
 * 
 * }
 */