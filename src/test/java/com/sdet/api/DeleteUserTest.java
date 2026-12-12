

package com.sdet.api;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.sdet.apiUtils.UserAPI;

import io.restassured.response.Response;
import io.qameta.allure.Description;
import io.qameta.allure.Feature;

@Feature("User API")
public class DeleteUserTest {

    private UserAPI userAPI = new UserAPI();

    @Test
    @Description("Verify that DELETE request deletes the user successfully")
    public void verifyDeleteUser() {

        // Given and When: Send DELETE request
        Response response = userAPI.deleteUser(1);

        // Then: Validate response
        Assert.assertEquals(response.getStatusCode(), 200,
                "Expected HTTP status code 200");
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