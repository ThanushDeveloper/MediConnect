package com.example.conncet_my_doctor.controller;

import com.example.conncet_my_doctor.model.Payment;
import com.example.conncet_my_doctor.service.PaymentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/payments")
@CrossOrigin("*")
public class PaymentController {

    @Autowired
    private PaymentService paymentService;

    @PostMapping("/create/{appointmentId}/{doctorId}/{patientId}/{hospitalId}")
    public ResponseEntity<Payment> createPayment(@RequestBody Payment payment,
                                                 @PathVariable Long appointmentId,
                                                 @PathVariable Long doctorId,
                                                 @PathVariable Long patientId,
                                                 @PathVariable Long hospitalId) {
        Payment saved = paymentService.createPayment(payment, appointmentId, doctorId, patientId, hospitalId);
        return new ResponseEntity<>(saved, HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<Payment>> getAllPayments() {
        return ResponseEntity.ok(paymentService.getAllPayments());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Payment> getPaymentById(@PathVariable Long id) {
        return ResponseEntity.ok(paymentService.getPaymentById(id));
    }

    @GetMapping("/doctor/{doctorId}")
    public ResponseEntity<List<Payment>> getPaymentsByDoctor(@PathVariable Long doctorId) {
        return ResponseEntity.ok(paymentService.getPaymentsByDoctor(doctorId));
    }

    @GetMapping("/patient/{patientId}")
    public ResponseEntity<List<Payment>> getPaymentsByPatient(@PathVariable Long patientId) {
        return ResponseEntity.ok(paymentService.getPaymentsByPatient(patientId));
    }

    @GetMapping("/hospital/{hospitalId}")
    public ResponseEntity<List<Payment>> getPaymentsByHospital(@PathVariable Long hospitalId) {
        return ResponseEntity.ok(paymentService.getPaymentsByHospital(hospitalId));
    }

    @GetMapping("/date/{date}")
    public ResponseEntity<List<Payment>> getPaymentsByDate(@PathVariable String date) {
        return ResponseEntity.ok(paymentService.getPaymentsByDate(date));
    }

    @GetMapping("/today")
    public ResponseEntity<List<Payment>> getAllPaymentsForToday() {
        return ResponseEntity.ok(paymentService.getAllPaymentsForToday());
    }
}
