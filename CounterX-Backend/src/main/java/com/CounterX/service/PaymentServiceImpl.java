package com.CounterX.service;

import com.CounterX.dto.PaymentDTO;
import com.CounterX.entity.Bill;
import com.CounterX.entity.Payment;
import com.CounterX.entity.PaymentStatus;
import com.CounterX.exception.ResourceNotFoundException;
import com.CounterX.repository.BillRepository;
import com.CounterX.repository.PaymentRepository;
import com.CounterX.util.QRCodeGenerator;
import com.google.zxing.BarcodeFormat;
import com.google.zxing.MultiFormatWriter;
import com.google.zxing.client.j2se.MatrixToImageWriter;
import com.google.zxing.common.BitMatrix;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.io.ByteArrayOutputStream;
import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Service
public class PaymentServiceImpl implements PaymentService {

    @Autowired
    private PaymentRepository paymentRepository;

    @Autowired
    private BillRepository billRepository;

    @Override
    public Payment processPayment(PaymentDTO dto) {

        Bill bill = billRepository.findById(dto.getBillId())
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Bill Not Found"));

        paymentRepository.findFirstByBillId(dto.getBillId())
                .ifPresent(payment -> {
                    throw new RuntimeException(
                            "Payment Already Completed");
                });

        Payment payment = new Payment();

        payment.setBillId(dto.getBillId());

        // Amount comes from Bill
        payment.setAmount(bill.getTotalAmount());

        payment.setPaymentMethod(dto.getPaymentMethod());

        payment.setTransactionId(
                "TXN-" +
                        UUID.randomUUID()
                                .toString()
                                .substring(0, 8)
        );

        payment.setPaymentStatus(
                PaymentStatus.SUCCESS);

        payment.setPaymentTime(
                LocalDateTime.now());

        return paymentRepository.save(payment);
    }

    @Override
    public Payment getPayment(Long paymentId) {

        return paymentRepository.findById(paymentId)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Payment Not Found"));
    }

    @Override
    public List<Payment> getAllPayments() {

        return paymentRepository.findAll();
    }

    @Override
    public List<Payment> getPaymentsByBill(Long billId) {

        return paymentRepository.findByBillId(billId);
    }

    @Override
    public Payment getPaymentByTransactionId(
            String transactionId) {

        return paymentRepository.findByTransactionId(
                        transactionId)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Transaction Not Found"));
    }

    @Override
    public byte[] generateQr(Long billId) {

        Bill bill = billRepository.findById(billId)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Bill Not Found"));

        // Generate UPI URL
        String upiUrl =
                QRCodeGenerator.generateUPIQRCode(
                        "counterx@paytm",      // Change to your UPI ID
                        "CounterX",
                        bill.getTotalAmount()
                );

        try {

            BitMatrix bitMatrix =
                    new MultiFormatWriter().encode(
                            upiUrl,
                            BarcodeFormat.QR_CODE,
                            300,
                            300
                    );

            ByteArrayOutputStream outputStream =
                    new ByteArrayOutputStream();

            MatrixToImageWriter.writeToStream(
                    bitMatrix,
                    "PNG",
                    outputStream
            );

            return outputStream.toByteArray();

        } catch (Exception e) {

            throw new RuntimeException(
                    "QR Code Generation Failed");
        }
    }
}