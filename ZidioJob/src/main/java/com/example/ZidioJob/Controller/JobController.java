package com.example.ZidioJob.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.ZidioJob.DTO.JobDto;
import com.example.ZidioJob.Entity.JobListing;
import com.example.ZidioJob.Repository.JobRepository;
import com.example.ZidioJob.Service.JobService;

@RestController
@RequestMapping("/api/jobs")
public class JobController {
	
	@Autowired
	private JobService jobService;
	
	@Autowired
    private JobRepository jobRepository;

	
	@PostMapping("/jobpost")
	public ResponseEntity<String>postJob(@RequestBody JobDto dto)
	{
		return ResponseEntity.ok(jobService.jobListing(dto));
	}
	
	@GetMapping
	public ResponseEntity<List<JobListing>> getAlljobs()
	{
		return ResponseEntity.ok(jobService.getAllJobs());
	}
	
	@GetMapping("search/title/{title}")
	public ResponseEntity<List<JobListing>> searchByTitle(@PathVariable String title)
	{
		return ResponseEntity.ok(jobService.searchByTitle(title));
	}
	
	@GetMapping("/search/companyName/{companyName}")
	public ResponseEntity<List<JobListing>>searchByCompanyName(@PathVariable String companyName)
	{
		return ResponseEntity.ok(jobService.searchBycompanyName(companyName));
	}
	 //  View All Jobs
    @GetMapping("/alljob")
    public List<JobListing> getAllJobs() {
        return jobRepository.findAll();
    }

    //  View Job by ID
    @GetMapping("/id/{id}")
    public ResponseEntity<JobListing> getJobById(@PathVariable Long id) {
        return jobRepository.findById(id)
            .map(ResponseEntity::ok)
            .orElse(ResponseEntity.notFound().build());
    }
}


