package com.admproject.Admission.services;

import java.util.List;

import com.admproject.Admission.model.Course;

public interface CourseService {
	Course insert(Course c);
	List<Course> getAll();
	void delete(int cid);
	Course update(int cid, Course nData);
	Course search(int cid);
}
