
package com.sdet.api;


import com.sdet.apiUtils.APIBase;
import com.sdet.apiUtils.APIEndpoints;

import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;

import org.testng.annotations.Test;

public class GetUserTest {
	
	@Test
	
	public void verifyGetUser() {
		
		given()
			.spec(APIBase.getRequestSpecification())
		.when()
			.get(APIEndpoints.SINGLE_USER,1)
		.then()
		.statusCode(200) 
		.body("id", equalTo(1)) 
		.body("name",equalTo("Leanne Graham")) 
		.body("username", equalTo("Bret")) 
		.body("email",equalTo("Sincere@april.biz"))
		;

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