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

import com.project2025.ResumeBuilder.model.AdminLogin;
import com.project2025.ResumeBuilder.model.Register;
import com.project2025.ResumeBuilder.service.AdminLoginService;

import jakarta.validation.Valid;

@RestController
@CrossOrigin(origins = "http://localhost:4200")
@RequestMapping("/api/")
public class AdminLoginController {
	@Autowired
	private AdminLoginService al;
	
	@SuppressWarnings("unchecked")
	@GetMapping("/adminlogin")
	public List<AdminLogin> getalluser()
	{
		List<AdminLogin> ls=al.getAll();
		return (List<AdminLogin>) al;
	}
	@PostMapping("/adminlogin")
	public ResponseEntity<AdminLogin> addem(@Valid @RequestBody AdminLogin r)
	{
		AdminLogin em=al.insert(r);
		System.out.println(em);
		return new ResponseEntity<AdminLogin>(em,HttpStatus.CREATED);
	}
	@DeleteMapping("/adminlogin/{id}")
	public ResponseEntity<Void> del(@PathVariable("id")int id)
	{
		al.delete(id);
		return new ResponseEntity<Void>(HttpStatus.NO_CONTENT);
	}
	@PutMapping("/adminlogin/{id}")
	public ResponseEntity<AdminLogin> update(@PathVariable("id") int id, AdminLogin emp)
	{
		AdminLogin em=al.update(id,emp);
		return new ResponseEntity<AdminLogin>(em,HttpStatus.OK);
	}
	@GetMapping("/adminlogin/{id}")
	public ResponseEntity<AdminLogin> search(@PathVariable("id") int id)
	{
		//Register em=al.search(id);
		return new ResponseEntity<AdminLogin>(HttpStatus.OK);
	}
	@GetMapping("/adminlogin/{emailid}/{password}")
	public ResponseEntity <List <AdminLogin>> login(@PathVariable("id") String emailid,String password)
	{
		List<AdminLogin> em=al.login(emailid, password);
		return new ResponseEntity<List<AdminLogin>>(em,HttpStatus.OK);
	}
	

}
