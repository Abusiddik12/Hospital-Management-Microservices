package com.hospital.patient.builder;

import com.hospital.patient.dtorequest.PatientCreateRequestDTO;
import com.hospital.patient.dtoresponse.PatientResponse;
import com.hospital.patient.entity.Patient;

public class PatientBuilder {
	
	public static Patient buildPatientFromPatientCreateRequest(PatientCreateRequestDTO patientCreateRequest)
	{
		
		return Patient.builder()
				.patientName(patientCreateRequest.getPatientName()).
				 age(patientCreateRequest.getAge()).
				 phoneNum(patientCreateRequest.getPhoneNum()).
				 gender(patientCreateRequest.getGender()).
				 doctorId(patientCreateRequest.getDoctorId()).build();
	}
	
	public static PatientResponse buildPatientResponse(Patient patient)
	{
		return PatientResponse.builder().
				patientId(patient.getPatientId()).
				 patientName(patient.getPatientName()).
				 age(patient.getAge()).
				 phoneNum(patient.getPhoneNum()).
				 gender(patient.getGender()).
				 doctorId(patient.getDoctorId()).
				 build();
	}
	
	public static PatientResponse buildPatientResponseWithDoctorName(Patient patient, String doctorName)
	{
		return PatientResponse.builder().
				patientId(patient.getPatientId()).
				 patientName(patient.getPatientName()).
				 age(patient.getAge()).
				 phoneNum(patient.getPhoneNum()).
				 gender(patient.getGender()).
				 doctorId(patient.getDoctorId()).
				 doctorName(doctorName).
				 build();
	}

}
