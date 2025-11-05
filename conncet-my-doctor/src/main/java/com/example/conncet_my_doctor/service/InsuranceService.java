package com.example.conncet_my_doctor.service;

import com.example.conncet_my_doctor.model.Insurance;
import java.util.Optional;

public interface InsuranceService {
    Optional<Insurance> findByPolicy(String policyNo);
    Optional<Insurance> findByPatient(Long patientId);
    Optional<Insurance> findByAadhaar(String aadhaarNo);

    /**
     * Returns how much the insurance will cover for a given amount (min(coverage, amount))
     */
    Double calculateCoverage(Insurance insurance, Double billAmount);
}
