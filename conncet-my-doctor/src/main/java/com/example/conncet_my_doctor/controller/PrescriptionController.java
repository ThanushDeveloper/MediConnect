package com.example.conncet_my_doctor.controller;

import com.example.conncet_my_doctor.model.Prescription;
import com.example.conncet_my_doctor.service.PrescriptionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/prescriptions")
@CrossOrigin("*")
public class PrescriptionController {

    @Autowired
    private PrescriptionService prescriptionService;

    @PostMapping
    public ResponseEntity<Prescription> create(@RequestBody Prescription prescription) {
        return ResponseEntity.ok(prescriptionService.createPrescription(prescription));
    }

    @GetMapping
    public ResponseEntity<List<Prescription>> getAll() {
        return ResponseEntity.ok(prescriptionService.getAllPrescriptions());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Prescription> getById(@PathVariable Long id) {
        return ResponseEntity.ok(prescriptionService.getPrescriptionById(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Prescription> update(@PathVariable Long id, @RequestBody Prescription prescription) {
        return ResponseEntity.ok(prescriptionService.updatePrescription(id, prescription));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        prescriptionService.deletePrescription(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/appointment/{appointmentId}")
    public ResponseEntity<List<Prescription>> byAppointment(@PathVariable Long appointmentId) {
        return ResponseEntity.ok(prescriptionService.getByAppointmentId(appointmentId));
    }

    @GetMapping("/patient/{patientId}")
    public ResponseEntity<List<Prescription>> byPatient(@PathVariable Long patientId) {
        return ResponseEntity.ok(prescriptionService.getByPatientId(patientId));
    }

    @GetMapping("/doctor/{doctorId}")
    public ResponseEntity<List<Prescription>> byDoctor(@PathVariable Long doctorId) {
        return ResponseEntity.ok(prescriptionService.getByDoctorId(doctorId));
    }

    @GetMapping("/hospital/{hospitalId}")
    public ResponseEntity<List<Prescription>> byHospital(@PathVariable Long hospitalId) {
        return ResponseEntity.ok(prescriptionService.getByHospitalId(hospitalId));
    }

    @GetMapping("/week")
    public ResponseEntity<List<Prescription>> weekPrescriptions() {
        return ResponseEntity.ok(prescriptionService.getWeekPrescriptions());
    }

    @GetMapping("/month")
    public ResponseEntity<List<Prescription>> monthPrescriptions() {
        return ResponseEntity.ok(prescriptionService.getMonthPrescriptions());
    }

    @GetMapping("/upcoming")
    public ResponseEntity<List<Prescription>> upcomingVisits() {
        return ResponseEntity.ok(prescriptionService.getUpcomingVisits());
    }

    @GetMapping("/count")
    public ResponseEntity<Long> totalCount() {
        return ResponseEntity.ok(prescriptionService.countAll());
    }

    @GetMapping("/count/doctor/{doctorId}")
    public ResponseEntity<Long> countByDoctor(@PathVariable Long doctorId) {
        return ResponseEntity.ok(prescriptionService.countByDoctor(doctorId));
    }

    @GetMapping("/count/patient/{patientId}")
    public ResponseEntity<Long> countByPatient(@PathVariable Long patientId) {
        return ResponseEntity.ok(prescriptionService.countByPatient(patientId));
    }
}
