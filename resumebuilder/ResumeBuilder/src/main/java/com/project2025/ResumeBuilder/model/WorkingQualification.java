package com.project2025.ResumeBuilder.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.validation.constraints.NotBlank;

@Entity
public class WorkingQualification {
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
private int workqua;
private int regid;
	
	@NotBlank(message="Cannot be blank")
	private String jobnm;
	@NotBlank(message="Cannot be blank")
	private String companynm;
	@NotBlank(message="Cannot be blank")
    private String responsibilities;
	@NotBlank(message="Cannot be blank")
    private String achievement;
	@NotBlank(message= "Cannot be blank")
	private String prjnm;
	@NotBlank(message= "Cannot be blank")
	private String technologyused;
	@NotBlank(message= "Cannot be blank")
	private String prjlink;
	@NotBlank(message="Cannot be blank")
    private String startdate;
	@NotBlank(message="Cannot be blank")
    private String enddate;
	
	public int getWorkqua() {
		return workqua;
	}
	public void setWorkqua(int workqua) {
		this.workqua = workqua;
	}
	public String getJobnm() {
		return jobnm;
	}
	public void setJobnm(String jobnm) {
		this.jobnm = jobnm;
	}
	public String getCompanynm() {
		return companynm;
	}
	public void setCompanynm(String companynm) {
		this.companynm = companynm;
	}
	public String getResponsibilities() {
		return responsibilities;
	}
	public void setResponsibilities(String responsibilities) {
		this.responsibilities = responsibilities;
	}
	public String getAchievement() {
		return achievement;
	}
	public void setAchievement(String achievement) {
		this.achievement = achievement;
	}
	
	public String getPrjnm() {
		return prjnm;
	}
	public void setPrjnm(String prjnm) {
		this.prjnm = prjnm;
	}
	public String getTechnologyused() {
		return technologyused;
	}
	public void setTechnologyused(String technologyused) {
		this.technologyused = technologyused;
	}
	
	public String getPrjlink() {
		return prjlink;
	}
	public void setPrjlink(String prjlink) {
		this.prjlink = prjlink;
	}
	public String getStartdate() {
		return startdate;
	}
	public void setStartdate(String startdate) {
		this.startdate = startdate;
	}
	public String getEnddate() {
		return enddate;
	}
	public void setEnddate(String enddate) {
		this.enddate = enddate;
	}
	public int getRegid() {
		return regid;
	}
	public void setRegid(int regid) {
		this.regid = regid;
	}
	
	

}
