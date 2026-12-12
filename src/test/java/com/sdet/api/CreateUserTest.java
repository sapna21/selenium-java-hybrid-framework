
package com.sdet.api;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.sdet.apiUtils.UserAPI;

import io.restassured.response.Response;
import io.qameta.allure.Description;
import io.qameta.allure.Feature;

@Feature("User API")
public class CreateUserTest {

    private UserAPI userAPI = new UserAPI();

    @Test
    @Description("Verify that POST request creates a new user successfully")
    public void verifyCreateUser() {

        // Given: Prepare request body
        String requestBody = "{"
                + "\"name\":\"Sapna\","
                + "\"username\":\"sdetuser\","
                + "\"email\":\"sdetuser@example.com\""
                + "}";

        // When: Send POST request
        Response response = userAPI.createUser(requestBody);

        // Extract generated user ID
        int userId = response.jsonPath().getInt("id");
        System.out.println("Created User ID: " + userId);

        // Then: Validate response
        Assert.assertEquals(response.statusCode(), 201,
                "Expected HTTP status code 201");

        Assert.assertTrue(userId > 0,
                "Generated user ID should be positive");

        Assert.assertEquals(response.jsonPath().getString("name"), "Sapna");
        Assert.assertEquals(response.jsonPath().getString("username"), "sdetuser");
        Assert.assertEquals(response.jsonPath().getString("email"), "sdetuser@example.com");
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