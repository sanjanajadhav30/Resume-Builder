package com.project2025.ResumeBuilder.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.project2025.ResumeBuilder.model.EducationQualification;
import com.project2025.ResumeBuilder.service.EducationQualService;

import jakarta.validation.Valid;

@RestController
@CrossOrigin(origins = "http://localhost:4200")
@RequestMapping("/api/")
public class EducationQualController {
	@Autowired
	private EducationQualService es;
	
	@GetMapping("/educationqualification")
	public List<EducationQualification> getalluser()
	{
		List<EducationQualification> ls=es.getAll();
		return ls;
	}
	@PostMapping("/educationqualification")
	public ResponseEntity<EducationQualification> addem(@Valid @RequestBody EducationQualification r)
	{
		EducationQualification em=es.insert(r);
		return new ResponseEntity<EducationQualification>(em,HttpStatus.CREATED);
	}
	@DeleteMapping("/educationqualification/{id}")
	public ResponseEntity<Void> del(@PathVariable("id")int id)
	{
		es.delete(id);
		return new ResponseEntity<Void>(HttpStatus.NO_CONTENT);
	}
	@PutMapping("/educationqualification/{id}")
	public ResponseEntity<EducationQualification> update(@PathVariable("id") int id, EducationQualification emp)
	{
		EducationQualification em=es.update(id,emp);
		return new ResponseEntity<EducationQualification>(em,HttpStatus.OK);
	}
	@GetMapping("/educationqualification/{id}")
	public ResponseEntity<EducationQualification> search(@PathVariable("id") int id)
	{
		EducationQualification em=es.search(id);
		return new ResponseEntity<EducationQualification>(em,HttpStatus.OK);
	}
	
}
