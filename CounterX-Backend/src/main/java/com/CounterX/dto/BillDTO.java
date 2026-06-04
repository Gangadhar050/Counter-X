package com.CounterX.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class BillDTO {

    @NotBlank
    private String foodName;

    @NotNull
    private Integer quantity;

    @NotNull
    private Double price;
}