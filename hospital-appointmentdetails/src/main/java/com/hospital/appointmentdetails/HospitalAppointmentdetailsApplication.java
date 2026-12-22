package com.hospital.appointmentdetails;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;

@SpringBootApplication
@EnableFeignClients
public class HospitalAppointmentdetailsApplication {

	public static void main(String[] args) {
		SpringApplication.run(HospitalAppointmentdetailsApplication.class, args);
	}

}
