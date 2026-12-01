package com.fabio.orderservice.models.dtos;

import java.util.List;
import java.util.UUID;

public record OrderRequest(
    UUID customerId,
    String currency,
    List<OrderItemRequest> orderItems) {
}
