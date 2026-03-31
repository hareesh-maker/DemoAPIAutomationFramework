package com.api.test;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.api.base.AuthService;
import com.api.models.request.SignUpRequest;

import io.restassured.response.Response;

public class AccountCreationTest {
	
	@Test(description = "Verify if sinup API is working...")
	public void createAccountTest() {
		SignUpRequest signUpRequest=new SignUpRequest.Builder()
		.username("Hareesh1234")
		.password("Hareesh1234")
		.email("Hareesh1234@gmail.com")
		.firstName("Hareesh")
		.lastName("Pagadala")
		.mobileNumber("9704716707")
		.build();
		
		AuthService authService = new AuthService();
		Response response=authService.signup(signUpRequest);
		
		System.out.println(response.asPrettyString());
		//Assert.assertEquals(response.asPrettyString(), "User registered successfully!");
		Assert.assertEquals(response.getStatusCode(), 200);
		
	}
}
