package com.example.conncet_my_doctor.repository;

import com.example.conncet_my_doctor.model.Appointment;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import java.time.LocalDate;
import java.util.List;

@Repository
public interface AppointmentRepository extends JpaRepository<Appointment, Long> {

    // 🔹 Basic Filters
    List<Appointment> findByDoctorId(Long doctorId);
    List<Appointment> findByPatientId(Long patientId);
    List<Appointment> findByHospitalId(Long hospitalId);
    List<Appointment> findByStatus(String status);
    List<Appointment> findByAppointmentDate(LocalDate appointmentDate);

    // 🔹 Upcoming Appointments (from today onwards)
    @Query(value = "SELECT * FROM appointment a WHERE a.appointment_date >= CURRENT_DATE", nativeQuery = true)
    List<Appointment> findUpcomingAppointments();

    // 🔹 Total Appointments Count
    @Query(value = "SELECT COUNT(*) FROM appointment", nativeQuery = true)
    Long countAllAppointments();

    // 🔹 Count appointments grouped by status
    @Query(value = "SELECT status, COUNT(*) FROM appointment GROUP BY status", nativeQuery = true)
    List<Object[]> countByStatus();

    // 🔹 Count appointments for a specific doctor
    @Query(value = "SELECT COUNT(*) FROM appointment WHERE doctor_id = :doctorId", nativeQuery = true)
    Long countByDoctor(Long doctorId);

    // 🔹 Today’s Appointments
    @Query(value = "SELECT * FROM appointment a WHERE a.appointment_date = CURRENT_DATE", nativeQuery = true)
    List<Appointment> findTodayAppointments();

    // 🔹 This Week’s Appointments (next 7 days)
    @Query(value = "SELECT * FROM appointment a WHERE a.appointment_date BETWEEN CURRENT_DATE AND DATE_ADD(CURRENT_DATE, INTERVAL 7 DAY)", nativeQuery = true)
    List<Appointment> findWeekAppointments();
}
