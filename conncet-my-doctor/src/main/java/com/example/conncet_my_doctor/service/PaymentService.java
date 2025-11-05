package com.example.conncet_my_doctor.service;

import com.example.conncet_my_doctor.model.Payment;
import java.util.List;

public interface PaymentService {
    Payment createPayment(Payment payment, Long appointmentId, Long doctorId, Long patientId, Long hospitalId);
    List<Payment> getAllPayments();
    Payment getPaymentById(Long id);
    List<Payment> getPaymentsByDoctor(Long doctorId);
    List<Payment> getPaymentsByPatient(Long patientId);
    List<Payment> getPaymentsByHospital(Long hospitalId);
    List<Payment> getPaymentsByDate(String date);
    List<Payment> getAllPaymentsForToday();
}
