package com.hospital.appointmentdetails.dtorequest;

import java.time.LocalDate;
import java.time.LocalTime;

import com.hospital.appointmentdetails.entity.AppointmentDetails;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AppointmentCreateDTORequest {
	
	private int patientId;
	
	private int doctorId;
	
	private LocalDate appointmentDate;
	
	private LocalTime appointmentTime;
	
	private String status;

}
