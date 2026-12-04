package com.fabio.orderservice.models.entities;

import com.fabio.orderservice.models.OrderStatus;
import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.List;
import java.util.UUID;

@Entity
@Table(name = "orders")
@Getter
@Setter
public class OrderEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Column(nullable = false)
    private UUID customerId;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private OrderStatus orderStatus;

    @Column(nullable = false)
    private String currency;

    @Column(nullable = false, columnDefinition = "numeric(38,2) check (total_amount > 0)")
    private BigDecimal totalAmount;

    @Column(nullable = false)
    private Instant createdAt;

    @OneToMany(mappedBy = "orderEntity", orphanRemoval = true, cascade = CascadeType.ALL)
    @Column(nullable = false)
    private List<OrderItemEntity> orderItems;

    public void setOrderItems(List<OrderItemEntity> items) {
        this.orderItems = items;

        if (items != null) {
            items.forEach(item -> item.setOrderEntity(this));
        }
    }
}
