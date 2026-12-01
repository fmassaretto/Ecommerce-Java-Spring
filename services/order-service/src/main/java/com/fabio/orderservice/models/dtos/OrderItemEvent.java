package com.fabio.orderservice.models.dtos;

import java.math.BigDecimal;
import java.util.UUID;

public record OrderItemEvent(
        UUID productId,
        Integer quantity,
        BigDecimal unitPrice,
        BigDecimal subtotal
) {}