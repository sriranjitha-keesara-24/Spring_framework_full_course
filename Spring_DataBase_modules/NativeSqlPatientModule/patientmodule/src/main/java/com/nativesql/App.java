package com.nativesql;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class App {
    public static void main(String[] args) {

        AnnotationConfigApplicationContext context = new AnnotationConfigApplicationContext();

        context.scan("com.nativesql");
        context.refresh();

        PatientNativeDbOperations operations = context.getBean(PatientNativeDbOperations.class);

        Patient patient = new Patient();
        patient.setPatientName("Jyoshitha");
        patient.setPatientId(12);
        patient.setEmail("jyoshitha@gmail.com");
        patient.setPhoneNumber("7447886475");

        operations.savePatient(patient); // Save the patient first
        operations.getPatientDetails(); // Then fetch and display all patients

        context.close();
    }
}