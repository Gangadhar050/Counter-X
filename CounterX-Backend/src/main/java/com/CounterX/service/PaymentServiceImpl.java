package com.CounterX.service;


import com.CounterX.dto.PaymentDTO;
import com.CounterX.entity.Payment;
import com.CounterX.repository.PaymentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class PaymentServiceImpl
        implements PaymentService {

    @Autowired
    private PaymentRepository paymentRepository;

    @Override
    public Payment processPayment(
            PaymentDTO paymentDTO) {

        Payment payment = new Payment();

        payment.setBillId(
                paymentDTO.getBillId());

        payment.setAmount(
                paymentDTO.getAmount());

        payment.setPaymentMethod(
                paymentDTO.getPaymentMethod());

        // Simulating payment success
        payment.setStatus("SUCCESS");

        return paymentRepository.save(payment);
    }
}