package com.example.ZidioJob.Service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import com.example.ZidioJob.DTO.LoginRequest;
import com.example.ZidioJob.DTO.RegisterRequest;
import com.example.ZidioJob.Entity.User;
import com.example.ZidioJob.Entity.UserInfo;
import com.example.ZidioJob.Repository.UserInfoRepository;
import com.example.ZidioJob.Repository.UserRepository;
import com.example.ZidioJob.Security.JwtUtility;
@Service
public class AuthService {
	@Autowired
	private UserRepository userRepository;
	@Autowired
	private JwtUtility jwtUtility;
	@Autowired
	private UserInfoRepository userInfoRepository;

	
	public String register(RegisterRequest request) {
	    // Check if user already exists with this email
	    if (userRepository.findByEmail(request.email).isPresent()) {
	        throw new RuntimeException("User already exists with this email");
	    }

	    // Create new user
	    User user = new User();
	    user.setName(request.name);
	    user.setEmail(request.email);
	    user.setPassword(new BCryptPasswordEncoder().encode(request.password));
	    user.setRole(request.role);

	    userRepository.save(user);
	    
	 // ✅ Save to UserInfo table
	    UserInfo userInfo = new UserInfo();
	    userInfo.setEmail(request.email);
	    userInfo.setRole(request.role.toUpperCase());
	    userInfo.setActive(true);  // or false if you want admin to activate
	    userInfoRepository.save(userInfo);
	    
	    return "User registered successfully";
	}
	public String login(LoginRequest request)
	{
		User user = userRepository.findByEmail(request.email)
	            .orElseThrow(() -> new RuntimeException("User not found"));
		
		if(!new BCryptPasswordEncoder().matches(request.password,user.getPassword()))
		{
			throw new RuntimeException("Invalid password");
		}
		return jwtUtility.generateToken(user.getEmail());


}
}


//	public String register(RegisterRequest request)
//	{
//		User user = new User();
//		user.setName(request.name);
//		user.setEmail(request.email);
//		user.setPassword(new BCryptPasswordEncoder().encode(request.password));
//		user.setRole(request.role);
//		userRepository.save(user);
//		return "user Registered Successfully";
//	}
//		
	
		
		
	
		
