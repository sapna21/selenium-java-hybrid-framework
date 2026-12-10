package com.sdet.api;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.sdet.apiUtils.APIBase;
import com.sdet.apiUtils.APIEndpoints;
import com.sdet.apiUtils.APIExtentReport;
import com.sdet.tests.RetryAnalyzer;

import io.restassured.response.Response;

import static io.restassured.RestAssured.given;

public class GetInvalidUserTest {

    @Test(retryAnalyzer = RetryAnalyzer.class)
    public void verifyInvalidUser() {

        // Given: Prepare the request
        // When: Request a user that does not exist
        Response response = given()
                .spec(APIBase.getRequestSpecification())
                .when()
                .get(APIEndpoints.SINGLE_USER, 999);

        // Then: Validate error response
        Assert.assertEquals(response.getStatusCode(), 404);
        
        APIExtentReport.validateResponseTime(response.getTime());
        
        APIExtentReport.logResponseTime(response.getTime());

    }
}