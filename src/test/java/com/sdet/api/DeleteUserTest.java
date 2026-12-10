
package com.sdet.api;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.sdet.apiUtils.APIBase;
import com.sdet.apiUtils.APIEndpoints;
import com.sdet.apiUtils.APIExtentReport;
import com.sdet.tests.RetryAnalyzer;

import io.restassured.response.Response;

import static io.restassured.RestAssured.given;

public class DeleteUserTest {

    @Test(retryAnalyzer = RetryAnalyzer.class)
    public void verifyDeleteUser() {

        // Given: Prepare the request
        // When: Send DELETE request
        Response response = given()
                .spec(APIBase.getRequestSpecification())
                .when()
                .delete(APIEndpoints.SINGLE_USER, 1);

        // Log API details in Extent Report
        
        APIExtentReport.logResponseBody(response.asPrettyString()); 
        
        APIExtentReport.logAPIDetails(
                "DELETE",
                "/users/1",
                response.getStatusCode()
        );
        
        APIExtentReport.logResponseTime(response.getTime());
        
        APIExtentReport.validateResponseTime(response.getTime());

        APIExtentReport.logInfo("Delete request executed");

        // Then: Validate response
        Assert.assertEquals(response.getStatusCode(), 200);
    }
}








/*
 * @Test public void verifyDeleteUser() {
 * 
 * given()
 * 
 * .when() .delete("https://jsonplaceholder.typicode.com/users/1")
 * 
 * .then() .statusCode(200); }
 */