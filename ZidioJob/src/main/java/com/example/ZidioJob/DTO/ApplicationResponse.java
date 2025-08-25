package com.example.ZidioJob.DTO;

public class ApplicationResponse {
	public Long applicationId;
	public String studentEmail;
	public Long jobId;
	public String status;
	
	   public ApplicationResponse(Long applicationId, String studentEmail, Long jobId, String status) {
	        this.applicationId = applicationId;
	        this.studentEmail = studentEmail;
	        this.jobId = jobId;
	        this.status = status;
	    }

}
