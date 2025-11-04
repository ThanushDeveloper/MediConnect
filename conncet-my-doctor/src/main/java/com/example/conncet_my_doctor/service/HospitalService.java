package com.example.conncet_my_doctor.service;


import com.example.conncet_my_doctor.model.Hospital;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

public interface HospitalService {

    // Core CRUD
    Page<Hospital> getAllHospitals(String keyword, Pageable pageable);
    Optional<Hospital> getHospitalById(Integer id);
    Hospital createHospital(Hospital hospital);
    Hospital updateHospital(Integer id, Hospital hospital);
    void deleteHospital(Integer id);

    // Search & Filters
    List<Hospital> searchByName(String name);
    List<Hospital> filterByCityAndType(String city, String type);
    List<Hospital> filterByRating(BigDecimal minRating);
    List<Hospital> getHospitalsByEstablishedYear(Integer year);
}

