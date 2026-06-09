
package com.CounterX.dto;

import com.CounterX.entity.OrderType;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public class BillDTO {

    @NotNull(message = "Order Id is required")
    private Long orderId;

    // Daily Order Number (Token Number)
    @NotNull(message = "Daily Order Number is required")
    private Integer dailyOrderNumber;

    // DINE_IN / TAKE_AWAY
    @NotNull(message = "Order Type is required")
    private OrderType orderType;

    @NotNull(message = "Total Amount is required")
    @Positive(message = "Total Amount must be greater than 0")
    private Double totalAmount;

    public BillDTO() {
    }

    public Long getOrderId() {
        return orderId;
    }

    public void setOrderId(Long orderId) {
        this.orderId = orderId;
    }

    public Integer getDailyOrderNumber() {
        return dailyOrderNumber;
    }

    public void setDailyOrderNumber(Integer dailyOrderNumber) {
        this.dailyOrderNumber = dailyOrderNumber;
    }

    public OrderType getOrderType() {
        return orderType;
    }

    public void setOrderType(OrderType orderType) {
        this.orderType = orderType;
    }

    public Double getTotalAmount() {
        return totalAmount;
    }

    public void setTotalAmount(Double totalAmount) {
        this.totalAmount = totalAmount;
    }
}
