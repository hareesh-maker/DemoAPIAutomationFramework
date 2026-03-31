package com.api.test;

import org.testng.annotations.Test;

import com.api.base.AuthService;
import com.api.base.UserProfileManagementService;
import com.api.models.request.LoginRequest;
import com.api.models.response.LoginResponse;
import com.api.models.response.UserProfileResponse;

import io.restassured.response.Response;

public class GetProfileRequest {
	
	@Test
	public void getProfileInfoTest() {
		LoginRequest loginRequest = new LoginRequest("uday1234","uday12345");
		AuthService authservice = new AuthService();
		Response response = authservice.login(loginRequest);
		//System.out.println(response.asPrettyString());
		LoginResponse loginResponse= response.as(LoginResponse.class);
		System.out.println(loginResponse.getToken());
		
		UserProfileManagementService userProfileManagementService = new UserProfileManagementService();
		response = userProfileManagementService.getProfile(loginResponse.getToken());
		System.out.println(response.asPrettyString());
		UserProfileResponse userProfileResponse = response.as(UserProfileResponse.class);
		System.out.println(userProfileResponse.getUsername());
	}
	
	
}
