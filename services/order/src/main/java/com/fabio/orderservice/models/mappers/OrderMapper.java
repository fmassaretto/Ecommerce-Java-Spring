package com.fabio.orderservice.models.mappers;

import com.fabio.orderservice.models.Order;
import com.fabio.orderservice.models.dtos.OrderRequest;
import com.fabio.orderservice.models.entities.OrderEntity;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface OrderMapper {

    Order OrderRequestToOrder(OrderRequest orderRequest);

    OrderEntity OrderToOrderEntity(Order order);
}
