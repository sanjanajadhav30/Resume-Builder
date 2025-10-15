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

import com.project2025.ResumeBuilder.model.WorkingQualification;
import com.project2025.ResumeBuilder.service.WorkingQuaService;

import jakarta.validation.Valid;

@RestController
@CrossOrigin(origins = "http://localhost:4200")
@RequestMapping("/api/")
public class WorkingQualController {
	@Autowired
	private WorkingQuaService qs;
	
	@GetMapping("/workingqualification")
	public List<WorkingQualification> getalluser()
	{
		List<WorkingQualification> ls=qs.getAll();
		return ls;
	}
	@PostMapping("/workingqualification")
	public ResponseEntity<WorkingQualification> addem(@Valid @RequestBody WorkingQualification r)
	{
		WorkingQualification em=qs.insert(r);
		return new ResponseEntity<WorkingQualification>(em,HttpStatus.CREATED);
	}
	@DeleteMapping("/workingqualification/{id}")
	public ResponseEntity<Void> del(@PathVariable("id")int id)
	{
		qs.delete(id);
		return new ResponseEntity<Void>(HttpStatus.NO_CONTENT);
	}
	@PutMapping("/workingqualification/{id}")
	public ResponseEntity<WorkingQualification> update(@PathVariable("id") int id, WorkingQualification emp)
	{
		WorkingQualification em=qs.update(id,emp);
		return new ResponseEntity<WorkingQualification>(em,HttpStatus.OK);
	}
	@GetMapping("/workingqualification/{id}")
	public ResponseEntity<WorkingQualification> search(@PathVariable("id") int id)
	{
		WorkingQualification em=qs.search(id);
		return new ResponseEntity<WorkingQualification>(em,HttpStatus.OK);
	}
	

	

}
