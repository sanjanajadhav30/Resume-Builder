package com.project2025.ResumeBuilder.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;

import com.project2025.ResumeBuilder.exception.ResourceNotFoundException;
import com.project2025.ResumeBuilder.model.PersonalInformation;
import com.project2025.ResumeBuilder.repository.PersonalInfoRepository;

@Service
public class PersonalInfoServiceImpl implements PersonalInfoService {
	
	  @Autowired
	  @Qualifier("perinforepo")
      private PersonalInfoRepository perinforepo;

	@Override
	public PersonalInformation insert(PersonalInformation pi) {
		// TODO Auto-generated method stub
		return perinforepo.save(pi);
	}

	@Override
	public void delete(int id) {
		PersonalInformation r= perinforepo.findById(id).orElseThrow(()->new ResourceNotFoundException("Not Found"+id));
		perinforepo.deleteById(id);
		
	}

	@Override
	public PersonalInformation update(int id, PersonalInformation pi) {
		PersonalInformation rold= perinforepo.findById(id).orElseThrow(()->new ResourceNotFoundException("Not Found"+id));
		rold.setName(pi.getName());
		rold.setCaddress(pi.getCaddress());
		rold.setPaddress(pi.getPaddress());
		rold.setCity(pi.getCity());
		rold.setCountry(pi.getCountry());
		rold.setDob(pi.getDob());
		rold.setGender(pi.getGender());
		rold.setMobileno(pi.getMobileno());
		rold.setPhoto(pi.getPhoto());
		rold.setPincode(pi.getPincode());
		rold.setState(pi.getState());
		return perinforepo.save(rold);
	}

	@Override
	public PersonalInformation search(int id) {
		PersonalInformation rold= perinforepo.findById(id).orElseThrow(()->new ResourceNotFoundException("Not Found"+id));
		return rold;
	}

	@Override
	public List<PersonalInformation> getAll() {
		
		return perinforepo.findAll() ;
	}

	@Override
	public List<PersonalInformation> login(String emailid, String password) {
		// TODO Auto-generated method stub
		return perinforepo.findByEmailid(emailid);

	}

}
