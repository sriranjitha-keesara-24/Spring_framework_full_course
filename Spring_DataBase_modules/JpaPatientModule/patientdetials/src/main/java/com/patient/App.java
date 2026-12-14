package com.patient;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

/**
 * Hello world!
 *
 */
public class App {
    public static void main(String[] args) {
        AnnotationConfigApplicationContext context = new AnnotationConfigApplicationContext();
        context.scan("com.patient");
        context.refresh();
        PatientOperations operations = context.getBean(PatientOperations.class);
        Patient patient = new Patient();
        patient.setPatientName("Jyoshitha");
        patient.setPatientId(565644);
        patient.setPhoneNumber("8367667333");
        patient.setEmail("dbhgdghdvb@gmail.com");
        operations.addPatientDetails(patient);

    }
}
