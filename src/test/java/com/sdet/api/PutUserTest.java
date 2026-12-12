
package com.sdet.api;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.sdet.apiUtils.UserAPI;

import io.restassured.response.Response;
import io.qameta.allure.Description;
import io.qameta.allure.Feature;

@Feature("User API")
public class PutUserTest {

    private UserAPI userAPI = new UserAPI();

    @Test
    @Description("Verify that PUT request updates the user details")
    public void verifyPutUser() {

        // Given: Prepare request body
        String requestBody = "{"
                + "\"name\":\"Updated User\","
                + "\"username\":\"updateduser\","
                + "\"email\":\"updated@example.com\""
                + "}";

        // When: Send PUT request
        Response response = userAPI.putUser(1, requestBody);

        // Then: Validate response
        Assert.assertEquals(response.getStatusCode(), 200,
                "Expected HTTP status code 200");

        Assert.assertEquals(response.jsonPath().getString("name"),
                "Updated User", "Name should be updated");

        Assert.assertEquals(response.jsonPath().getString("username"),
                "updateduser", "Username should be updated");

        Assert.assertEquals(response.jsonPath().getString("email"),
                "updated@example.com", "Email should be updated");
    }
}
