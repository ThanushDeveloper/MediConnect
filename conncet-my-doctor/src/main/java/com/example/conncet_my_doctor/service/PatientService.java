package com.example.conncet_my_doctor.service;

import com.example.conncet_my_doctor.model.Patient;
import java.util.List;

public interface PatientService {
    List<Patient> getAllPatients();
    Patient getPatientById(Integer id);
    Patient createPatient(Patient patient);
    Patient updatePatient(Integer id, Patient patient);
    void deletePatient(Integer id);
    List<Patient> searchByName(String name);
    List<Patient> filterByGenderAndBlood(String gender, String bloodGroup);
    List<Patient> getByAuthorId(Integer authorId);
    List<Patient> getRecentPatients();
    Long countPatients();
}
