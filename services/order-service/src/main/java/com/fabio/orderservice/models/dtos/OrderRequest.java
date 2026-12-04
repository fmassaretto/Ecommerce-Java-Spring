package com.fabio.orderservice.models.dtos;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.util.List;
import java.util.UUID;

public record OrderRequest(
    @NotNull UUID customerId,
    @NotBlank String currency,
    @NotNull List<OrderItemRequest> orderItems) {
}
