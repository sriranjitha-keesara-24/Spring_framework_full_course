package com.nativesql;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

@Component
public class PatientNativeDbOperations {

    @Autowired
    PatientNativeRepositoty patientNativeRepository;

    public void savePatient(Patient patient) {
        patientNativeRepository.save(patient);
    }

    // @Transactional
    // public void deletePatientByEmail(String email) {
    //     patientNativeRepository.deleteByPatientEmail(email);
    //     System.out.println("Patient with email '" + email + "' deleted successfully.");
    // }

    public void getPatientDetails() {
        List<Patient> patients = patientNativeRepository.getPatientDetails();
        for (Patient p : patients) {
            System.out.println("Patient ID: " + p.getPatientId());
            System.out.println("Patient Name: " + p.getPatientName());
            System.out.println("Email: " + p.getEmail());
            System.out.println("Phone Number: " + p.getPhoneNumber());
            System.out.println("-------------------------------");
        }
    }
}
