package com.example.conncet_my_doctor.repository;

import com.example.conncet_my_doctor.model.Insurance;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface InsuranceRepository extends JpaRepository<Insurance, Long> {
    Optional<Insurance> findByPolicyNo(String policyNo);
    Optional<Insurance> findByPatientId(Long patientId);
    Optional<Insurance> findByAadhaarNo(String aadhaarNo);
}
