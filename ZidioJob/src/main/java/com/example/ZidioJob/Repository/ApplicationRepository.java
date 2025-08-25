package com.example.ZidioJob.Repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.ZidioJob.Entity.Application;

@Repository
public interface ApplicationRepository extends JpaRepository<Application,Long>
{
	Optional<Application>findByStudentEmailAndJobId(String studentEmail,Long jobId );
	List<Application>findByStudentEmail(String studentEmail);
	List<Application>findByJobId(Long jobId);
	//List<Application>findByJobTitle(String title );
}