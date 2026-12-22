package com.hospital.patient.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.hospital.patient.dtorequest.PatientCreateRequestDTO;
import com.hospital.patient.dtoresponse.PatientResponse;
import com.hospital.patient.service.PatientService;

@RestController
@RequestMapping("/patients")
public class PatientController {
	
	@Autowired
	PatientService patientservice;
	
	@PostMapping
	public PatientResponse savePatient(@RequestBody PatientCreateRequestDTO patientCreateRequest)
	{
		return patientservice.createUser(patientCreateRequest);
	}
	
	@GetMapping("/getallpatients")
	public List<PatientResponse> getAllPatientDetails()
	{
		return patientservice.getAllPatients();
	}
	
	
	@DeleteMapping("{id}")
	public String deletePatientById(@PathVariable int id)
	{
	   patientservice.deletePatientrecord(id);
	   
	   return "User deleted Sucessfully!!!!";
	}
	
	@GetMapping("{id}")
	public PatientResponse getPatientById(@PathVariable("id") int id)
	{
		return patientservice.getpatientById(id);
	}
	
	@PutMapping("/{patientId}")
	public PatientResponse updatePatient(@PathVariable int patientId,  @RequestBody PatientCreateRequestDTO patientupdateRequest)
	{
		return patientservice.updatePatient(patientId,patientupdateRequest); 
	}

}
