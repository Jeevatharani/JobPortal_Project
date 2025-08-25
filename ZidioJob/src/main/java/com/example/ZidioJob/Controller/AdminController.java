package com.example.ZidioJob.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.ZidioJob.DTO.UserInfoResponse;
import com.example.ZidioJob.DTO.UserInfoUpdateRequest;
import com.example.ZidioJob.Entity.Application;
import com.example.ZidioJob.Entity.JobListing;
import com.example.ZidioJob.Entity.RecruiterProfile;
import com.example.ZidioJob.Entity.StudentProfile;
import com.example.ZidioJob.Repository.ApplicationRepository;
import com.example.ZidioJob.Repository.JobRepository;
import com.example.ZidioJob.Repository.RecruiterRepository;
import com.example.ZidioJob.Repository.StudentRepository;
import com.example.ZidioJob.Service.AdminService;

@RestController
@RequestMapping("/api/admin")
public class AdminController {

    @Autowired
    private AdminService adminService;

    @PutMapping("/user/status")
    public UserInfoResponse updateUserStatus(@RequestBody UserInfoUpdateRequest request) {
        return adminService.updateUserStatus(request);
    }

    @GetMapping("/users")
    public List<UserInfoResponse> getAllUsers() {
        return adminService.getAllUsers();
    }

    @GetMapping("/users/{role}")
    public List<UserInfoResponse> getUserByRole(@PathVariable String role) {
        return adminService.getUsersByRole(role);
    }

    // OPTIONAL: Get All Jobs
    @Autowired
    private JobRepository jobRepository;

    @GetMapping("/jobs")
    public List<JobListing> getAllJobs() {
        return jobRepository.findAll();
    }

    // OPTIONAL: Get All Student Profiles
    @Autowired
    private StudentRepository studentProfileRepo;

    @GetMapping("/students")
    public List<StudentProfile> getAllStudentProfiles() {
        return studentProfileRepo.findAll();
    }

    // OPTIONAL: Get All Recruiter Profiles
    @Autowired
    private RecruiterRepository recruiterRepo;

    @GetMapping("/recruiters")
    public List<RecruiterProfile> getAllRecruiterProfiles() {
        return recruiterRepo.findAll();
    }

    // OPTIONAL: Get All Applications
    @Autowired
    private ApplicationRepository applicationRepo;

    @GetMapping("/applications")
    public List<Application> getAllApplications() {
        return applicationRepo.findAll();
    }
}


//@RestController
//@RequestMapping("/api/admin")
//public class AdminController {
//	
//	@Autowired
//	private AdminService adminService;
//	
//	@PutMapping("/user/status")
//	public UserInfoResponse updateUserStatus(@RequestBody UserInfoUpdateRequest request)
//	{
//		return adminService.updateUserStatus(request);
//	}
//	
//	@GetMapping("/users")
//	public List<UserInfoResponse>getAllUsers()
//	{
//		return adminService.getAllUsers();
//	}
//	
//	@GetMapping("/users/{role}")
//    public List<UserInfoResponse> getUserByRole(@PathVariable String role) {
//        return adminService.getUsersByRole(role);
//    }
//}
//
//
