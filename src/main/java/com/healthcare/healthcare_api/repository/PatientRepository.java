package com.healthcare.healthcare_api.repository;

import com.healthcare.healthcare_api.model.Patient;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PatientRepository extends JpaRepository<Patient, Long> {
}