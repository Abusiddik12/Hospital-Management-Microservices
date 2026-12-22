package com.hospital.doctor.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.hospital.doctor.builder.DoctorBuilder;
import com.hospital.doctor.dao.DoctorRepository;
import com.hospital.doctor.dtorequest.DoctorCreateRequestDTO;
import com.hospital.doctor.dtoresponse.DoctorResponse;
import com.hospital.doctor.entity.Doctor;


@Service
public class DoctorService {

	@Autowired
	DoctorRepository doctorrepo;

	public DoctorResponse createUser(DoctorCreateRequestDTO doctorCreateRequest) {

		Doctor doctor = DoctorBuilder.addDoctorFromDoctorCreateRequest(doctorCreateRequest);

		Doctor saveDoctor = doctorrepo.save(doctor);

		DoctorResponse response = DoctorBuilder.getDoctorFromResponse(saveDoctor);

		return response;
	}

	public DoctorResponse getDoctorById(int id) {

		Doctor getdoctor = doctorrepo.getById(id);

		DoctorResponse response = DoctorBuilder.getDoctorFromResponse(getdoctor);

		return response;
	}

	public String getDeleteById(int id) {

		doctorrepo.deleteById(id);

		return "Deleted Sucesfully";
	}

	public DoctorResponse updatedoctor(int doctorId, DoctorCreateRequestDTO doctorCreateRequest) {
		Doctor doctordetails = doctorrepo.findById(doctorId)
				.orElseThrow(() -> new RuntimeException("doctor not found with id : " + doctorId));

		doctordetails.setDoctorName(doctorCreateRequest.getDoctorName());
		doctordetails.setSalary(doctorCreateRequest.getSalary());
		doctordetails.setSpecialistCategory(doctorCreateRequest.getSpecialistCategory());

		Doctor UpdatedDoctor = doctorrepo.save(doctordetails);

		DoctorResponse response = DoctorBuilder.getDoctorFromResponse(UpdatedDoctor);

		return response;
	}

	public List<DoctorResponse> getAllDoctors() {
		
		 return doctorrepo.findAll().stream().map(DoctorBuilder::getDoctorFromResponse).toList();
	}

}
