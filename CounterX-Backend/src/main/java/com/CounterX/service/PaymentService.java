package com.CounterX.service;


import com.CounterX.dto.PaymentDTO;
import com.CounterX.entity.Payment;

public interface PaymentService {

    Payment processPayment(PaymentDTO paymentDTO);
}