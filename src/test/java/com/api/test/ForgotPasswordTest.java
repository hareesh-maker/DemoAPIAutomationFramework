package com.api.test;

import org.testng.annotations.Test;

import com.api.base.AuthService;

import io.restassured.response.Response;

public class ForgotPasswordTest {
	
	@Test(description = "Verify if forgotpassword API is working...")
	
	public void forgotPassword() {
		AuthService authService = new AuthService();
		Response response= authService.forgotPassword("Hareesh12345@gmail.com");
		System.out.println(response.asPrettyString());
	}

}
