package com.example.conncet_my_doctor.service.impl;

import com.example.conncet_my_doctor.model.*;
import com.example.conncet_my_doctor.repository.*;
import com.example.conncet_my_doctor.service.PaymentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.time.LocalDate;
import java.util.List;

@Service
public class PaymentServiceImpl implements PaymentService {

    @Autowired
    private PaymentRepository paymentRepository;

    @Autowired
    private AppointmentRepository appointmentRepository;

    @Autowired
    private DoctorRepository doctorRepository;

    @Autowired
    private PatientRepository patientRepository;

    @Autowired
    private HospitalRepository hospitalRepository;

    @Override
    public Payment createPayment(Payment payment, Long appointmentId, Long doctorId, Long patientId, Long hospitalId) {
        Appointment appointment = appointmentRepository.findById(appointmentId).orElseThrow();
        Doctor doctor = doctorRepository.findById(doctorId).orElseThrow();
        Patient patient = patientRepository.findById(patientId.intValue()).orElseThrow();  // Integer
        Hospital hospital = hospitalRepository.findById(hospitalId.intValue()).orElseThrow();  // Integer

        payment.setAppointment(appointment);
        payment.setDoctor(doctor);
        payment.setPatient(patient);
        payment.setHospital(hospital);
        payment.setPaymentDate(LocalDate.now());

        return paymentRepository.save(payment);
    }


    @Override
    public List<Payment> getAllPayments() {
        return paymentRepository.findAll();
    }

    @Override
    public Payment getPaymentById(Long id) {
        return paymentRepository.findById(id).orElseThrow();
    }

    @Override
    public List<Payment> getPaymentsByDoctor(Long doctorId) {
        return paymentRepository.findByDoctor_DoctorId(doctorId);
    }

    @Override
    public List<Payment> getPaymentsByPatient(Long patientId) {
        return paymentRepository.findByPatient_PatientId(patientId);
    }

    @Override
    public List<Payment> getPaymentsByHospital(Long hospitalId) {
        return paymentRepository.findByHospital_HospitalId(hospitalId);
    }

    @Override
    public List<Payment> getPaymentsByDate(String date) {
        LocalDate parsedDate = LocalDate.parse(date);
        return paymentRepository.findByPaymentDate(parsedDate);
    }

    @Override
    public List<Payment> getAllPaymentsForToday() {
        LocalDate today = LocalDate.now();
        return paymentRepository.findByPaymentDate(today);
    }
}
