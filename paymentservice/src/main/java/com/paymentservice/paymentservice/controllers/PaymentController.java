package com.paymentservice.paymentservice.controllers;

import com.paymentservice.paymentservice.VO.ResponseTemplateVO;
import com.paymentservice.paymentservice.models.Payment;
import com.paymentservice.paymentservice.services.PaymentService;
import java.sql.Timestamp;
import java.time.LocalDateTime;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 *
 * @author Ahmed
 */
@RestController
@RequestMapping("/payments")
public class PaymentController {

    @Autowired
    private PaymentService PaymentService;

    @GetMapping("/")
    public ResponseEntity<List<Payment>> showAllItems() {
        List<Payment> payments = this.PaymentService.getAllPayments();
        return new ResponseEntity(payments, HttpStatus.OK);
    }

    @GetMapping("/id/{id}")
    public ResponseEntity<Payment> getPaymentById(@PathVariable Long id) {
        Payment retrievedPayment = this.PaymentService.getPaymentById(id);
        return new ResponseEntity<>(retrievedPayment, HttpStatus.OK);
    }
    @GetMapping("/{id}")
    public ResponseEntity<ResponseTemplateVO> getPaymentWithOrderByPaymentId(@PathVariable("id") Long paymentId) {
        ResponseTemplateVO vo = this.PaymentService.getPaymentWithOrderByPaymentId(paymentId);
        return new ResponseEntity<>(vo, HttpStatus.OK);
    }

    @PostMapping("/add")
    public ResponseEntity<Payment> addItem(@RequestBody Payment payment) {
        Timestamp created_at = Timestamp.valueOf(LocalDateTime.now());
        payment.setCreated_at(created_at);
        Payment newPayment = this.PaymentService.addPayment(payment);
        return new ResponseEntity<>(newPayment, HttpStatus.CREATED);
    }
}
