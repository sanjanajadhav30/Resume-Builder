package com.project2025.ResumeBuilder.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;

import com.project2025.ResumeBuilder.exception.ResourceNotFoundException;
import com.project2025.ResumeBuilder.model.WorkingQualification;
import com.project2025.ResumeBuilder.repository.WorkingQuaRepository;

@Service
public class WorkingQualServiceImpl implements WorkingQuaService {
	@Autowired
	@Qualifier("workequarepo")
	private WorkingQuaRepository workequarepo;

	@Override
	public WorkingQualification insert(WorkingQualification wq) {
		
		return workequarepo.save(wq);
	}

	@Override
	public void delete(int id) {
		WorkingQualification r= workequarepo.findById(id).orElseThrow(()->new ResourceNotFoundException("Not Found"+id));
		workequarepo.deleteById(id);
	}

	@Override
	public WorkingQualification update(int id, WorkingQualification wq) {
		WorkingQualification rold= workequarepo.findById(id).orElseThrow(()->new ResourceNotFoundException("Not Found"+id));
        rold.setAchievement(wq.getAchievement());
        rold.setCompanynm(wq.getCompanynm());
        rold.setEnddate(wq.getEnddate());
        rold.setJobnm(wq.getJobnm());
        rold.setResponsibilities(wq.getResponsibilities());
        rold.setStartdate(wq.getStartdate());
        rold.setTechnologyused(wq.getTechnologyused());
        rold.setWorkqua(wq.getWorkqua());
        
		return workequarepo.save(rold);
	}

	@Override
	public WorkingQualification search(int id) {
		WorkingQualification rold= workequarepo.findById(id).orElseThrow(()->new ResourceNotFoundException("Not Found"+id));
		return rold;
		
	}

	@Override
	public List<WorkingQualification> getAll() {
		
		return workequarepo.findAll() ;
	}

	
}
