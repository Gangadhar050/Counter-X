package com.CounterX.dto;


import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class PaymentDTO {

    private Long billId;

    private Double amount;

    private String paymentMethod;
}