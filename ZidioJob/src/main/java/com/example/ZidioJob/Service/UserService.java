package com.example.ZidioJob.Service;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.ZidioJob.Entity.User;
import com.example.ZidioJob.Repository.UserRepository;

@Service
public class UserService {
	
	@Autowired
	private UserRepository userRepository;
	
	public Optional<User> getuserByEmail(String email)
	{
		return userRepository.findByEmail(email);
	}
	
	public User saveUser(User user)
	{
		return userRepository.save(user);

}
}
