package com.api.test;

import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import com.api.base.AuthService;
import com.api.models.request.LoginRequest;
import com.api.models.response.LoginResponse;

import io.restassured.response.Response;

@Listeners(com.api.listeners.TestListener.class)
public class LoginAPITest2 {
	
	@Test(description = "Verify if login API is working...")
	public void LoginTest() {
		LoginRequest loginRequest = new LoginRequest("uday1234","uday12345");
		AuthService authservice = new AuthService();
		Response response = authservice.login(loginRequest);
		//System.out.println(response.asPrettyString());
		LoginResponse loginResponse= response.as(LoginResponse.class);
		
		System.out.println(response.asPrettyString());
		System.out.println(loginResponse.getToken());
		System.out.println(loginResponse.getType());
		System.out.println(loginResponse.getEmail());
		System.out.println(loginResponse.getId());
		
		Assert.assertTrue(loginResponse.getToken() != null);
		Assert.assertEquals(loginResponse.getId(), 1);
	}

}
