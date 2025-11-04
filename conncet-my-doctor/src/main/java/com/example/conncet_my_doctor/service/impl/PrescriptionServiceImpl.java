package com.example.conncet_my_doctor.service.impl;

import com.example.conncet_my_doctor.model.Prescription;
import com.example.conncet_my_doctor.repository.PrescriptionRepository;
import com.example.conncet_my_doctor.service.PrescriptionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PrescriptionServiceImpl implements PrescriptionService {

    @Autowired
    private PrescriptionRepository prescriptionRepository;

    @Override
    public Prescription createPrescription(Prescription prescription) {
        return prescriptionRepository.save(prescription);
    }

    @Override
    public List<Prescription> getAllPrescriptions() {
        return prescriptionRepository.findAll();
    }

    @Override
    public Prescription getPrescriptionById(Long id) {
        return prescriptionRepository.findById(id).orElse(null);
    }

    @Override
    public Prescription updatePrescription(Long id, Prescription prescription) {
        Prescription existing = prescriptionRepository.findById(id).orElse(null);
        if (existing != null) {
            existing.setDiagnosis(prescription.getDiagnosis());
            existing.setPrescribedMedicines(prescription.getPrescribedMedicines());
            existing.setNotes(prescription.getNotes());
            existing.setNextVisitDate(prescription.getNextVisitDate());
            return prescriptionRepository.save(existing);
        }
        return null;
    }

    @Override
    public void deletePrescription(Long id) {
        prescriptionRepository.deleteById(id);
    }

    @Override
    public List<Prescription> getByAppointmentId(Long appointmentId) {
        return prescriptionRepository.findByAppointmentId(appointmentId);
    }

    @Override
    public List<Prescription> getByPatientId(Long patientId) {
        return prescriptionRepository.findByPatientId(patientId);
    }

    @Override
    public List<Prescription> getByDoctorId(Long doctorId) {
        return prescriptionRepository.findByDoctorId(doctorId);
    }

    @Override
    public List<Prescription> getByHospitalId(Long hospitalId) {
        return prescriptionRepository.findByHospitalId(hospitalId);
    }

    @Override
    public List<Prescription> getUpcomingVisits() {
        return prescriptionRepository.findUpcomingVisits();
    }

    @Override
    public List<Prescription> getWeekPrescriptions() {
        return prescriptionRepository.findWeekPrescriptions();
    }

    @Override
    public List<Prescription> getMonthPrescriptions() {
        return prescriptionRepository.findMonthPrescriptions();
    }

    @Override
    public Long countAll() {
        return prescriptionRepository.countAll();
    }

    @Override
    public Long countByDoctor(Long doctorId) {
        return prescriptionRepository.countByDoctor(doctorId);
    }

    @Override
    public Long countByPatient(Long patientId) {
        return prescriptionRepository.countByPatient(patientId);
    }
}
