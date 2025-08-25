package com.example.ZidioJob.Controller;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.ZidioJob.DTO.StudentDto;
import com.example.ZidioJob.Entity.StudentProfile;
import com.example.ZidioJob.Repository.StudentRepository;
import com.example.ZidioJob.Service.StudentService;

@RestController
@RequestMapping("/api/students")
public class StudentController {
	
	@Autowired
	private StudentService studentService;
	
	@Autowired
	private StudentRepository studentRepository;

	
	@PostMapping("/profile")
	
	public ResponseEntity<String> save (@RequestBody StudentDto dto)
	{
		System.out.println("StudentController called");
		return ResponseEntity.ok(studentService.createOrUpdate(dto));
	}
	
	@GetMapping("/profile/{email}")
	
	public ResponseEntity<StudentDto> get (@PathVariable String email)
	{
		return ResponseEntity.ok(studentService.getProfile(email));
	}
	
	
	@PutMapping("/profile/{email}")
	public ResponseEntity<String> updateStudentProfile(@PathVariable String email, @RequestBody StudentProfile updatedProfile) {
	    Optional<StudentProfile> existingProfileOpt = studentRepository.findByEmail(email);
	    
	    if (existingProfileOpt.isEmpty()) {
	        return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Student not found");
	    }

	    StudentProfile existingProfile = existingProfileOpt.get();
	    
	    // Update only fields that are present in request
	    existingProfile.setName(updatedProfile.getName());
	    existingProfile.setUniversity(updatedProfile.getUniversity());
	    existingProfile.setDegree(updatedProfile.getDegree());
	    existingProfile.setYearOfStudy(updatedProfile.getYearOfStudy());
	    existingProfile.setResumeUrl(updatedProfile.getResumeUrl());
	    existingProfile.setLocation(updatedProfile.getLocation());
	    existingProfile.setSkills(updatedProfile.getSkills());

	    studentRepository.save(existingProfile);
	    
	    return ResponseEntity.ok("Student profile updated successfully");
	}
	
	@DeleteMapping("/profile/{email}")
	public ResponseEntity<String> deleteStudentProfile(@PathVariable String email) {
	    Optional<StudentProfile> studentOpt = studentRepository.findByEmail(email);
	    
	    if (studentOpt.isEmpty()) {
	        return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Student not found");
	    }

	    studentRepository.delete(studentOpt.get());
	    return ResponseEntity.ok("Student profile deleted successfully");
	}



}
