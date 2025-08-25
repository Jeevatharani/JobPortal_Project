package com.example.ZidioJob.Repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.ZidioJob.Entity.StudentProfile;

@Repository
public interface StudentRepository extends JpaRepository<StudentProfile,Long> {
	Optional<StudentProfile> findByEmail(String email);
}