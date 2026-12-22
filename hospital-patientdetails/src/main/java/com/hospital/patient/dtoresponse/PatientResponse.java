package com.hospital.patient.dtoresponse;

import com.hospital.patient.dtorequest.PatientCreateRequestDTO;

import jakarta.persistence.Column;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Builder
@NoArgsConstructor
@AllArgsConstructor
@Data
public class PatientResponse {
	
    private int patientId;
	private String patientName;
	private long phoneNum;
	private int age;
	private String gender;
	private int  doctorId;
	private String doctorName;

}
