package com.hospital.doctor.builder;

import com.hospital.doctor.dtorequest.DoctorCreateRequestDTO;
import com.hospital.doctor.dtoresponse.DoctorResponse;
import com.hospital.doctor.entity.Doctor;

public class DoctorBuilder {

	public static Doctor addDoctorFromDoctorCreateRequest(DoctorCreateRequestDTO doctorCreateRequest) {
		
		return   Doctor.builder().
				 doctorId(doctorCreateRequest.getDoctorId())
				.doctorName(doctorCreateRequest.getDoctorName())
				.salary(doctorCreateRequest.getSalary())
				.specialistCategory(doctorCreateRequest.getSpecialistCategory()).build();
	}

	public static DoctorResponse getDoctorFromResponse(Doctor doctor) {
		
		return   DoctorResponse.builder()
				.doctorId(doctor.getDoctorId())
				.doctorName(doctor.getDoctorName())
				.salary(doctor.getSalary())
				.specialistCategory(doctor.getSpecialistCategory()).build();
	}

}
