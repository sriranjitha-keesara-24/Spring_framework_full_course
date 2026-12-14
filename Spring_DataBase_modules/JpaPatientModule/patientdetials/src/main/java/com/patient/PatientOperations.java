package com.patient;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class PatientOperations {

    // Creating the patient Repository for objects
    @Autowired
    PatientRepository patientRepository;

    public void addPatientDetails(Patient patient) {
        patientRepository.save(patient);
    }

}
