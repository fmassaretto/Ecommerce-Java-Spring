package com.fabio.orderservice.models.dtos;

import java.math.BigDecimal;
import java.util.UUID;

public record OrderItemRequest(
        UUID productId,
        String productName,
        Integer quantity,
        BigDecimal unityPrice) {

    public BigDecimal getSubTotal() {
        return unityPrice.multiply(BigDecimal.valueOf(quantity));
    }
}
