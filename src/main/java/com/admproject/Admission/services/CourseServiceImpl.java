package com.admproject.Admission.services;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;

import com.admproject.Admission.model.Course;
import com.admproject.Admission.repository.CourseRepository;

@Service
public class CourseServiceImpl implements CourseService {

	
	@Autowired
	@Qualifier("courseRepo")
	private CourseRepository courseRepo;
	
	@Override
	public Course insert(Course c) {
		// TODO Auto-generated method stub
		return courseRepo.save(c);
	}

	@Override
	public List<Course> getAll() {
		// TODO Auto-generated method stub
		return courseRepo.findAll();
	}

	@Override
	public void delete(int cid) {
		// TODO Auto-generated method stub
		courseRepo.deleteById(cid);
	}

	@Override
	public Course update(int cid, Course nData) {
		// TODO Auto-generated method stub
		Optional<Course> opt=courseRepo.findById(cid);
		if(opt.isPresent()) {
			Course oldRec = opt.get();
			oldRec.setDuration(nData.getDuration());
			oldRec.setFees(nData.getFees());
			oldRec.setImagePath(nData.getImagePath());
			oldRec.setName(nData.getName());
			oldRec.setSeats(nData.getSeats());
			oldRec.setSyllabus(nData.getSyllabus());
			return courseRepo.save(oldRec);
		}
		return null;
	}

	@Override
	public Course search(int cid) {
		// TODO Auto-generated method stub
		Optional<Course> opt=courseRepo.findById(cid);
		if(opt.isPresent()) {
			Course oldRec = opt.get();
			return oldRec;
		}
		return null;
	}

}
