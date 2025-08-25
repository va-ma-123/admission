package com.admproject.Admission.repository;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.admproject.Admission.model.Course;

@Repository
@Qualifier("courseRepo")
public interface CourseRepository extends JpaRepository<Course, Integer>{
	
}
