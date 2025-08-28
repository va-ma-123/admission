package com.admproject.Admission.services;

import java.util.List;

import com.admproject.Admission.model.Booking;

public interface BookingService {
	Booking insert(Booking b);
	List<Booking> getAll();
	void cancelBooking(int bid);
}
