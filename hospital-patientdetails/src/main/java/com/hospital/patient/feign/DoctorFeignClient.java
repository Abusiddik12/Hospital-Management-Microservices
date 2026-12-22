package com.hospital.patient.feign;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.hospital.patient.dtoresponse.DoctorResponse;

@FeignClient(name = "hospital-doctordetails", url = "${doctor.service.url}")
public interface DoctorFeignClient {
	
	@GetMapping("/doctor/{id}")
	public DoctorResponse getdoctorById(@PathVariable("id") int id);
	//{
		//return doctorservice.getDoctorById(id);
	//}
}
