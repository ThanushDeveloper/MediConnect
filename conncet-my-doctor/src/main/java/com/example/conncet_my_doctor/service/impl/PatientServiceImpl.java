package com.example.conncet_my_doctor.service.impl;

import com.example.conncet_my_doctor.model.Patient;
import com.example.conncet_my_doctor.repository.PatientRepository;
import com.example.conncet_my_doctor.service.PatientService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PatientServiceImpl implements PatientService {

    @Autowired
    private PatientRepository patientRepository;

    public List<Patient> getAllPatients() { return patientRepository.findAll(); }

    public Patient getPatientById(Integer id) {
        return patientRepository.findById(id).orElse(null);
    }

    public Patient createPatient(Patient patient) {
        return patientRepository.save(patient);
    }

    public Patient updatePatient(Integer id, Patient patient) {
        patient.setPatientId(id);
        return patientRepository.save(patient);
    }

    public void deletePatient(Integer id) {
        patientRepository.deleteById(id);
    }

    public List<Patient> searchByName(String name) {
        return patientRepository.findByNameContainingIgnoreCase(name);
    }

    public List<Patient> filterByGenderAndBlood(String gender, String bloodGroup) {
        return patientRepository.findByGenderAndBloodGroup(gender, bloodGroup);
    }

    public List<Patient> getByAuthorId(Integer authorId) {
        return patientRepository.findByAuthorId(authorId);
    }

    public List<Patient> getRecentPatients() {
        return patientRepository.findRecentPatients();
    }

    public Long countPatients() {
        return patientRepository.countPatients();
    }
}
