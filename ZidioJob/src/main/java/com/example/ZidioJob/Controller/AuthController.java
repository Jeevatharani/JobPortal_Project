package com.example.ZidioJob.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
//import org.springframework.security.core.userdetails.UserDetails;
//import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.ZidioJob.DTO.LoginRequest;
import com.example.ZidioJob.DTO.RegisterRequest;
import com.example.ZidioJob.Security.JwtUtility;
import com.example.ZidioJob.Service.AuthService;

@RestController
@RequestMapping("/api/auth")
public class AuthController {
	
	@Autowired
	private AuthService authService;
	
	@Autowired
	private JwtUtility jwtUtility;
	
//	@Autowired
//	private UserDetailsService userDetailsService;
	
	@PostMapping("/register")
	public ResponseEntity<String>register(@RequestBody RegisterRequest request)
	{
		return ResponseEntity.ok(authService.register(request));	
	}
	
	
	@PostMapping("/login")
	public ResponseEntity<String> login(@RequestBody LoginRequest request) {
	    return ResponseEntity.ok(authService.login(request));
	}
	
	@GetMapping("/validate")
	public ResponseEntity<String> validate(@RequestParam String token) {
	    boolean isValid = jwtUtility.validateToken(token); // Call new method
	    return isValid
	        ? ResponseEntity.ok("Valid Token")
	        : ResponseEntity.status(401).body("Invalid Token or Expired");
	}

	
//	@GetMapping("/validate")
//	public ResponseEntity<String> validate(@RequestParam String token) {
//	    String email = jwtUtility.extractEmail(token);
//	    UserDetails userDetails = userDetailsService.loadUserByUsername(email);
//	    
//	    boolean isValid = jwtUtility.validateToken(token, userDetails);
//
//	    return isValid
//	        ? ResponseEntity.ok("Valid Token")
//	        : ResponseEntity.status(401).body("Invalid Token");
//	}

//	@PostMapping("/login")
//	public ResponseEntity<String>login(@RequestBody LoginRequest request)
//	{
////		String token = authService.login(request);
////        return ResponseEntity.ok(token);
//		return ResponseEntity.ok(authService.login(request));
//	}
	
	
//	@GetMapping("/validate")
//	public ResponseEntity<String> validate(@RequestParam String token) {
//	    boolean isValid = JwtUtility.validateToken(token);  // now valid
//	    return isValid
//	        ? ResponseEntity.ok("Valid Token")
//	        : ResponseEntity.status(401).body("Invalid Token");
//	}



}
