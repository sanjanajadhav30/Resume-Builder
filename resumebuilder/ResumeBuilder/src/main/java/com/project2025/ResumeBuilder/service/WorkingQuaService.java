package com.project2025.ResumeBuilder.service;

import java.util.List;

import com.project2025.ResumeBuilder.model.WorkingQualification;

public interface WorkingQuaService {
	WorkingQualification insert(WorkingQualification wq);
	void delete(int id);
	WorkingQualification update(int id,WorkingQualification wq);
	WorkingQualification search(int id);
	List<WorkingQualification> getAll();


}
