package com.api.test;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.api.base.AuthService;
import com.api.base.UserProfileManagementService;
import com.api.models.request.LoginRequest;
import com.api.models.request.ProfileRequest;
import com.api.models.response.LoginResponse;
import com.api.models.response.UserProfileResponse;

import io.restassured.response.Response;

public class UpdateProfileTest {
	@Test
	public void updateProfileInfoTest() {
		
		LoginRequest loginRequest = new LoginRequest("uday1234","uday12345");
		AuthService authservice = new AuthService();
		Response response = authservice.login(loginRequest);
		//System.out.println(response.asPrettyString());
		LoginResponse loginResponse= response.as(LoginResponse.class);
		System.out.println(loginResponse.getToken());
		System.out.println(loginResponse.getUsername());
		
		System.out.println("---------------------");
		UserProfileManagementService userProfileManagementService = new UserProfileManagementService();
		response=userProfileManagementService.getProfile(loginResponse.getToken());
		System.out.println(response.asPrettyString());
		UserProfileResponse userProfileResponse = response.as(UserProfileResponse.class);
		Assert.assertEquals(userProfileResponse.getUsername(), "uday1234");
		
		System.out.println("---------------------");
		ProfileRequest profileRequest = new ProfileRequest.Builder()
				.firsName("Hareesh")
				.lastName("Pagadala")
				.email("Hareesh123456@gamil.com")
				.mobileNumber("9704760037")
				.build();
		response=userProfileManagementService.updateProfile(profileRequest, loginResponse.getToken());
		System.out.println(response.asPrettyString());
		
	}
}
