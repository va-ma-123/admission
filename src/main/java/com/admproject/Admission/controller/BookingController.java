package com.admproject.Admission.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.admproject.Admission.model.Booking;
import com.admproject.Admission.services.BookingService;

@RestController
@RequestMapping("/admissionsystem/")
@CrossOrigin(origins = "http://localhost:4200")
public class BookingController {
	
	@Autowired
	private BookingService bs;
	
	@PostMapping("/booking")
	public Booking insertBooking(@RequestBody Booking b) {
		return bs.insert(b);
	}
	
	@GetMapping("/booking")
	public List<Booking> getAll() {
		return bs.getAll();
	}
	
	@DeleteMapping("/booking/{bid}")
	public void cancelBooking(@PathVariable("bid") int id) {
		bs.cancelBooking(id);
	}
}
