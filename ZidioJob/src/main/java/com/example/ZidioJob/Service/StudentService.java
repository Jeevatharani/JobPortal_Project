package com.example.ZidioJob.Service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.ZidioJob.DTO.StudentDto;
import com.example.ZidioJob.Entity.StudentProfile;
import com.example.ZidioJob.Repository.StudentRepository;

@Service
public class StudentService {
	
	@Autowired
	private StudentRepository studentRepository;
	
	public String createOrUpdate(StudentDto dto)
	{
		
		StudentProfile student = studentRepository.findByEmail(dto.email).orElse(new StudentProfile());
		
		student.setName(dto.name);
		student.setEmail(dto.email);
		student.setUniversity(dto.university);
		student.setDegree(dto.degree);
		student.setYearOfStudy(dto.yearOfStudy);
		student.setResumeUrl(dto.resumeUrl);
		student.setLocation(dto.location);
		student.setSkills(dto.skills);
		
		studentRepository.save(student);
		return "Student profile saved successfully";
		
	}
	
	public StudentDto getProfile(String email)
	{
		StudentProfile s = studentRepository.findByEmail(email)
				.orElseThrow(() -> new RuntimeException("Student profile not found"));
		
		StudentDto dto = new StudentDto();
		
		dto.name = s.getName();
		dto.email = s.getEmail();
		dto.university = s.getUniversity();
		dto.degree = s.getDegree();
		dto.yearOfStudy = s.getYearOfStudy();
		dto.resumeUrl = s.getResumeUrl();
		dto.location = s.getLocation();
		dto.skills = s.getSkills();
		
		return dto ;
		
	}

}
