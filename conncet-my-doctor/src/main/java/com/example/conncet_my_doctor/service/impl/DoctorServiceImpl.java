package com.example.conncet_my_doctor.service.impl;

import com.example.conncet_my_doctor.model.Doctor;
import com.example.conncet_my_doctor.repository.DoctorRepository;
import com.example.conncet_my_doctor.service.DoctorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.*;

@Service
public class DoctorServiceImpl implements DoctorService {

    @Autowired
    private DoctorRepository repo;

    @Override
    public List<Doctor> getAllDoctors() {
        return repo.findAll();
    }

    @Override
    public Doctor getDoctorById(Long id) {
        return repo.findById(id).orElse(null);
    }

    @Override
    public Doctor addDoctor(Doctor doctor) {
        return repo.save(doctor);
    }

    @Override
    public Doctor updateDoctor(Long id, Doctor doctor) {
        Doctor existing = getDoctorById(id);
        if (existing != null) {
            existing.setDoctorName(doctor.getDoctorName());
            existing.setSpecialization(doctor.getSpecialization());
            existing.setDepartment(doctor.getDepartment());
            existing.setExperience(doctor.getExperience());
            existing.setQualification(doctor.getQualification());
            existing.setContactNo(doctor.getContactNo());
            existing.setEmail(doctor.getEmail());
            existing.setHospitalName(doctor.getHospitalName());
            existing.setConsultationFee(doctor.getConsultationFee());
            existing.setWorkingHours(doctor.getWorkingHours());
            return repo.save(existing);
        }
        return null;
    }

    @Override
    public void deleteDoctor(Long id) {
        repo.deleteById(id);
    }

    @Override
    public List<Doctor> getDoctorsByHospital(String hospitalName) {
        return repo.findByHospitalName(hospitalName);
    }

    @Override
    public List<Doctor> getDoctorsByDepartment(String department) {
        return repo.findByDepartment(department);
    }

    @Override
    public List<Doctor> getDoctorsBySpecialization(String specialization) {
        return repo.findBySpecialization(specialization);
    }

    @Override
    public List<Doctor> searchByName(String name) {
        return repo.findByDoctorNameContainingIgnoreCase(name);
    }

    @Override
    public Doctor login(String emailOrContact, String password) {
        Doctor doctor = repo.findByEmail(emailOrContact);
        if (doctor == null) doctor = repo.findByContactNo(emailOrContact);
        if (doctor != null && doctor.getPassword().equals(password)) {
            return doctor;
        }
        return null;
    }

    @Override
    public boolean changePassword(Long id, String oldPassword, String newPassword) {
        Doctor doctor = getDoctorById(id);
        if (doctor != null && doctor.getPassword().equals(oldPassword)) {
            doctor.setPassword(newPassword);
            repo.save(doctor);
            return true;
        }
        return false;
    }

    @Override
    public long getDoctorCount() {
        return repo.count();
    }

    @Override
    public List<Doctor> getDoctorsByExperience(int minExp) {
        return repo.findByExperienceGreaterThanEqual(minExp);
    }

    @Override
    public List<Doctor> getDoctorsByFeeRange(double min, double max) {
        return repo.findByConsultationFeeRange(min, max);
    }

    @Override
    public List<Doctor> sortByExperience() {
        return repo.findAll().stream()
                .sorted(Comparator.comparingInt(Doctor::getExperience).reversed())
                .toList();
    }

    @Override
    public List<Doctor> sortByFee() {
        return repo.findAll().stream()
                .sorted(Comparator.comparingDouble(Doctor::getConsultationFee))
                .toList();
    }
}
