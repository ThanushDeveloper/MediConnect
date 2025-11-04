package com.example.conncet_my_doctor.repository;

import com.example.conncet_my_doctor.model.Patient;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import java.util.List;

public interface PatientRepository extends JpaRepository<Patient, Integer> {
    List<Patient> findByNameContainingIgnoreCase(String name);
    List<Patient> findByGenderAndBloodGroup(String gender, String bloodGroup);
    List<Patient> findByAuthorId(Integer authorId);

    @Query("SELECT p FROM Patient p ORDER BY p.createdAt DESC LIMIT 10")
    List<Patient> findRecentPatients();

    @Query("SELECT COUNT(p) FROM Patient p")
    Long countPatients();
}
