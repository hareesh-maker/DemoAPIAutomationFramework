package com.api.test;

import org.testng.Assert;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.*; //improve redability
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

public class LoginAPITest {
	
	@Test(description = "Verify if login API is working...")
	public void LoginTest() {
		
//		baseURI="http://64.227.160.186:8080";
//		RequestSpecification x = RestAssured.given();
//		RequestSpecification y = x.header("Content-Type", "application/json");
//		RequestSpecification z = y.body("{ \"name\": \"Harsh\", \"job\": \"QA\" }");
//		Response response = z.post("/api/users");
		
		Response response =given().baseUri("http://64.227.160.186:8080")
				.header("Content-type","application/json")
				.body("{\"username\": \"uday1234\", \"password\": \"uday12345\"}")
				.post("/api/auth/login");


        System.out.println("Response: " + response.asPrettyString());
        Assert.assertEquals(response.getStatusCode(),200);
	}
}
