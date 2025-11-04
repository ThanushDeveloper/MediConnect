package com.example.conncet_my_doctor.repository;

import com.example.conncet_my_doctor.model.Prescription;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.time.LocalDate;
import java.util.List;

public interface PrescriptionRepository extends JpaRepository<Prescription, Long> {

    List<Prescription> findByAppointmentId(Long appointmentId);
    List<Prescription> findByPatientId(Long patientId);
    List<Prescription> findByDoctorId(Long doctorId);
    List<Prescription> findByHospitalId(Long hospitalId);
    List<Prescription> findByDiagnosisContainingIgnoreCase(String diagnosis);
    List<Prescription> findByCreatedAtBetween(LocalDate start, LocalDate end);

    @Query(value = "SELECT * FROM prescription WHERE next_visit_date > CURRENT_DATE", nativeQuery = true)
    List<Prescription> findUpcomingVisits();

    @Query(value = "SELECT * FROM prescription WHERE created_at >= CURDATE() - INTERVAL 7 DAY", nativeQuery = true)
    List<Prescription> findWeekPrescriptions();

    @Query(value = "SELECT * FROM prescription WHERE MONTH(created_at) = MONTH(CURDATE())", nativeQuery = true)
    List<Prescription> findMonthPrescriptions();

    @Query(value = "SELECT COUNT(*) FROM prescription", nativeQuery = true)
    Long countAll();

    @Query(value = "SELECT COUNT(*) FROM prescription WHERE doctor_id = :doctorId", nativeQuery = true)
    Long countByDoctor(Long doctorId);

    @Query(value = "SELECT COUNT(*) FROM prescription WHERE patient_id = :patientId", nativeQuery = true)
    Long countByPatient(Long patientId);
}
