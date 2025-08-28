package com.admproject.Admission.services;

import java.util.List;

import com.admproject.Admission.model.Register;


public interface RegisterService {
	Register insert(Register r);
	List<Register> getAllRegistered();
	List<Register> login(String email, String password);
}
