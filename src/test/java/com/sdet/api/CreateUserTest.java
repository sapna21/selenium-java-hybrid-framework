
package com.sdet.api;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.sdet.apiUtils.APIBase;
import com.sdet.apiUtils.APIEndpoints;

import static io.restassured.RestAssured.*;
import io.restassured.response.Response;

public class CreateUserTest {

    @Test
    public void verifyCreateUser() {

        String requestBody = "{"
                + "\"name\":\"Sapna\","
                + "\"username\":\"sdetuser\","
                + "\"email\":\"sdetuser@example.com\""
                + "}";

       Response response = given()
            .spec(APIBase.getRequestSpecification())
            .body(requestBody)

        .when()
            .post(APIEndpoints.USERS);
       
       int userId = response.jsonPath().getInt("id"); 
       
       System.out.println("Created User ID: " + userId);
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