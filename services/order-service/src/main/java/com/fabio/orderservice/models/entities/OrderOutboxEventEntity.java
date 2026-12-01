package com.fabio.orderservice.models.entities;

import com.fabio.orderservice.models.OrderEvent;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

import java.time.Instant;
import java.util.UUID;

@Entity
@Table(name = "order_events")
@Getter
@Setter
public class OrderOutboxEventEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Enumerated(EnumType.STRING)
    private OrderEvent orderEvent;

    private UUID orderId;

    @Column(columnDefinition = "TEXT")
    private String payload;

    private Instant created_at;

    private Instant published_at;

    private boolean published = false;
}
