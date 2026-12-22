package com.hospital.patient.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.hospital.patient.builder.PatientBuilder;
import com.hospital.patient.dao.PatientRepo;
import com.hospital.patient.dtorequest.PatientCreateRequestDTO;
import com.hospital.patient.dtoresponse.DoctorResponse;
import com.hospital.patient.dtoresponse.PatientResponse;
import com.hospital.patient.entity.Patient;
import com.hospital.patient.feign.DoctorFeignClient;

@Service
public class PatientService {

	@Autowired
	private PatientRepo patientrepo;

	@Autowired
	private DoctorFeignClient doctorClient;

	public PatientResponse createUser(PatientCreateRequestDTO patientCreateRequest) {

		Patient patient = PatientBuilder.buildPatientFromPatientCreateRequest(patientCreateRequest);

		Patient savePatient = patientrepo.save(patient);

		PatientResponse response = PatientBuilder.buildPatientResponse(savePatient);

		return response;

	}

	public List<PatientResponse> getAllPatients() {

		return patientrepo.findAll().stream().map(PatientBuilder::buildPatientResponse).toList();
	}

	public void deletePatientrecord(int id) {

		patientrepo.deleteById(id);


	}

	public PatientResponse getpatientById(int id) {

		Patient getPatient = patientrepo.getById(id);
		
		DoctorResponse doctor = doctorClient.getdoctorById(getPatient.getDoctorId());

		//PatientResponse response = PatientBuilder.buildPatientResponse(getPatient);

		return PatientBuilder.buildPatientResponseWithDoctorName
				(getPatient,doctor.getDoctorName());
	}

	public PatientResponse updatePatient(int patientId, PatientCreateRequestDTO patientupdateRequest) {

		Patient patientdetails = patientrepo.findById(patientId)
				.orElseThrow(() -> new RuntimeException("Patient not found with id : " + patientId));

		patientdetails.setPatientName(patientupdateRequest.getPatientName());
		patientdetails.setAge(patientupdateRequest.getAge());
		patientdetails.setGender(patientupdateRequest.getGender());
		patientdetails.setPhoneNum(patientupdateRequest.getPhoneNum());
		patientdetails.setDoctorId(patientupdateRequest.getDoctorId());

		Patient UpdatedPatient = patientrepo.save(patientdetails);

		PatientResponse response = PatientBuilder.buildPatientResponse(UpdatedPatient);

		return response;
	}

}
