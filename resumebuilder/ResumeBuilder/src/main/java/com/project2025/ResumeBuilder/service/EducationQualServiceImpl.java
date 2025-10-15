package com.project2025.ResumeBuilder.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;

import com.project2025.ResumeBuilder.exception.ResourceNotFoundException;
import com.project2025.ResumeBuilder.model.EducationQualification;
import com.project2025.ResumeBuilder.repository.EducationQuaRepository;

@Service
public class EducationQualServiceImpl implements EducationQualService{
	@Autowired
	@Qualifier("educqualrepo")
	private EducationQuaRepository educqualrepo;

	@Override
	public EducationQualification insert(EducationQualification eq) {
		
		return educqualrepo.save(eq);
	}

	@Override
	public void delete(int id) {
		EducationQualification r= educqualrepo.findById(id).orElseThrow(()->new ResourceNotFoundException("Not Found"+id));
		educqualrepo.deleteById(id);
		
	}

	@Override
	public EducationQualification update(int id, EducationQualification eq) {
		EducationQualification rold= educqualrepo.findById(id).orElseThrow(()->new ResourceNotFoundException("Not Found"+id));
        rold.setAchievement(eq.getAchievement());
        rold.setClgnm(eq.getClgnm());
        rold.setCourse(eq.getCourse());
        rold.setDegreenm(eq.getDegreenm());
        rold.setHscper(eq.getHscper());
        rold.setIntcompanynm(eq.getIntcompanynm());
        rold.setInternship(eq.getInternship());
        rold.setPassingyr(eq.getPassingyr());
        rold.setPer(eq.getPer());
        rold.setSkills(eq.getSkills());
        rold.setSpecialization(eq.getSpecialization());
        rold.setSscper(eq.getSscper());
        rold.setUniversitynm(eq.getUniversitynm());

		return educqualrepo.save(rold);
	}

	@Override
	public EducationQualification search(int id) {
		EducationQualification rold= educqualrepo.findById(id).orElseThrow(()->new ResourceNotFoundException("Not Found"+id));
		return rold;
	}

	@Override
	public List<EducationQualification> getAll() {
		return educqualrepo.findAll() ;

	}

}
