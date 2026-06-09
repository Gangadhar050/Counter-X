package com.CounterX.service;

import com.CounterX.dto.PaymentDTO;
import com.CounterX.entity.Payment;

import java.util.List;

public interface PaymentService {

    Payment processPayment(PaymentDTO dto);

    Payment getPayment(Long paymentId);

    List<Payment> getAllPayments();

    List<Payment> getPaymentsByBill(Long billId);

    Payment getPaymentByTransactionId(String transactionId);

    // Generate QR Image
    byte[] generateQr(Long billId);

}