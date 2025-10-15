package com.project2025.ResumeBuilder.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
@Entity
public class Register {
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
    private int regid;
	@NotBlank(message= "Name cannot be blank")
	@Pattern(regexp="^[a-zA-Z\s]+$",message="Name can contain only alphabates")
	private String name; 
	@NotBlank(message="Email Id cannot be blank")
	@Email(message="Invalid Email Id")
	private String emailid;
	@NotBlank(message= "Password cannot be blank")
	@Pattern(regexp="^[a-zA-Z0-9!@#$%]{8,15}$",message= "Enter strong password")
	private String password;
	@NotBlank(message= "Mobile number cannot be blank")
	@Pattern(regexp="^[6-9][0-9]{9}$",message=("Invalid mobile number"))
	private String mobileno;
   
	public int getRegid() {
		return regid;
	}
	public void setRegid(int regid) {
		this.regid = regid;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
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
	public String getMobileno() {
		return mobileno;
	}
	public void setMobileno(String mobileno) {
		this.mobileno = mobileno;
	}
	
}
