package com.example.conncet_my_doctor.controller;

import com.example.conncet_my_doctor.model.Appointment;

import com.example.conncet_my_doctor.service.AppointmentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.time.LocalDate;
import java.util.*;

@RestController
@RequestMapping("/api/appointments")
@CrossOrigin("*")
public class AppointmentController {

    @Autowired
    private AppointmentService appointmentService;

    // 1️⃣ Create
    @PostMapping
    public ResponseEntity<Appointment> create(@RequestBody Appointment appointment) {
        return ResponseEntity.ok(appointmentService.create(appointment));
    }

    // 2️⃣ Get All
    @GetMapping
    public ResponseEntity<List<Appointment>> getAll() {
        return ResponseEntity.ok(appointmentService.getAll());
    }

    // 3️⃣ Get By ID
    @GetMapping("/{id}")
    public ResponseEntity<Appointment> getById(@PathVariable Long id) {
        return appointmentService.getById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // 4️⃣ Update
    @PutMapping("/{id}")
    public ResponseEntity<Appointment> update(@PathVariable Long id, @RequestBody Appointment appointment) {
        Appointment updated = appointmentService.update(id, appointment);
        return updated != null ? ResponseEntity.ok(updated) : ResponseEntity.notFound().build();
    }

    // 5️⃣ Delete
    @DeleteMapping("/{id}")
    public ResponseEntity<String> delete(@PathVariable Long id) {
        appointmentService.delete(id);
        return ResponseEntity.ok("Appointment deleted successfully");
    }

    // 6️⃣ Filters
    @GetMapping("/doctor/{doctorId}")
    public ResponseEntity<List<Appointment>> getByDoctor(@PathVariable Long doctorId) {
        return ResponseEntity.ok(appointmentService.getByDoctor(doctorId));
    }

    @GetMapping("/patient/{patientId}")
    public ResponseEntity<List<Appointment>> getByPatient(@PathVariable Long patientId) {
        return ResponseEntity.ok(appointmentService.getByPatient(patientId));
    }

    @GetMapping("/hospital/{hospitalId}")
    public ResponseEntity<List<Appointment>> getByHospital(@PathVariable Long hospitalId) {
        return ResponseEntity.ok(appointmentService.getByHospital(hospitalId));
    }

    @GetMapping("/status/{status}")
    public ResponseEntity<List<Appointment>> getByStatus(@PathVariable String status) {
        return ResponseEntity.ok(appointmentService.getByStatus(status));
    }

    @GetMapping("/date/{date}")
    public ResponseEntity<List<Appointment>> getByDate(@PathVariable String date) {
        return ResponseEntity.ok(appointmentService.getByDate(LocalDate.parse(date)));
    }

    // 7️⃣ Update Status
    @PutMapping("/{id}/status")
    public ResponseEntity<Appointment> updateStatus(@PathVariable Long id, @RequestBody Map<String, String> body) {
        Appointment updated = appointmentService.updateStatus(id, body.get("status"));
        return updated != null ? ResponseEntity.ok(updated) : ResponseEntity.notFound().build();
    }

    // 8️⃣ Upcoming
    @GetMapping("/upcoming")
    public ResponseEntity<List<Appointment>> getUpcoming() {
        return ResponseEntity.ok(appointmentService.getUpcoming());
    }

    // 9️⃣ Analytics
    @GetMapping("/count")
    public ResponseEntity<Long> getCount() {
        return ResponseEntity.ok(appointmentService.getTotalCount());
    }

    @GetMapping("/count/status")
    public ResponseEntity<List<Object[]>> getCountByStatus() {
        return ResponseEntity.ok(appointmentService.getCountByStatus());
    }

    @GetMapping("/count/doctor/{doctorId}")
    public ResponseEntity<Long> getCountByDoctor(@PathVariable Long doctorId) {
        return ResponseEntity.ok(appointmentService.getCountByDoctor(doctorId));
    }

    @GetMapping("/today")
    public ResponseEntity<List<Appointment>> getTodayAppointments() {
        return ResponseEntity.ok(appointmentService.getTodayAppointments());
    }

    @GetMapping("/week")
    public ResponseEntity<List<Appointment>> getWeekAppointments() {
        return ResponseEntity.ok(appointmentService.getWeekAppointments());
    }
}
