package com.hospital.appointmentdetails.builder;

import org.springframework.beans.factory.annotation.Autowired;

import com.hospital.appointmentdetails.dtorequest.AppointmentCreateDTORequest;
import com.hospital.appointmentdetails.dtoresponse.Appointmentresponse;
import com.hospital.appointmentdetails.dtoresponse.DoctorResponse;
import com.hospital.appointmentdetails.dtoresponse.PatientResponse;
import com.hospital.appointmentdetails.entity.AppointmentDetails;


public class AppointmentBuilder {

	public static AppointmentDetails saveappointmentdtorequest(
			AppointmentCreateDTORequest appointmentCreateDTORequest, PatientResponse patient, DoctorResponse doctor) {

		
		return AppointmentDetails.builder().patientId(appointmentCreateDTORequest.getPatientId())
	            .patientName(patient.getPatientName()).
	             doctorName(doctor.getDoctorName())
				.doctorId(appointmentCreateDTORequest.getDoctorId())
				.appointmentDate(appointmentCreateDTORequest.getAppointmentDate())
				.appointmentTime(appointmentCreateDTORequest.getAppointmentTime()).
				status(appointmentCreateDTORequest.getStatus()).
				build();
	}
	
	

	public static Appointmentresponse getappointmentdetails(AppointmentDetails saveappointment) {

		return Appointmentresponse.builder().appointmentId(saveappointment.getAppointmentId())
				.patientName(saveappointment.getPatientName()).doctorName(saveappointment.getDoctorName())
				.appointmentDate(saveappointment.getAppointmentDate())
				.appointmentTime(saveappointment.getAppointmentTime()).status(saveappointment.getStatus()).build();
	}

}
