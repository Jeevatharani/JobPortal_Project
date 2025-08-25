package com.example.ZidioJob.Repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.ZidioJob.Entity.User;

@Repository
public interface UserRepository extends JpaRepository<User , Long> {
	Optional<User> findByEmail(String email);
}
