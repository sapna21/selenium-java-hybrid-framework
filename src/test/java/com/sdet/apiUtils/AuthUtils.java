package com.sdet.apiUtils;

import io.restassured.specification.RequestSpecification;
import static io.restassured.RestAssured.given;



public class AuthUtils {
	
	
	//BearerToken

    public static RequestSpecification bearerToken(String token) {

        return given()
                .header("Authorization", "Bearer " + token);
    }

    
    //ApiKey
    public static RequestSpecification apiKey(String key) {

        return given()
                .header("x-api-key", key);
    }
    
    //BasicAuth
    public static RequestSpecification basicAuth(String username, String password) {

        return given()
                .auth()//configures authentication.
                .preemptive() //sends credentials with the initial request.
                .basic(username, password);
    }
    
    //Oauth2
    public static RequestSpecification oauth2(String accessToken) {

        return given()
                .auth()
                .oauth2(accessToken);
    }
}
