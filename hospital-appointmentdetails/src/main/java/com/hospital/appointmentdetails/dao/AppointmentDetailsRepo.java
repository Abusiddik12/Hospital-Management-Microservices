package com.hospital.appointmentdetails.dao;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.hospital.appointmentdetails.entity.AppointmentDetails;

@Repository
public interface AppointmentDetailsRepo extends JpaRepository<AppointmentDetails, Integer>{

}
