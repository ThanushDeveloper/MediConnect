package com.example.conncet_my_doctor.service;

import com.example.conncet_my_doctor.model.Prescription;
import java.util.List;

public interface PrescriptionService {
    Prescription createPrescription(Prescription prescription);
    List<Prescription> getAllPrescriptions();
    Prescription getPrescriptionById(Long id);
    Prescription updatePrescription(Long id, Prescription prescription);
    void deletePrescription(Long id);

    List<Prescription> getByAppointmentId(Long appointmentId);
    List<Prescription> getByPatientId(Long patientId);
    List<Prescription> getByDoctorId(Long doctorId);
    List<Prescription> getByHospitalId(Long hospitalId);
    List<Prescription> getUpcomingVisits();
    List<Prescription> getWeekPrescriptions();
    List<Prescription> getMonthPrescriptions();

    Long countAll();
    Long countByDoctor(Long doctorId);
    Long countByPatient(Long patientId);
}
