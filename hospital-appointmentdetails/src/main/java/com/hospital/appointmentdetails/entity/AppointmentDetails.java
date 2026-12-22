package com.hospital.appointmentdetails.entity;

import java.time.LocalDate;
import java.time.LocalTime;


import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AppointmentDetails {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int appointmentId;
	
	private int patientId;
	
	private int doctorId;
	
	private String patientName;
	
	private String doctorName;
	
	private LocalDate appointmentDate;
	
	private LocalTime appointmentTime;
	
	private String status;
	

}
