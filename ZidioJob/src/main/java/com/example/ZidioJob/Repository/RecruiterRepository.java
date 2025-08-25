package com.example.ZidioJob.Repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.ZidioJob.Entity.RecruiterProfile;

@Repository
public interface RecruiterRepository extends JpaRepository<RecruiterProfile, Long> {
	Optional<RecruiterProfile> findByRecruiterEmail(String recruiterEmail);
	
}	
