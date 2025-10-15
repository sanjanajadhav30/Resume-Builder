package com.project2025.ResumeBuilder.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;

import com.project2025.ResumeBuilder.exception.ResourceNotFoundException;
import com.project2025.ResumeBuilder.model.AdminLogin;
import com.project2025.ResumeBuilder.repository.AdminLoginRepository;

@Service
public class AdminLoginServiceImpl implements AdminLoginService {
	@Autowired
	@Qualifier("admlogrepo")
	private AdminLoginRepository admlogrepo;

	@Override
	public AdminLogin insert(AdminLogin al) {
		
		return admlogrepo.save(al);
	}

	@Override
	public void delete(int id) {
		AdminLogin r= admlogrepo.findById(id).orElseThrow(()->new ResourceNotFoundException("Not Found"+id));
		admlogrepo.deleteById(id);

		
	}

	@Override
	public AdminLogin update(int id, AdminLogin al) {
		AdminLogin rold= admlogrepo.findById(id).orElseThrow(()->new ResourceNotFoundException("Not Found"+id));
        rold.setEmailid(al.getEmailid());
        rold.setPassword(al.getPassword());
        rold.setUsernm(al.getUsernm());
        return admlogrepo.save(rold);
		
	}

	@Override
	public AdminLogin search(int id) {
		AdminLogin rold= admlogrepo.findById(id).orElseThrow(()->new ResourceNotFoundException("Not Found"+id));
		return rold;

	}

	@Override
	public List<AdminLogin> getAll() {
		return admlogrepo.findAll() ;

	}

	@Override
	public List<AdminLogin> login(String emailid, String password) {
		// TODO Auto-generated method stub
		return admlogrepo.findAllByEmailidAndPassword(emailid, password);
	}


}
