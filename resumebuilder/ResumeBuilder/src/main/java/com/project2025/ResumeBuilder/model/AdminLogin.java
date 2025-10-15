package com.project2025.ResumeBuilder.model;

import java.util.List;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;

@Entity
public class AdminLogin {
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
private int admlog;
private int regid;
	
	@NotBlank(message="Username cannot be blank")
	private String usernm;
	@NotBlank(message="Email Id cannot be blank")
	@Email(message="Invalid Email Id")
	private String emailid;
	@NotBlank(message= "Password cannot be blank")
	@Pattern(regexp="^[a-zA-Z0-9!@#$%]{8,15}$",message= "Enter strong password")
	private String password;
	
	public int getAdmlog() {
		return admlog;
	}
	public void setAdmlog(int admlog) {
		this.admlog = admlog;
	}
	public String getUsernm() {
		return usernm;
	}
	public void setUsernm(String usernm) {
		this.usernm = usernm;
	}
	public String getEmailid() {
		return emailid;
	}
	public void setEmailid(String emailid) {
		this.emailid = emailid;
	}
	public String getPassword() {
		return password;
	}
	public void setPassword(String password) {
		this.password = password;
	}
	public int getRegid() {
		return regid;
	}
	public void setRegid(int regid) {
		this.regid = regid;
	}
	
}
