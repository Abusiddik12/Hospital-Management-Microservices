package com.hospital.patient.dtorequest;


import jakarta.persistence.Column;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Builder
@NoArgsConstructor
@AllArgsConstructor
@Data
public class PatientCreateRequestDTO {
	
   private String patientName;

	private long phoneNum;
	
	private int age;
	
	private String gender;
	
	private int  doctorId;

}
