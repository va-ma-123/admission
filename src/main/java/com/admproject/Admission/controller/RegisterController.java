package com.admproject.Admission.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.admproject.Admission.model.Register;
import com.admproject.Admission.services.RegisterService;

@RestController
@RequestMapping("/admissionsystem/")
@CrossOrigin(origins = "http://localhost:4200")
public class RegisterController {
	
	@Autowired
	private RegisterService rs;
	
	@GetMapping("/register")
	public List<Register> getAll() {
		return rs.getAllRegistered();
	}
	
	@GetMapping("/register/{email}/{password}")
	public List<Register> login(@PathVariable("email") String e, @PathVariable("password") String p) {
		return rs.login(e, p);
	}
	
	@PostMapping("/register")
	public Register insertRecord(@RequestBody Register r) {
		return rs.insert(r);
	}
}
