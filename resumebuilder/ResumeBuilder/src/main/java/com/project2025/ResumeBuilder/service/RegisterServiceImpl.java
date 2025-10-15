package com.project2025.ResumeBuilder.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;

import com.project2025.ResumeBuilder.exception.ResourceNotFoundException;
import com.project2025.ResumeBuilder.model.Register;
import com.project2025.ResumeBuilder.repository.RegisterRepository;

@Service
public class RegisterServiceImpl implements RegisterService {
    @Autowired
    @Qualifier("regrepo")
    private RegisterRepository regrepo;
	@Override
	public Register insert(Register r) {
		// TODO Auto-generated method stub
		return regrepo.save(r);
	}

	@Override
	public void delete(int id) {
		Register r= regrepo.findById(id).orElseThrow(()->new ResourceNotFoundException("Not Found"+id));
		regrepo.deleteById(id);;
		
	}

	@Override
	public Register update(int id, Register r) {
		Register rold= regrepo.findById(id).orElseThrow(()->new ResourceNotFoundException("Not Found"+id));
        rold.setMobileno(r.getMobileno());
        rold.setName(r.getName());
        rold.setRegid(r.getRegid());
        rold.setPassword(r.getPassword());
        
		return regrepo.save(rold);
	}

	@Override
	public Register search(int id) {
		Register rold= regrepo.findById(id).orElseThrow(()->new ResourceNotFoundException("Not Found"+id));
		return rold;
		
	}

	@Override
	public List<Register> getAll() {
		// TODO Auto-generated method stub
		return regrepo.findAll();
	}

	@Override
	public List<Register> login(String emailid, String password) {
		// TODO Auto-generated method stub
		return regrepo.findAllByEmailidAndPassword(emailid, password);
	}

	@Override
	public Register searchbyemail(String emailid) {
		
		return regrepo.findByEmailid(emailid);
	}

}
