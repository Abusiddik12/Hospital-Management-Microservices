package com.hospital.doctor.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.hospital.doctor.dtorequest.DoctorCreateRequestDTO;
import com.hospital.doctor.dtoresponse.DoctorResponse;
import com.hospital.doctor.service.DoctorService;

@RestController
@RequestMapping("/doctor")
public class DoctorController {

	@Autowired
	DoctorService doctorservice;

	@PostMapping
	public DoctorResponse saveDoctor(@RequestBody DoctorCreateRequestDTO doctorCreateRequest) {
		return doctorservice.createUser(doctorCreateRequest);
	}

	@GetMapping("{id}")
	public DoctorResponse getdoctorById(@PathVariable int id) {
		return doctorservice.getDoctorById(id);
	}

	@DeleteMapping("{id}")
	public String deleteDoctorById(@PathVariable int id) {
		doctorservice.getDeleteById(id);
		return "Deleted Sucessfully";
	}
	
	@PutMapping("/{doctorId}")
	public DoctorResponse updatedoctor(@PathVariable int doctorId,  @RequestBody DoctorCreateRequestDTO doctorCreateRequest)
	{
		return doctorservice.updatedoctor(doctorId,doctorCreateRequest); 
	}
	
	@GetMapping("/getalldoctors")
	public List<DoctorResponse> getAllPatientDetails()
	{
		return doctorservice.getAllDoctors();
	}
}
