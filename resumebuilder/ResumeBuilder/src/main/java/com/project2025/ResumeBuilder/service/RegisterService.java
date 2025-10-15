package com.project2025.ResumeBuilder.service;

import java.util.List;

import com.project2025.ResumeBuilder.model.Register;

public interface RegisterService {
Register insert(Register r);
void delete(int id);
Register update(int id,Register r);
Register search(int id);
List<Register> getAll();
List<Register> login(String emailid,String password);
Register searchbyemail(String emailid);


}
