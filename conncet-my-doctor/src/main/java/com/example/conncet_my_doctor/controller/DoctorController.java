package com.example.conncet_my_doctor.controller;

import com.example.conncet_my_doctor.model.Doctor;
import com.example.conncet_my_doctor.service.DoctorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/doctors")
@CrossOrigin("*")
public class DoctorController {

    @Autowired
    private DoctorService service;

    // 🟢 Basic CRUD
    @GetMapping
    public List<Doctor> getAllDoctors() { return service.getAllDoctors(); }

    @GetMapping("/{id}")
    public Doctor getDoctorById(@PathVariable Long id) { return service.getDoctorById(id); }

    @PostMapping
    public Doctor addDoctor(@RequestBody Doctor doctor) { return service.addDoctor(doctor); }

    @PutMapping("/{id}")
    public Doctor updateDoctor(@PathVariable Long id, @RequestBody Doctor doctor) {
        return service.updateDoctor(id, doctor);
    }

    @DeleteMapping("/{id}")
    public String deleteDoctor(@PathVariable Long id) {
        service.deleteDoctor(id);
        return "Doctor deleted successfully!";
    }

    // 🟣 Filters
    @GetMapping("/hospital/{hospitalName}")
    public List<Doctor> getByHospital(@PathVariable String hospitalName) {
        return service.getDoctorsByHospital(hospitalName);
    }

    @GetMapping("/department/{department}")
    public List<Doctor> getByDepartment(@PathVariable String department) {
        return service.getDoctorsByDepartment(department);
    }

    @GetMapping("/specialization/{specialization}")
    public List<Doctor> getBySpecialization(@PathVariable String specialization) {
        return service.getDoctorsBySpecialization(specialization);
    }

    @GetMapping("/search")
    public List<Doctor> searchByName(@RequestParam String name) {
        return service.searchByName(name);
    }

    // 🔐 Login + Password
    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody Map<String, String> body) {
        String emailOrContact = body.get("email");
        String password = body.get("password");
        Doctor doctor = service.login(emailOrContact, password);
        if (doctor != null) return ResponseEntity.ok(doctor);
        return ResponseEntity.badRequest().body("Invalid credentials");
    }

    @PutMapping("/change-password/{id}")
    public ResponseEntity<?> changePassword(@PathVariable Long id, @RequestBody Map<String, String> body) {
        boolean success = service.changePassword(id, body.get("oldPassword"), body.get("newPassword"));
        return success ? ResponseEntity.ok("Password changed successfully!")
                : ResponseEntity.badRequest().body("Old password incorrect!");
    }

    // 📊 Advanced
    @GetMapping("/count")
    public long getDoctorCount() { return service.getDoctorCount(); }

    @GetMapping("/experience/{minExp}")
    public List<Doctor> getByExperience(@PathVariable int minExp) {
        return service.getDoctorsByExperience(minExp);
    }

    @GetMapping("/consultation-fee-range")
    public List<Doctor> getByFeeRange(@RequestParam double min, @RequestParam double max) {
        return service.getDoctorsByFeeRange(min, max);
    }

    @GetMapping("/sort/by-experience")
    public List<Doctor> sortByExperience() { return service.sortByExperience(); }

    @GetMapping("/sort/by-fee")
    public List<Doctor> sortByFee() { return service.sortByFee(); }
}
