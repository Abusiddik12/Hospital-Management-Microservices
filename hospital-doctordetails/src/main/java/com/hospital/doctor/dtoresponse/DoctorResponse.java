package com.hospital.doctor.dtoresponse;

import com.hospital.doctor.entity.Doctor;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class DoctorResponse {
	
private int doctorId;
	
	private String doctorName;
	
	private Long salary;
	
	private String specialistCategory;

}
