package com.healthcare.healthcare_api.repository;

import com.healthcare.healthcare_api.model.Appointment;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AppointmentRepository extends JpaRepository<Appointment, Long> {
}