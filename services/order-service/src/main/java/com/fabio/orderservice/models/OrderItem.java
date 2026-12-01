package com.fabio.orderservice.models;

import com.fabio.orderservice.models.entities.OrderEntity;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.util.UUID;

@Getter
@Setter
public class OrderItem {
    private UUID id;

    private UUID productId;

    private String productName;

    private Integer quantity;

    private BigDecimal unityPrice;

    private OrderEntity orderEntity;

    public BigDecimal getSubTotal(){
        return unityPrice.multiply(BigDecimal.valueOf(quantity));
    }
}
