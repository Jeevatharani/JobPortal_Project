package com.example.ZidioJob.Service;

import java.util.List;
/*import java.util.Optional;*/
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.ZidioJob.DTO.RecruiterRequest;
import com.example.ZidioJob.Entity.RecruiterProfile;
import com.example.ZidioJob.Repository.RecruiterRepository;

@Service
public class RecruiterService {

    @Autowired
    private RecruiterRepository recruiterRepository;

    public RecruiterRequest saveRecruiter(RecruiterRequest request) {
        RecruiterProfile recruiter = new RecruiterProfile();

        recruiter.setCompanyName(request.companyName);
        recruiter.setRecruiterName(request.recruiterName);
        recruiter.setRecruiterEmail(request.recruiterEmail);
        recruiter.setRecruiterPosition(request.recruiterPosition);
        recruiter.setDesignation(request.designation);
        recruiter.setCompanyWebsite(request.companyWebsite);
        recruiter.setCompanyLocation(request.companyLocation);

        RecruiterProfile saved = recruiterRepository.save(recruiter);

        RecruiterRequest response = new RecruiterRequest();
        response.companyName = saved.getCompanyName();
        response.recruiterName = saved.getRecruiterName();
        response.recruiterEmail = saved.getRecruiterEmail();
        response.recruiterPosition = saved.getRecruiterPosition();
        response.designation = saved.getDesignation();
        response.companyWebsite = saved.getCompanyWebsite();
        response.companyLocation = saved.getCompanyLocation();

        return response;
    }

    public List<RecruiterRequest> getAllRecruiters() {
        return recruiterRepository.findAll().stream().map(recruiter -> {
            RecruiterRequest dto = new RecruiterRequest();

            dto.companyName = recruiter.getCompanyName();
            dto.recruiterName = recruiter.getRecruiterName();
            dto.recruiterEmail = recruiter.getRecruiterEmail();
            dto.recruiterPosition = recruiter.getRecruiterPosition();
            dto.designation = recruiter.getDesignation();
            dto.companyWebsite = recruiter.getCompanyWebsite();
            dto.companyLocation = recruiter.getCompanyLocation();

            return dto;
        }).collect(Collectors.toList());
    }

    public RecruiterRequest getByRecruiterEmail(String recruiterEmail) {
        RecruiterProfile recruiter = recruiterRepository.findByRecruiterEmail(recruiterEmail)
                .orElseThrow(() -> new RuntimeException("Recruiter not found"));

        RecruiterRequest dto = new RecruiterRequest();

        dto.companyName = recruiter.getCompanyName();
        dto.recruiterName = recruiter.getRecruiterName();
        dto.recruiterEmail = recruiter.getRecruiterEmail();
        dto.recruiterPosition = recruiter.getRecruiterPosition();
        dto.designation = recruiter.getDesignation();
        dto.companyWebsite = recruiter.getCompanyWebsite();
        dto.companyLocation = recruiter.getCompanyLocation();

        return dto;
    }
}
