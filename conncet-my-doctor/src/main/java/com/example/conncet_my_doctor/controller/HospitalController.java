package com.example.conncet_my_doctor.controller;


import com.example.conncet_my_doctor.model.Hospital;
import com.example.conncet_my_doctor.service.HospitalService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.*;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/hospitals")
@CrossOrigin("*")
public class HospitalController {

    @Autowired
    private HospitalService hospitalService;

    // --- CRUD APIs ---

    @GetMapping
    public ResponseEntity<Page<Hospital>> getAllHospitals(
            @RequestParam(required = false) String keyword,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "5") int size) {

        Pageable pageable = PageRequest.of(page, size, Sort.by("hospitalName"));
        Page<Hospital> hospitals = hospitalService.getAllHospitals(keyword, pageable);
        return ResponseEntity.ok(hospitals);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Hospital> getHospitalById(@PathVariable Integer id) {
        Optional<Hospital> hospital = hospitalService.getHospitalById(id);
        return hospital.map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<Hospital> createHospital(@RequestBody Hospital hospital) {
        Hospital created = hospitalService.createHospital(hospital);
        return new ResponseEntity<>(created, HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Hospital> updateHospital(@PathVariable Integer id, @RequestBody Hospital hospital) {
        Hospital updated = hospitalService.updateHospital(id, hospital);
        return ResponseEntity.ok(updated);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteHospital(@PathVariable Integer id) {
        hospitalService.deleteHospital(id);
        return ResponseEntity.noContent().build();
    }

    // --- SEARCH & FILTER APIs ---

    @GetMapping("/search")
    public ResponseEntity<List<Hospital>> searchByName(@RequestParam String name) {
        return ResponseEntity.ok(hospitalService.searchByName(name));
    }

    @GetMapping("/filter")
    public ResponseEntity<List<Hospital>> filterByCityAndType(
            @RequestParam(required = false) String city,
            @RequestParam(required = false) String type) {
        return ResponseEntity.ok(hospitalService.filterByCityAndType(city, type));
    }

    @GetMapping("/rating")
    public ResponseEntity<List<Hospital>> filterByRating(@RequestParam BigDecimal min) {
        return ResponseEntity.ok(hospitalService.filterByRating(min));
    }

    @GetMapping("/established")
    public ResponseEntity<List<Hospital>> getByEstablishedYear(@RequestParam Integer year) {
        return ResponseEntity.ok(hospitalService.getHospitalsByEstablishedYear(year));
    }

    // 🚀 Nearby hospitals – placeholder (future)
    @GetMapping("/nearby")
    public ResponseEntity<String> getNearbyHospitals(
            @RequestParam double lat,
            @RequestParam double lng,
            @RequestParam double radius) {
        // Future: implement with coordinates & Haversine formula
        return ResponseEntity.ok("Geo-filtering will be implemented soon!");
    }
}
