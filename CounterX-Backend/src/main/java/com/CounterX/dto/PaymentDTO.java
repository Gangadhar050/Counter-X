
package com.CounterX.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public class PaymentDTO {

    // Bill ID
    @NotNull(message = "Bill Id is required")
    private Long billId;

    // Payment Method
    // GPAY / PHONEPE / PAYTM / UPI
    @NotBlank(message = "Payment Method is required")
    private String paymentMethod;

    public PaymentDTO() {
    }

    public Long getBillId() {
        return billId;
    }

    public void setBillId(Long billId) {
        this.billId = billId;
    }

    public String getPaymentMethod() {
        return paymentMethod;
    }

    public void setPaymentMethod(String paymentMethod) {
        this.paymentMethod = paymentMethod;
    }
}

