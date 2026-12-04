package com.fabio.orderservice.models.entities;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.util.UUID;

@Entity
@Table(name = "order_items")
@Getter
@Setter
public class OrderItemEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Column(nullable = false)
    private UUID productId;

    private String productName;

    @Column(nullable = false, columnDefinition = "numeric(3) check (quantity > 0)")
    private Integer quantity;

    @Column(nullable = false, columnDefinition = "numeric(38,2) check (unit_price > 0)")
    private BigDecimal unitPrice;

    @Column(nullable = false, columnDefinition = "numeric(38,2) check (sub_total > 0)")
    private BigDecimal subTotal;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "order_entity_id", nullable = false)
    private OrderEntity orderEntity;
}
