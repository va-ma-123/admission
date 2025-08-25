package com.admproject.Admission.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;

import com.admproject.Admission.model.Register;
import com.admproject.Admission.repository.RegisterRepository;

@Service
public class RegisterServiceImpl implements RegisterService {

	@Autowired
	@Qualifier("regRepo")
	private RegisterRepository regRepo;
	
	@Override
	public Register insert(Register r) {
		// TODO Auto-generated method stub
		return regRepo.save(r);
	}

	@Override
	public List<Register> getAllRegistered() {
		// TODO Auto-generated method stub
		return regRepo.findAll();
	}

	@Override
	public List<Register> login(String email, String password) {
		// TODO Auto-generated method stub
		return regRepo.findByEmailIdAndPassword(email, password);
	}

}
