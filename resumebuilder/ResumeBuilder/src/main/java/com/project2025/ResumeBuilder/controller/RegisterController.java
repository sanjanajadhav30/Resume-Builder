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

import com.project2025.ResumeBuilder.model.Register;
import com.project2025.ResumeBuilder.service.RegisterService;

import jakarta.validation.Valid;


@RestController
@CrossOrigin(origins = "http://localhost:4200")
@RequestMapping("/api/")
public class RegisterController {
	@Autowired
	private RegisterService rs;
	
	@GetMapping("/register")
	public List<Register> getalluser()
	{
		List<Register> ls=rs.getAll();
		return ls;
	}
	@PostMapping("/register")
	public ResponseEntity<Register> addem(@Valid @RequestBody Register r)
	{
		Register em=rs.insert(r);
		System.out.println(em);
		return new ResponseEntity<Register>(em,HttpStatus.CREATED);
	}
	@DeleteMapping("/register/{id}")
	public ResponseEntity<Void> del(@PathVariable("id")int id)
	{
		rs.delete(id);
		return new ResponseEntity<Void>(HttpStatus.NO_CONTENT);
	}
	@PutMapping("/register/{id}")
	public ResponseEntity<Register> update(@PathVariable("id") int id, Register emp)
	{
		Register em=rs.update(id,emp);
		return new ResponseEntity<Register>(em,HttpStatus.OK);
	}
	@GetMapping("/register/{id}")
	public ResponseEntity<Register> search(@PathVariable("id") int id)
	{
		Register em=rs.search(id);
		return new ResponseEntity<Register>(em,HttpStatus.OK);
	}
	@GetMapping("/register/{emailid}/{password}")
	public ResponseEntity <List <Register>> login(@PathVariable("id") String emailid,String password)
	{
		List<Register> em=rs.login(emailid, password);
		return new ResponseEntity<List<Register>>(em,HttpStatus.OK);
	}
	@GetMapping("/register/{emailid}")
	public ResponseEntity<Register> searchbyemail(@PathVariable("id") String emailid)
	{
		Register em= rs.searchbyemail(emailid);
		return new ResponseEntity<Register>(em,HttpStatus.OK);
	}
}
