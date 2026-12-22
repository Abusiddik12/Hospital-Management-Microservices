package com.hospital.appointmentdetails.feignclient;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.hospital.appointmentdetails.dtoresponse.DoctorResponse;

@FeignClient(name = "hospital-doctordetails", url = "${doctor.service.url}")
public interface DoctorFeignClient {
	
	@GetMapping("/doctor/{id}")
	public DoctorResponse getdoctorById(@PathVariable("id") int id);

}
