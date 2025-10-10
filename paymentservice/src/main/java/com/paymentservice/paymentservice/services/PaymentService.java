/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.paymentservice.paymentservice.services;

import com.paymentservice.paymentservice.VO.Order;
import com.paymentservice.paymentservice.VO.ResponseTemplateVO;
import com.paymentservice.paymentservice.models.Payment;
import com.paymentservice.paymentservice.repositories.PaymentRepository;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

/**
 *
 * @author Ahmed
 */
@Service
public class PaymentService {

    @Autowired
    private PaymentRepository PaymentRepository;

    @Autowired
    private RestTemplate restTemplate;

    public List<Payment> getAllPayments() {
        return this.PaymentRepository.findAll();
    }

    public Payment getPaymentById(Long id) {
        return this.PaymentRepository.findById(id).get();
    }

    public Payment addPayment(Payment Payment) {
        return this.PaymentRepository.save(Payment);
    }

    public ResponseTemplateVO getPaymentWithOrderByPaymentId(Long paymentId) {
        Payment payment = this.getPaymentById(paymentId);
        Order order = this.restTemplate.getForObject("http://localhost:9003/orders/id/" + payment.getOrder_id(), Order.class);
        ResponseTemplateVO vo = new ResponseTemplateVO();
        vo.setPayment(payment);
        vo.setOrder(order);
        return vo;
    }

}
