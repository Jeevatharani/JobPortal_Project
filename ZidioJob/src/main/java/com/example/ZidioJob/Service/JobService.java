package com.example.ZidioJob.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.ZidioJob.DTO.JobDto;
import com.example.ZidioJob.Entity.JobListing;
import com.example.ZidioJob.Repository.JobRepository;

@Service
public class JobService {
	
	@Autowired
    private JobRepository jobRepository;
    
    public String jobListing(JobDto request)
    {
    	JobListing job = new JobListing();
  
    	job.setTitle(request.title);
    	job.setDescription(request.description);
    	job.setCompanyName(request.companyName);
    	job.setType(request.type);
    	job.setLocation(request.location);
    	job.setSkills(request.skills);
    	job.setRemote(request.remote);
    	job.setDuration(request.duration);
    	job.setStipend(request.stipend);
    	job.setPostedAt(request.postedAt);
    	
    	jobRepository.save(job);
    	
    	return "Job post got saved";
    	
    }
    
    public List<JobListing>getAllJobs()
    {
    	return jobRepository.findAll();
    }
    
    public List<JobListing> searchByTitle(String title)
    {
    	return jobRepository.findByTitle(title);
    }

    public List<JobListing> searchBycompanyName(String companyName)
    {
    	return jobRepository.findByCompanyName(companyName);
    }

}
