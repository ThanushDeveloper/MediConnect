package com.example.conncet_my_doctor.controller;

import com.example.conncet_my_doctor.model.Patient;
import com.example.conncet_my_doctor.service.PatientService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/patients")
@CrossOrigin("*")
public class PatientController {

    @Autowired
    private PatientService patientService;

    @GetMapping public ResponseEntity<List<Patient>> getAll() { return ResponseEntity.ok(patientService.getAllPatients()); }
    @GetMapping("/{id}") public ResponseEntity<Patient> getById(@PathVariable Integer id) { return ResponseEntity.ok(patientService.getPatientById(id)); }
    @PostMapping public ResponseEntity<Patient> create(@RequestBody Patient patient) { return new ResponseEntity<>(patientService.createPatient(patient), HttpStatus.CREATED); }
    @PutMapping("/{id}") public ResponseEntity<Patient> update(@PathVariable Integer id, @RequestBody Patient patient) { return ResponseEntity.ok(patientService.updatePatient(id, patient)); }
    @DeleteMapping("/{id}") public ResponseEntity<Void> delete(@PathVariable Integer id) { patientService.deletePatient(id); return ResponseEntity.noContent().build(); }

    @GetMapping("/search") public ResponseEntity<List<Patient>> search(@RequestParam String name) { return ResponseEntity.ok(patientService.searchByName(name)); }
    @GetMapping("/filter") public ResponseEntity<List<Patient>> filter(@RequestParam String gender, @RequestParam String bloodGroup) { return ResponseEntity.ok(patientService.filterByGenderAndBlood(gender, bloodGroup)); }
    @GetMapping("/by-author/{authorId}") public ResponseEntity<List<Patient>> getByAuthor(@PathVariable Integer authorId) { return ResponseEntity.ok(patientService.getByAuthorId(authorId)); }
    @GetMapping("/recent") public ResponseEntity<List<Patient>> recent() { return ResponseEntity.ok(patientService.getRecentPatients()); }
    @GetMapping("/count") public ResponseEntity<Long> count() { return ResponseEntity.ok(patientService.countPatients()); }
}
