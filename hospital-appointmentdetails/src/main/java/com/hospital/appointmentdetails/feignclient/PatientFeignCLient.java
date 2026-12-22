package com.hospital.appointmentdetails.feignclient;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.hospital.appointmentdetails.dtoresponse.PatientResponse;


@FeignClient(name = "hospital-patientdetails", url = "${patient.service.url}")
public interface PatientFeignCLient {

	@GetMapping("/patients/{id}")
	public PatientResponse getPatientById(@PathVariable("id") int id);
}
