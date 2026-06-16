package com.healthcare.healthcare_api.controller;

import com.healthcare.healthcare_api.model.Patient;
import com.healthcare.healthcare_api.service.PatientService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/patients")
public class PatientController {

    private final PatientService patientService;

    public PatientController(PatientService patientService) {
        this.patientService = patientService;
    }

    @GetMapping
    public List<Patient> getAllPatients() {
        return patientService.getAllPatients();
    }

    @PostMapping
    public Patient createPatient(@RequestBody Patient patient) {
        return patientService.createPatient(patient);
    }

    @GetMapping("/{id}")
    public Patient getPatientById(@PathVariable Long id) {
        return patientService.getPatientById(id);
    }
    @GetMapping("/{id}/fhir")
public Object getPatientAsFhir(@PathVariable Long id) {

    Patient patient = patientService.getPatientById(id);

    return java.util.Map.of(
            "resourceType", "Patient",
            "id", patient.getId(),
            "name", java.util.List.of(
                    java.util.Map.of(
                            "family", patient.getLastName(),
                            "given", java.util.List.of(patient.getFirstName())
                    )
            ),
            "telecom", java.util.List.of(
                    java.util.Map.of(
                            "system", "phone",
                            "value", patient.getPhone()
                    ),
                    java.util.Map.of(
                            "system", "email",
                            "value", patient.getEmail()
                    )
            ),
            "birthDate", patient.getDateOfBirth()
    );
}
}