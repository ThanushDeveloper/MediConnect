package com.example.conncet_my_doctor.repository;

import com.example.conncet_my_doctor.model.Payment;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import java.time.LocalDate;
import java.util.List;

public interface PaymentRepository extends JpaRepository<Payment, Long> {

    // ✅ Corrected field paths based on your entity IDs
    List<Payment> findByPatient_PatientId(Integer patientId);
    List<Payment> findByDoctor_Id(Long doctorId);
    List<Payment> findByHospital_HospitalId(Integer hospitalId);

    List<Payment> findByPaymentDate(LocalDate date);

    @Query("SELECT p FROM Payment p WHERE p.paymentDate BETWEEN :start AND :end")
    List<Payment> findPaymentsBetween(@Param("start") LocalDate start, @Param("end") LocalDate end);

    @Query("SELECT SUM(p.amount) FROM Payment p WHERE p.patient.patientId = :patientId")
    Double totalAmountByPatient(@Param("patientId") Integer patientId);
}
