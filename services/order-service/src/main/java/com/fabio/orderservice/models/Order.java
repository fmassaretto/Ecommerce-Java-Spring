package com.fabio.orderservice.models;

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

    private BigDecimal totalAmount;

    private Instant createdAt;

    private List<OrderItem> orderItems;

    public BigDecimal calculateTotalAmount(){
        if (orderItems == null) throw new IllegalStateException("orderItems is null");

        orderItems.forEach(orderItem -> orderItem.setSubTotal(orderItem.calculateSubTotal()));

        return orderItems.stream().map(OrderItem::getSubTotal).reduce(BigDecimal.ZERO, BigDecimal::add);
    }
}
