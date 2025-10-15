package com.project2025.ResumeBuilder.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.validation.constraints.NotBlank;

@Entity
public class EducationQualification {
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
private int eduqua;
private int regid;
	@NotBlank(message="Degree name Cannot be blank")
	private String degreenm;
	@NotBlank(message= "University name Cannot be blank")
	private String universitynm;
	@NotBlank(message= "College Cannot be blank")
	private String clgnm;
	@NotBlank(message="Passing year Cannot be blank")
	private String passingyr;
	@NotBlank(message="Percentage Cannot be blank")
	private double per;
	@NotBlank(message="SSC marks Cannot be blank")
	private double sscper;
	@NotBlank(message="HSC marks Cannot be blank")
	private double hscper;
	@NotBlank(message="Specialization Cannot be blank")
	private String specialization;
	@NotBlank(message="Course name Cannot be blank")
	private String course;
	@NotBlank(message="Internship Cannot be blank")
	private String internship;
	@NotBlank(message= "Company name Cannot be blank")
	private String intcompanynm;
	@NotBlank(message="Achievement Cannot be blank")
	private String achievement;
	@NotBlank(message= "Skills Cannot be blank")
	private String skills;
	
	public int getEduqua() {
		return eduqua;
	}
	public void setEduqua(int eduqua) {
		this.eduqua = eduqua;
	}
	public String getDegreenm() {
		return degreenm;
	}
	public void setDegreenm(String degreenm) {
		this.degreenm = degreenm;
	}
	public String getUniversitynm() {
		return universitynm;
	}
	public void setUniversitynm(String universitynm) {
		this.universitynm = universitynm;
	}
	public String getClgnm() {
		return clgnm;
	}
	public void setClgnm(String clgnm) {
		this.clgnm = clgnm;
	}
	public String getPassingyr() {
		return passingyr;
	}
	public void setPassingyr(String passingyr) {
		this.passingyr = passingyr;
	}
	public double getPer() {
		return per;
	}
	public void setPer(double per) {
		this.per = per;
	}
	public double getSscper() {
		return sscper;
	}
	public void setSscper(double sscper) {
		this.sscper = sscper;
	}
	public double getHscper() {
		return hscper;
	}
	public void setHscper(double hscper) {
		this.hscper = hscper;
	}
	public String getSpecialization() {
		return specialization;
	}
	public void setSpecialization(String specialization) {
		this.specialization = specialization;
	}
	public String getCourse() {
		return course;
	}
	public void setCourse(String course) {
		this.course = course;
	}
	public String getInternship() {
		return internship;
	}
	public void setInternship(String internship) {
		this.internship = internship;
	}
	public String getIntcompanynm() {
		return intcompanynm;
	}
	public void setIntcompanynm(String intcompanynm) {
		this.intcompanynm = intcompanynm;
	}
	public String getAchievement() {
		return achievement;
	}
	public void setAchievement(String achievement) {
		this.achievement = achievement;
	}
	public String getSkills() {
		return skills;
	}
	public void setSkills(String skills) {
		this.skills = skills;
	}
	public int getRegid() {
		return regid;
	}
	public void setRegid(int regid) {
		this.regid = regid;
	}
	
	
}
