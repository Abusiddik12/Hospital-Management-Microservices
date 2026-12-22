package com.hospital.patient;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;


@SpringBootApplication(scanBasePackages = "com.hospital")
@EnableFeignClients
public class HospitalPatientdetailsApplication {
	
	public static void main(String[] args) {
	
		SpringApplication.run(HospitalPatientdetailsApplication.class, args);
	}
}
