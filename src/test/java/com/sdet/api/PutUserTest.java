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

        String requestBody = "{"
                + "\"name\":\"Updated User\","
                + "\"username\":\"updateduser\","
                + "\"email\":\"updated@example.com\""
                + "}";

        Response response = userAPI.putUser(1, requestBody);

        Assert.assertEquals(response.getStatusCode(), 200);
        Assert.assertEquals(response.jsonPath().getString("name"), "Updated User");
        Assert.assertEquals(response.jsonPath().getString("username"), "updateduser");
        Assert.assertEquals(response.jsonPath().getString("email"), "updated@example.com");
    }
}