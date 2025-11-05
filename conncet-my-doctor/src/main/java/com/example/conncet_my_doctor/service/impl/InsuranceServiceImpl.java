package com.example.conncet_my_doctor.service.impl;

import com.example.conncet_my_doctor.model.Insurance;
import com.example.conncet_my_doctor.repository.InsuranceRepository;
import com.example.conncet_my_doctor.service.InsuranceService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.Optional;

@Service
public class InsuranceServiceImpl implements InsuranceService {

    @Autowired
    private InsuranceRepository insuranceRepository;

    @Override
    public Optional<Insurance> findByPolicy(String policyNo) {
        return insuranceRepository.findByPolicyNo(policyNo);
    }

    @Override
    public Optional<Insurance> findByPatient(Long patientId) {
        return insuranceRepository.findByPatientId(patientId);
    }

    @Override
    public Optional<Insurance> findByAadhaar(String aadhaarNo) {
        return insuranceRepository.findByAadhaarNo(aadhaarNo);
    }

    @Override
    public Double calculateCoverage(Insurance insurance, Double billAmount) {
        if (insurance == null) return 0.0;
        if (!Boolean.TRUE.equals(insurance.getActive())) return 0.0;
        if (insurance.getValidTill() != null && insurance.getValidTill().isBefore(LocalDate.now())) return 0.0;
        if (insurance.getCoverageAmount() == null) return 0.0;
        return Math.min(insurance.getCoverageAmount(), billAmount);
    }
}
