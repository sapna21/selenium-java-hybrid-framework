
package com.sdet.api;

import org.testng.annotations.Test;

import com.sdet.apiUtils.APIBase;
import com.sdet.apiUtils.APIEndpoints;

import static io.restassured.RestAssured.*;

public class DeleteUserTest {

	
	  @Test 
	  public void verifyDeleteUser() {
	  
		  given() 
		  		.spec(APIBase.getRequestSpecification())
		  
		  .when() 
		  		.delete(APIEndpoints.SINGLE_USER,1)
		  
		  .then() 
		  		.statusCode(200); }
		 
	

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