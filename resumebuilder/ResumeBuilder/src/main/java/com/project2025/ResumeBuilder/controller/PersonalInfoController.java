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

import com.project2025.ResumeBuilder.model.PersonalInformation;
import com.project2025.ResumeBuilder.service.PersonalInfoService;

import jakarta.validation.Valid;

@RestController
@CrossOrigin(origins = "http://localhost:4200")
@RequestMapping("/api/")
public class PersonalInfoController {
	@Autowired
	private PersonalInfoService ps;
	
	@GetMapping("/personalinformation")
	public List<PersonalInformation> getalluser()
	{
		List<PersonalInformation> ls=ps.getAll();
		return ls;
	}
	@PostMapping("/personalinformation")
	public ResponseEntity<PersonalInformation> addem(@Valid @RequestBody PersonalInformation r)
	{
		PersonalInformation em=ps.insert(r);
		return new ResponseEntity<PersonalInformation>(em,HttpStatus.CREATED);
	}
	@DeleteMapping("/personalinformation/{id}")
	public ResponseEntity<Void> del(@PathVariable("id")int id)
	{
		ps.delete(id);
		return new ResponseEntity<Void>(HttpStatus.NO_CONTENT);
	}
	@PutMapping("/personalinformation/{id}")
	public ResponseEntity<PersonalInformation> update(@PathVariable("id") int id, PersonalInformation emp)
	{
		PersonalInformation em=ps.update(id,emp);
		return new ResponseEntity<PersonalInformation>(em,HttpStatus.OK);
	}
	@GetMapping("/personalinformation/{id}")
	public ResponseEntity<PersonalInformation> search(@PathVariable("id") int id)
	{
		PersonalInformation em=ps.search(id);
		return new ResponseEntity<PersonalInformation>(em,HttpStatus.OK);
	}
	@GetMapping("/personalinformation/{emailid}/{password}")
	public ResponseEntity <List <PersonalInformation>> login(@PathVariable("id") String emailid,String password)
	{
		List<PersonalInformation> em=ps.login(emailid, password);
		return new ResponseEntity<List<PersonalInformation>>(em,HttpStatus.OK);
	}
	


}
