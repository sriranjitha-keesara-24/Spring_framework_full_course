package com.nativesql;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Component;

@Component
public interface PatientNativeRepositoty extends JpaRepository<Patient, Integer> {
    // Write the Query or native sql query for selecting the data by using @Query
    // Annotation

    @Query(value = "Select * from Patient", nativeQuery = true)
    List<Patient> getPatientDetails();

    @Query(value = "Select * from Patient where email = ?1", nativeQuery = true)
    List<Patient> getByPatientEmail();

    // @Modifying
    // @Query(value = "delete from Patient where email = ?1", nativeQuery = true)
    // void deleteByPatientEmail(String email);

}
