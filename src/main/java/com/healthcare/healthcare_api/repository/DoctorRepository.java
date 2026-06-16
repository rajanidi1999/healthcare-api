package com.healthcare.healthcare_api.repository;

import com.healthcare.healthcare_api.model.Doctor;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DoctorRepository extends JpaRepository<Doctor, Long> {
}