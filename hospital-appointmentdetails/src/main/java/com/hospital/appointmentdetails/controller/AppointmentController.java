package com.hospital.appointmentdetails.controller;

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

import com.hospital.appointmentdetails.dtorequest.AppointmentCreateDTORequest;
import com.hospital.appointmentdetails.dtoresponse.Appointmentresponse;
import com.hospital.appointmentdetails.service.AppointmentService;


@RestController
@RequestMapping("/appointment")
public class AppointmentController {
	
	@Autowired
	private AppointmentService appointmentservice;
	
	@PostMapping
	public Appointmentresponse saveAppointment(@RequestBody AppointmentCreateDTORequest appointmentCreateDTORequest )
	{
		return appointmentservice.saveAppointmentdetails(appointmentCreateDTORequest);
	}
	
	@GetMapping("/getallapointments")
	public List<Appointmentresponse> getAllAppointments()
	{
		return appointmentservice.getAllAppointment();
	}
	
	@DeleteMapping("{id}")
	public String deletePatientById(@PathVariable int id)
	{
		appointmentservice.deleteAppointmentrecord(id);
	   
	   return "Appointment deleted Sucessfully!!!!";
	}
	
	@GetMapping("{appointmentId}")
	public Appointmentresponse getAppointmentById(@PathVariable("appointmentId") int id)
	{
		return appointmentservice.getappointmentById(id);
	}
	
	@PutMapping("/{appointmentId}")
	public Appointmentresponse updateApppointment(@PathVariable int appointmentId,  @RequestBody AppointmentCreateDTORequest appointmentCreateDTORequest)
	{
		return appointmentservice.updateAppointmentdetails(appointmentId,appointmentCreateDTORequest); 
	}
	

}
