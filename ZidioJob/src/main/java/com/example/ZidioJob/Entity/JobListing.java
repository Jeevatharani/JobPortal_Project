package com.example.ZidioJob.Entity;

import java.time.LocalDate;
//import java.util.ArrayList;
//import java.util.List;
//
//import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
//import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
@Entity
@Table(name = "job_listing")
public class JobListing {
	@Id @GeneratedValue 

	private long id;
	@ManyToOne
    @JoinColumn(name = "recruiter_id")
    private RecruiterProfile recruiter;
	
//	 @OneToMany(mappedBy = "job", cascade = CascadeType.ALL)
//	 private List<Application> applications = new ArrayList<>();
	

	private String title;
	private String description;
	private String companyName;
	private String type; //JOB or INTERNSHIP
	private String location;
	private String skills;
	private boolean remote;
	private int duration;
	private double stipend;
	private LocalDate postedAt;
	
	public String getTitle() {
		return title;
	}
	public void setTitle(String title) {
		this.title = title;
	}
	public String getDescription() {
		return description;
	}
	public void setDescription(String description) {
		this.description = description;
	}
	public String getCompanyName() {
		return companyName;
	}
	public void setCompanyName(String companyName) {
		this.companyName = companyName;
	}
	public String getType() {
		return type;
	}
	public void setType(String type) {
		this.type = type;
	}
	public String getLocation() {
		return location;
	}
	public void setLocation(String location) {
		this.location = location;
	}
	public String getSkills() {
		return skills;
	}
	public void setSkills(String skills) {
		this.skills = skills;
	}
	public boolean isRemote() {
		return remote;
	}
	public void setRemote(boolean remote) {
		this.remote = remote;
	}
	public int getDuration() {
		return duration;
	}
	public void setDuration(int duration) {
		this.duration = duration;
	}
	public double getStipend() {
		return stipend;
	}
	public void setStipend(double stipend) {
		this.stipend = stipend;
	}
	public LocalDate getPostedAt() {
		return postedAt;
	}
	public void setPostedAt(LocalDate postedAt) {
		this.postedAt = postedAt;
	}
	

}
