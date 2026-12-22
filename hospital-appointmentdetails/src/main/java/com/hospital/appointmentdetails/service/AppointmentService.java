package com.hospital.appointmentdetails.service;

import com.hospital.appointmentdetails.builder.AppointmentBuilder;
import com.hospital.appointmentdetails.dao.AppointmentDetailsRepo;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.hospital.appointmentdetails.dtorequest.AppointmentCreateDTORequest;
import com.hospital.appointmentdetails.dtoresponse.Appointmentresponse;
import com.hospital.appointmentdetails.dtoresponse.DoctorResponse;
import com.hospital.appointmentdetails.dtoresponse.PatientResponse;
import com.hospital.appointmentdetails.entity.AppointmentDetails;
import com.hospital.appointmentdetails.feignclient.DoctorFeignClient;
import com.hospital.appointmentdetails.feignclient.PatientFeignCLient;

@Service
public class AppointmentService {

	@Autowired
	private AppointmentDetailsRepo appointmentrepo;

	@Autowired
	private DoctorFeignClient doctorfeign;

	@Autowired
	private PatientFeignCLient patientfeign;

	public Appointmentresponse saveAppointmentdetails(AppointmentCreateDTORequest appointmentCreateDTORequest) {

		PatientResponse patient = patientfeign.getPatientById(appointmentCreateDTORequest.getPatientId());
		DoctorResponse doctor = doctorfeign.getdoctorById(appointmentCreateDTORequest.getDoctorId());

		AppointmentDetails appointment = AppointmentBuilder.saveappointmentdtorequest(appointmentCreateDTORequest,
				patient, doctor);

		AppointmentDetails saveappointment = appointmentrepo.save(appointment);

		Appointmentresponse response = AppointmentBuilder.getappointmentdetails(saveappointment);

		return response;
	}

	public List<Appointmentresponse> getAllAppointment() {

		return appointmentrepo.findAll().stream().map(AppointmentBuilder::getappointmentdetails).toList();
	}

	public void deleteAppointmentrecord(int id) {

		appointmentrepo.deleteById(id);

	}

	public Appointmentresponse getappointmentById(int id) {

		AppointmentDetails appointmentdetails = appointmentrepo.getById(id);

		Appointmentresponse response = AppointmentBuilder.getappointmentdetails(appointmentdetails);

		return response;
	}

	public Appointmentresponse updateAppointmentdetails(int appointmentId,
			AppointmentCreateDTORequest appointmentCreateDTORequest) {
		
		AppointmentDetails details = appointmentrepo.findById(appointmentId)
				.orElseThrow(() -> new RuntimeException("Appointment not found with id : " + appointmentId));

		details.setStatus(appointmentCreateDTORequest.getStatus());
		details.setAppointmentDate(appointmentCreateDTORequest.getAppointmentDate());
		details.setAppointmentTime(appointmentCreateDTORequest.getAppointmentTime());
		details.setDoctorId(appointmentCreateDTORequest.getDoctorId());
		details.setPatientId(appointmentCreateDTORequest.getPatientId());

		AppointmentDetails UpdatedAppointment = appointmentrepo.save(details);

		Appointmentresponse response = AppointmentBuilder.getappointmentdetails(UpdatedAppointment);

		return response;
	}
	
	

}
