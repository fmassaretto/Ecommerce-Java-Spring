package com.fabio.orderservice.models.dtos;

import com.fasterxml.jackson.annotation.JsonSetter;

import java.math.BigDecimal;
import java.util.List;
import java.util.UUID;

public record OrderRequest(
    UUID customerId,
    String currency,
    List<OrderItemRequest> orderItems) {

    @JsonSetter("amount")
    public BigDecimal amount(){
        return orderItems.stream().map(OrderItemRequest::getSubTotal).reduce(BigDecimal.ZERO, BigDecimal::add);
    }
}
