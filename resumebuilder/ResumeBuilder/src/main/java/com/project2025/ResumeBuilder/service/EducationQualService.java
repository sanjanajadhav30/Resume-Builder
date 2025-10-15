package com.project2025.ResumeBuilder.service;

import java.util.List;

import com.project2025.ResumeBuilder.model.EducationQualification;


public interface EducationQualService {
	EducationQualification insert(EducationQualification eq);
	void delete(int id);
	EducationQualification update(int id,EducationQualification eq);
	EducationQualification search(int id);
	List<EducationQualification> getAll();

}
