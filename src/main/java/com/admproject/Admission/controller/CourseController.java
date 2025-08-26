package com.admproject.Admission.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.admproject.Admission.model.Course;
import com.admproject.Admission.services.CourseService;

@RestController
@RequestMapping("/admissionsystem/")
@CrossOrigin(origins = "http://localhost:4200")
public class CourseController {

	@Autowired
	private CourseService cs;
	
	@PostMapping("/course")
	public Course insertCourse(@RequestBody Course c) {
		return cs.insert(c);
	}
	
	@GetMapping("/course")
	public List<Course> getAll() {
		return cs.getAll();
	}
	
	@DeleteMapping("/course/{cid}")
	public void delete(@PathVariable("cid") int id) {
		cs.delete(id);
	}
	
	@PutMapping("/course/{cid}")
	public Course updateCourse(@PathVariable("cid") int id, @RequestBody Course c) {
		return cs.update(id, c);
	}
	
	@GetMapping("/course/{cid}")
	public Course searchCourse(@PathVariable("cid") int id) {
		return cs.search(id);
	}
}
