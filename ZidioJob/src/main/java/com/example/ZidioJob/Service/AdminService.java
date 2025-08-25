package com.example.ZidioJob.Service;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.ZidioJob.DTO.UserInfoResponse;
import com.example.ZidioJob.DTO.UserInfoUpdateRequest;
import com.example.ZidioJob.Entity.UserInfo;
import com.example.ZidioJob.Repository.UserInfoRepository;

@Service
public class AdminService {
	
	@Autowired
	private UserInfoRepository userInfoRepository;
	
	public UserInfoResponse updateUserStatus(UserInfoUpdateRequest request)
	{
		UserInfo user = userInfoRepository.findByEmail(request.email)
				.orElseThrow (()-> new RuntimeException("User not found"));
		
		user.setActive(request.isActive);
		UserInfo saved = userInfoRepository.save(user);	
		return toResponse(saved);
	}
	
	public List<UserInfoResponse>getAllUsers()
	{
		return userInfoRepository.findAll()
				.stream()
				.map(this::toResponse)
				.collect(Collectors.toList());
	}
	
	 public List<UserInfoResponse> getUsersByRole(String role)
	 	{
	        return userInfoRepository.findByRole(role.toUpperCase())
	                .stream()
	                .map(this::toResponse)
	                .collect(Collectors.toList());
	    }
	 
	 public UserInfoResponse toResponse(UserInfo user) {
	        return new UserInfoResponse(user.getEmail(), user.getRole(), user.getIsActive());
	    }
}

