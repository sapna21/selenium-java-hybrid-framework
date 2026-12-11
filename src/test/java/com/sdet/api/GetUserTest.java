
package com.sdet.api;


import com.sdet.apiUtils.APIBase;
import com.sdet.apiUtils.APIEndpoints;
import com.sdet.apiUtils.APIExtentReport;

import static io.restassured.RestAssured.*;
import static io.restassured.module.jsv.JsonSchemaValidator.matchesJsonSchemaInClasspath;

import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.Test;

import io.qameta.allure.Allure;
import java.io.ByteArrayInputStream;
import java.nio.charset.StandardCharsets;

public class GetUserTest {
	
	@Test
	
	public void verifyGetUser() {
		
		
		// Given: Prepare the request
	    Response response =	given()
			.spec(APIBase.getRequestSpecification())
			

        // When: Send GET request	
		.when()
			.get(APIEndpoints.SINGLE_USER,1);
	    
	    
		// creates attachment named API Request in Allure Report
	    
	    Allure.addAttachment(
	            "API Request",
	            "GET /users/1"
	    );
	    
	    Allure.addAttachment(
	            "API Response Status",
	            String.valueOf(response.getStatusCode())
	    );
	    
	    Allure.addAttachment(
	            "API Response Body",
	            "application/json",
	            new ByteArrayInputStream(
	                    response.asPrettyString().getBytes(StandardCharsets.UTF_8)
	            ),
	            ".json"
	    );
		
		// Capture API details in Extent Report
	    
	    	APIExtentReport.logResponseBody(response.asPrettyString());
	    
			APIExtentReport.logAPIDetails(
			        "GET",
			        "/users/1",
			        response.getStatusCode()
			);
			
			APIExtentReport.logResponseTime(response.getTime());//get response time
			
			APIExtentReport.validateResponseTime(response.getTime()); //validate response time
			
			
			// Then: Validate response
			 Assert.assertEquals(response.getStatusCode(), 200);

		        Assert.assertEquals(
		                response.jsonPath().getInt("id"), 1
		        );

		        Assert.assertEquals(
		                response.jsonPath().getString("name"),
		                "Leanne Graham"
		        );

		        Assert.assertEquals(
		                response.jsonPath().getString("username"),
		                "Bret"
		        );

		        Assert.assertEquals(
		                response.jsonPath().getString("email"),
		                "Sincere@april.biz"
		        );
		        
		     // Validate JSON response structure
		        response.then()
		                .assertThat()
		                .body(matchesJsonSchemaInClasspath("user-schema.json"));
	}
	
	
	

   
}




/*
 * @Test public void verifyGetUser() {
 * 
 * given() .when() .get("https://jsonplaceholder.typicode.com/users/1") .then()
 * .statusCode(200) .body("id", equalTo(1)) .body("name",
 * equalTo("Leanne Graham")) .body("username", equalTo("Bret")) .body("email",
 * equalTo("Sincere@april.biz")); }
 */