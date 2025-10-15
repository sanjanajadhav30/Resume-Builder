package com.project2025.ResumeBuilder.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;


@Entity
public class PersonalInformation {
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
private int perinfo;
private int regid;
	@NotBlank(message= "Name cannot be blank")
	@Pattern(regexp="^[a-zA-Z\s]+$",message="Name can contain only alphabates")
	private String name;
	@NotBlank(message= "Address cannot be blank")
	private String caddress;
	@NotBlank(message= "Address cannot be blank")
	private String paddress;
	@NotBlank(message= "DOB Cannot be blank")
	private String dob;
	@NotBlank(message="Gender Cannot be blank")
	private String gender;
	@NotBlank(message= "Mobile number cannot be blank")
	@Pattern(regexp="^[6-9][0-9]{9}$",message=("Invalid mobile number"))
	private String mobileno;
	@NotBlank(message="Email Id cannot be blank")
	@Email(message="Invalid Email Id")
	private String emailid;
	@NotBlank(message="Country name cannot be empty")
	private String country;
	@NotBlank(message="State name cannot be empty")
	private String state;
	@NotBlank(message="City name cannot be empty")
	private String city;
	@NotBlank(message="Pincode cannot be empty")
	private String pincode;
	@NotBlank(message="Profile cannot be blank")
	private String linkedinprofile;
	@NotBlank(message="Photo cannot be blank")
	private String photo;
	@NotBlank(message="Hobbies cannot be blank")
	private String hobby;
	
	
	
	public int getPerinfo() {
		return perinfo;
	}
	public void setPerinfo(int perinfo) {
		this.perinfo = perinfo;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getCaddress() {
		return caddress;
	}
	public void setCaddress(String address) {
		this.caddress = address;
	}
	
	public String getPaddress() {
		return paddress;
	}
	public void setPaddress(String paddress) {
		this.paddress = paddress;
	}
	public String getDob() {
		return dob;
	}
	public void setDob(String dob) {
		this.dob = dob;
	}
	public String getMobileno() {
		return mobileno;
	}
	public void setMobileno(String mobileno) {
		this.mobileno = mobileno;
	}
	public String getEmailid() {
		return emailid;
	}
	public void setEmailid(String emailid) {
		this.emailid = emailid;
	}
	public String getCountry() {
		return country;
	}
	public void setCountry(String country) {
		this.country = country;
	}
	public String getState() {
		return state;
	}
	public void setState(String state) {
		this.state = state;
	}
	public String getCity() {
		return city;
	}
	public void setCity(String city) {
		this.city = city;
	}
	public String getPincode() {
		return pincode;
	}
	public void setPincode(String pincode) {
		this.pincode = pincode;
	}
	public String getGender() {
		return gender;
	}
	public void setGender(String gender) {
		this.gender = gender;
	}
	
	public String getLinkedinprofile() {
		return linkedinprofile;
	}
	public void setLinkedinprofile(String linkedinprofile) {
		this.linkedinprofile = linkedinprofile;
	}
	public String getPhoto() {
		return photo;
	}
	public void setPhoto(String photo) {
		this.photo = photo;
	}
	public int getRegid() {
		return regid;
	}
	public void setRegid(int regid) {
		this.regid = regid;
	}
	public String getHobby() {
		return hobby;
	}
	public void setHobby(String hobby) {
		this.hobby = hobby;
	}
	
	
	
	

}
