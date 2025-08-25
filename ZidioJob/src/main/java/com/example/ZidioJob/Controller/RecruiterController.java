package com.example.ZidioJob.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.ZidioJob.DTO.RecruiterRequest;
import com.example.ZidioJob.Entity.RecruiterProfile;
import com.example.ZidioJob.Repository.RecruiterRepository;
import com.example.ZidioJob.Service.RecruiterService;

@RestController
@RequestMapping("/api/recruiters")
public class RecruiterController {
	
	@Autowired
	private RecruiterService recruiterService;
	
	@Autowired
    private RecruiterRepository recruiterRepository;

    @PostMapping("/register")
    public ResponseEntity<String> registerRecruiter(@RequestBody RecruiterProfile recruiter) {
        if (recruiterRepository.findByRecruiterEmail(recruiter.getRecruiterEmail()).isPresent()) {
            return ResponseEntity.status(HttpStatus.CONFLICT).body("Recruiter with this email already exists");
        }

        recruiterRepository.save(recruiter);
        return ResponseEntity.ok("Recruiter registered successfully");
    }
	
//	@PostMapping("/register")
//	
//	public ResponseEntity<RecruiterRequest>register(@RequestBody RecruiterRequest request)
//	{
//		return 
//				ResponseEntity.ok(recruiterService.saveRecruiter(request));
//		
//	}
	
	@GetMapping("/all")
	
	public ResponseEntity<List<RecruiterRequest>>getAll()
	{
		return ResponseEntity.ok(recruiterService.getAllRecruiters());
	}
	
	@GetMapping("/{recruiterEmail}")
	
	public ResponseEntity<RecruiterRequest>getByRecruiterEmail(@PathVariable String recruiterEmail)
	{
		return
				ResponseEntity.ok(recruiterService.getByRecruiterEmail(recruiterEmail));
	}
}


