package com.fabio.orderservice.models.dtos;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.List;
import java.util.UUID;

public record OrderCreatedEvent(
        UUID orderId,
        UUID customerId,
        String currency,
        BigDecimal totalAmount,
        Instant createdAt,
        List<OrderItemEvent> orderItems
) {}