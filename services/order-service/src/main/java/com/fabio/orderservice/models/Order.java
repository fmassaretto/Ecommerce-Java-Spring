package com.fabio.orderservice.models;

import com.fasterxml.jackson.annotation.JsonSetter;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.List;
import java.util.UUID;

@Getter
@Setter
public class Order {
    private UUID id;

    private UUID customerId;

    private OrderStatus orderStatus;

    private String currency;

    private BigDecimal amount;

    private Instant created_at;

    private List<OrderItem> orderItems;

    @JsonSetter("amount")
    public void totalAmount(){
        if (orderItems == null) return;

        orderItems.stream().filter(item -> item.getQuantity() != null || item.getUnityPrice() != null).findAny().orElseThrow();

        this.amount = orderItems.stream().map(OrderItem::getSubTotal).reduce(BigDecimal.ZERO, BigDecimal::add);
    }
}
