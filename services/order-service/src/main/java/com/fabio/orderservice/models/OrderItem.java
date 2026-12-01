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

    private BigDecimal unitPrice;

    private BigDecimal subTotal;

    private OrderEntity orderEntity;

    public BigDecimal calculateSubTotal(){
        if (unitPrice == null) {
            throw new IllegalStateException("Unit price cannot be null");
        }

        if (quantity == null || quantity <= 0) {
            throw new IllegalStateException("Quantity must be greater than zero");
        }

        return unitPrice.multiply(BigDecimal.valueOf(quantity));
    }
}
