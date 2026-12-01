package com.fabio.orderservice.models.dtos;

import java.math.BigDecimal;
import java.util.UUID;

public record OrderItemRequest(
        UUID productId,
        String productName,
        Integer quantity,
        BigDecimal unitPrice) {
}
