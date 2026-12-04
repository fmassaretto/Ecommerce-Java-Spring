package com.fabio.orderservice.models.dtos;

import com.fabio.orderservice.models.OrderStatus;

import java.util.UUID;

public record OrderResponse(UUID id, OrderStatus status ) {
}
