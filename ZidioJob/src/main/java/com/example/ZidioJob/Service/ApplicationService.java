package com.example.ZidioJob.Service;

import com.example.ZidioJob.DTO.ApplicationRequest;
import com.example.ZidioJob.DTO.ApplicationResponse;
import com.example.ZidioJob.Entity.Application;
import com.example.ZidioJob.Repository.ApplicationRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class ApplicationService {

    @Autowired
    private ApplicationRepository applicationRepository;

    // Apply for a job
    public ApplicationResponse apply(ApplicationRequest request) {

        // Check if already applied
        applicationRepository.findByStudentEmailAndJobId(request.studentEmail, request.jobId)
            .ifPresent(a -> {
                throw new RuntimeException("Already applied");
            });

        // Save new application
        Application application = new Application();
        application.setStudentEmail(request.studentEmail);
        application.setJobId(request.jobId);
        application.setStatus("APPLIED");

        application = applicationRepository.save(application);

        // Return response
        return new ApplicationResponse(
            application.getId(),
            application.getStudentEmail(),
            application.getJobId(),
            application.getStatus()
        );
    }

    // Get all applications by student
    public List<ApplicationResponse> getApplicationByStudent(String email) {
        return applicationRepository.findByStudentEmail(email).stream()
            .map(this::mapToResponse)
            .collect(Collectors.toList());
    }

    // Get all applications for a job
    public List<ApplicationResponse> getApplicationByJob(Long jobId) {
        return applicationRepository.findByJobId(jobId).stream()
            .map(this::mapToResponse)
            .collect(Collectors.toList());
    }

    // Get all applications
    public List<ApplicationResponse> getAllApplications() {
        return applicationRepository.findAll().stream()
            .map(this::mapToResponse)
            .collect(Collectors.toList());
    }

    // Update application status
    public void updateStatus(Long applicationId, String status) {
        Application application = applicationRepository.findById(applicationId)
            .orElseThrow(() -> new RuntimeException("Application not found"));

        application.setStatus(status.toUpperCase());
        applicationRepository.save(application);
    }

    // Convert entity to response DTO
    private ApplicationResponse mapToResponse(Application application) {
        return new ApplicationResponse(
            application.getId(),
            application.getStudentEmail(),
            application.getJobId(),
            application.getStatus()
        );
    }
}

  





//package com.example.ZidioJob.Service;
//
//import java.util.List;
//import java.util.stream.Collectors;
//
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.stereotype.Service;
//
//import com.example.ZidioJob.DTO.ApplicationRequest;
//import com.example.ZidioJob.DTO.ApplicationResponse;
//import com.example.ZidioJob.Entity.Application;
//import com.example.ZidioJob.Repository.ApplicationRepository;
//
//@Service
//public class ApplicationService {
//	
//	@Autowired
//	private ApplicationRepository applicationRepository;
//	
//	public ApplicationResponse apply(ApplicationRequest request)
//	{
//		applicationRepository.findByStudentEmailAndJobId(request.studentEmail,request.jobId)
//		.ifPresent(a->{
//			throw new RuntimeException("Already applied");
//			});
//		
//
//        Application app = new Application();
//        app.setStudentEmail(request.studentEmail);
//        app.setJobId(request.jobId);
//        app.setStatus("applied");
//		
//		app = applicationRepository.save(app);
//		
//		return new ApplicationResponse(app.getJobId(), app.getStudentEmail(), app.getJobId(), app.getStatus());
//	}
//	
//	public List<ApplicationResponse> getApplicationByStudent(String studentEmail) {
//	    return applicationRepository.findByStudentEmail(studentEmail).stream()
//	            .map(this::mapToResponse)
//	            .collect(Collectors.toList());
//	}
//
//	public List<ApplicationResponse> getApplicationByJob(Long jobId) {
//	    return applicationRepository.findByJobId(jobId).stream()
//	            .map(this::mapToResponse)
//	            .collect(Collectors.toList());
//	}
//
//	private ApplicationResponse mapToResponse(Application app) {
//	    return new ApplicationResponse(
//	        app.getJobId(),
//	        app.getStudentEmail(),
//	        app.getJobId(),
//	        app.getStatus()
//	    );
//
//}
//	public List<ApplicationResponse> getAllApplications() {
//	    List<Application> applications = applicationRepository.findAll();
//
//	    return applications.stream().map(application -> {
//	        ApplicationResponse response = new ApplicationResponse();
//	        response.setApplicationId(application.getId());
//	        response.setStudentEmail(application.getStudent().getEmail());
//	        response.setJobId(application.getJob().getId());
//	        response.setStatus(application.getStatus());
//	        return response;
//	    }).collect(Collectors.toList());
//	}
//
//	public void updateStatus(Long applicationId, String status) {
//	    Application application = applicationRepository.findById(applicationId)
//	            .orElseThrow(() -> new RuntimeException("Application not found"));
//
//	    application.setStatus(status); // "SHORTLISTED" or "REJECTED"
//	    applicationRepository.save(application);
//	}
//
//}
