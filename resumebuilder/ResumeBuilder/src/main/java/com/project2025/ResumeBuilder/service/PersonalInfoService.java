package com.project2025.ResumeBuilder.service;

import java.util.List;

import com.project2025.ResumeBuilder.model.PersonalInformation;

public interface PersonalInfoService {
	PersonalInformation insert(PersonalInformation pi);
	void delete(int id);
	PersonalInformation update(int id,PersonalInformation pi);
	PersonalInformation search(int id);
	List<PersonalInformation> getAll();
	List<PersonalInformation> login(String emailid,String password);

}
