package com.hospital.appointmentdetails.dtoresponse;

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
public class Appointmentresponse {

    private int appointmentId;
	
    private String patientName;

    private String doctorName;
	
	private LocalDate appointmentDate;
	
	private LocalTime appointmentTime;
	
	private String status;
	
}
