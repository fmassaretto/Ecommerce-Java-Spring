package com.fabio.orderservice.models.entities;

import com.fabio.orderservice.models.OrderStatus;
import jakarta.persistence.*;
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

    private UUID costumerId;

    @Enumerated(EnumType.STRING)
    private OrderStatus orderStatus;

    private String currency;

    private BigDecimal amount;

    private Instant created_at;

    @OneToMany(mappedBy = "orderEntity", orphanRemoval = true, cascade = CascadeType.ALL)
    private List<OrderItemEntity> orderItemEntityEntities;

    public BigDecimal getAmount(){
        return orderItemEntityEntities.stream().map(OrderItemEntity::getSubTotal).reduce(BigDecimal.ZERO, BigDecimal::add);
    }

}
