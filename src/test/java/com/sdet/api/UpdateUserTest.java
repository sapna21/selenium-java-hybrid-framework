package com.sdet.api;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.sdet.apiUtils.UserAPI;

import io.restassured.response.Response;

public class UpdateUserTest {

	private UserAPI userAPI = new UserAPI();
    @Test
    public void verifyUpdateUser() {

       
        String requestBody = "{"
                + "\"email\":\"updated@example.com\""
                + "}";

        Response response = userAPI.patchUser(1, requestBody);
      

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