package com.example.ZidioJob.Controller;

import com.example.ZidioJob.Entity.Application;
import com.example.ZidioJob.Entity.JobListing;
import com.example.ZidioJob.Entity.StudentProfile;
import com.example.ZidioJob.Repository.ApplicationRepository;
import com.example.ZidioJob.Repository.JobRepository;
import com.example.ZidioJob.Repository.StudentRepository;
import com.example.ZidioJob.Service.ApplicationService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/applications")
public class ApplicationController {

    @Autowired
    private ApplicationRepository applicationRepository;
    
    @Autowired
    private ApplicationService applicationService;

    @Autowired
    private JobRepository jobRepository;

    @Autowired
    private StudentRepository studentRepository;

    // Apply for a job
    @PostMapping("/apply")
    public ResponseEntity<String> apply(@RequestBody Application application) {
        Optional<JobListing> jobOpt = jobRepository.findById(application.getJobId());
        Optional<StudentProfile> studentOpt = studentRepository.findByEmail(application.getStudentEmail());

        if (jobOpt.isEmpty() || studentOpt.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Job or student not found");
        }

        boolean alreadyApplied = applicationRepository
                .findByStudentEmailAndJobId(application.getStudentEmail(), application.getJobId())
                .isPresent();

        if (alreadyApplied) {
            return ResponseEntity.status(HttpStatus.CONFLICT).body("Already applied for this job");
        }

        application.setStatus("Applied");
        applicationRepository.save(application);

        return ResponseEntity.ok("Application submitted successfully");
    }

    // Get applications for a specific job
    @GetMapping("/job/{jobId}")
    public ResponseEntity<List<Application>> getApplicationsByJob(@PathVariable Long jobId) {
        List<Application> applications = applicationRepository.findByJobId(jobId);
        return ResponseEntity.ok(applications);
    }

    // Get all applications by student email
    @GetMapping("/student/{email}")
    public ResponseEntity<List<Application>> getApplicationsByStudent(@PathVariable String email) {
        List<Application> applications = applicationRepository.findByStudentEmail(email);
        return ResponseEntity.ok(applications);
    }
    
    // Update application status (SHORTLISTED / REJECTED)
    @PutMapping("/update-status/{Id}")
    public ResponseEntity<String> updateApplicationStatus(
            @PathVariable Long Id,
            @RequestParam String status) {

        applicationService.updateStatus(Id, status.toUpperCase());
        return ResponseEntity.ok("Application status updated to " + status);
    }
    
 // Get application status by ID
    @GetMapping("/status/{Id}")
    public String getApplicationStatus(@PathVariable Long Id) {
        Application application = applicationRepository.findById(Id)
                .orElseThrow(() -> new RuntimeException("Application not found"));
        return application.getStatus(); // "SHORTLISTED", "REJECTED", etc.
    }

    
 // Withdraw application
    @DeleteMapping("/withdraw")
    public ResponseEntity<String> withdrawApplication(@RequestParam String studentEmail, @RequestParam Long jobId) {
        Optional<Application> appOpt = applicationRepository.findByStudentEmailAndJobId(studentEmail, jobId);

        if (appOpt.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Application not found for given email and job ID");
        }

        applicationRepository.delete(appOpt.get());
        return ResponseEntity.ok("Application withdrawn successfully");
    }

}

//import java.util.List;
//
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.web.bind.annotation.GetMapping;
//import org.springframework.web.bind.annotation.PathVariable;
//import org.springframework.web.bind.annotation.PostMapping;
//import org.springframework.web.bind.annotation.RequestBody;
//import org.springframework.web.bind.annotation.RequestMapping;
//import org.springframework.web.bind.annotation.RestController;
//
//import com.example.ZidioJob.DTO.ApplicationRequest;
//import com.example.ZidioJob.DTO.ApplicationResponse;
//import com.example.ZidioJob.Service.ApplicationService;
//
//@RestController
//@RequestMapping("/api/applications")
//public class ApplicationController {
//	
//	@Autowired
//	private ApplicationService applicationService;
//	
//	@PostMapping("/apply")
//	
//	public ApplicationResponse apply(@RequestBody ApplicationRequest request)
//	{
//		return applicationService.apply(request);
//	}
//	
//	@GetMapping("/student/{email}")
//	
//	public List<ApplicationResponse>getByStudentEmail(@PathVariable String email)
//	{
//		return applicationService.getApplicationByStudent(email);
//	}
//	
//	@GetMapping("/job/{jobId}")
//	
//	public List<ApplicationResponse>getByJobId(@PathVariable Long jobId)
//	{
//		return applicationService.getApplicationByJob(jobId);	
//		
//	}
//}
//
//
