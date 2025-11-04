package com.example.conncet_my_doctor.service;

import com.example.conncet_my_doctor.model.Appointment;
import com.example.conncet_my_doctor.repository.AppointmentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Service
public class AppointmentService {

    @Autowired
    private AppointmentRepository appointmentRepository;

    public Appointment create(Appointment appointment) {
        return appointmentRepository.save(appointment);
    }

    public List<Appointment> getAll() {
        return appointmentRepository.findAll();
    }

    public Optional<Appointment> getById(Long id) {
        return appointmentRepository.findById(id);
    }

    public Appointment update(Long id, Appointment updated) {
        return appointmentRepository.findById(id).map(app -> {
            app.setPatientId(updated.getPatientId());
            app.setDoctorId(updated.getDoctorId());
            app.setHospitalId(updated.getHospitalId());
            app.setAppointmentDate(updated.getAppointmentDate());
            app.setAppointmentTime(updated.getAppointmentTime());
            app.setSymptoms(updated.getSymptoms());
            app.setStatus(updated.getStatus());
            return appointmentRepository.save(app);
        }).orElse(null);
    }

    public void delete(Long id) {
        appointmentRepository.deleteById(id);
    }

    public Appointment updateStatus(Long id, String status) {
        return appointmentRepository.findById(id).map(app -> {
            app.setStatus(status);
            return appointmentRepository.save(app);
        }).orElse(null);
    }

    public List<Appointment> getByDoctor(Long doctorId) {
        return appointmentRepository.findByDoctorId(doctorId);
    }

    public List<Appointment> getByPatient(Long patientId) {
        return appointmentRepository.findByPatientId(patientId);
    }

    public List<Appointment> getByHospital(Long hospitalId) {
        return appointmentRepository.findByHospitalId(hospitalId);
    }

    public List<Appointment> getByStatus(String status) {
        return appointmentRepository.findByStatus(status);
    }

    public List<Appointment> getByDate(LocalDate date) {
        return appointmentRepository.findByAppointmentDate(date);
    }

    public List<Appointment> getUpcoming() {
        return appointmentRepository.findUpcomingAppointments();
    }

    public Long getTotalCount() {
        return appointmentRepository.countAllAppointments();
    }

    public List<Object[]> getCountByStatus() {
        return appointmentRepository.countByStatus();
    }

    public Long getCountByDoctor(Long doctorId) {
        return appointmentRepository.countByDoctor(doctorId);
    }

    public List<Appointment> getTodayAppointments() {
        return appointmentRepository.findTodayAppointments();
    }

    public List<Appointment> getWeekAppointments() {
        return appointmentRepository.findWeekAppointments();
    }
}
