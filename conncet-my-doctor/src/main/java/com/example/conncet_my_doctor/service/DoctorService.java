package com.example.conncet_my_doctor.service;

import com.example.conncet_my_doctor.model.Doctor;
import java.util.List;

public interface DoctorService {
    List<Doctor> getAllDoctors();
    Doctor getDoctorById(Long id);
    Doctor addDoctor(Doctor doctor);
    Doctor updateDoctor(Long id, Doctor doctor);
    void deleteDoctor(Long id);

    List<Doctor> getDoctorsByHospital(String hospitalName);
    List<Doctor> getDoctorsByDepartment(String department);
    List<Doctor> getDoctorsBySpecialization(String specialization);
    List<Doctor> searchByName(String name);

    Doctor login(String emailOrContact, String password);
    boolean changePassword(Long id, String oldPassword, String newPassword);

    long getDoctorCount();
    List<Doctor> getDoctorsByExperience(int minExp);
    List<Doctor> getDoctorsByFeeRange(double min, double max);
    List<Doctor> sortByExperience();
    List<Doctor> sortByFee();
}
