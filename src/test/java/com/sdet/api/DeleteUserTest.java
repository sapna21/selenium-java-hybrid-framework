
package com.sdet.api;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.sdet.apiUtils.UserAPI;

import io.restassured.response.Response;



public class DeleteUserTest {

	
	private UserAPI userAPI = new UserAPI();
    @Test
    public void verifyDeleteUser() {

        
    	Response response = userAPI.deleteUser(1);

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