package com.hospital.patient.dao;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.hospital.patient.entity.Patient;

@Repository
public interface PatientRepo extends JpaRepository<Patient, Integer> {

}
