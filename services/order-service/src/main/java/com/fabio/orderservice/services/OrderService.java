package com.fabio.orderservice.services;

import com.fabio.orderservice.Repositories.OrderOutboxEventRepository;
import com.fabio.orderservice.Repositories.OrderRepository;
import com.fabio.orderservice.models.Order;
import com.fabio.orderservice.models.OrderEvent;
import com.fabio.orderservice.models.OrderStatus;
import com.fabio.orderservice.models.dtos.OrderRequest;
import com.fabio.orderservice.models.dtos.OrderResponse;
import com.fabio.orderservice.models.entities.OrderEntity;
import com.fabio.orderservice.models.entities.OrderOutboxEventEntity;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import tools.jackson.databind.ObjectMapper;

import java.time.Instant;
import java.util.UUID;

@Service
public class OrderService {

    private final ObjectMapper mapper = new ObjectMapper();

    @Autowired
    private OrderRepository orderRepository;

    @Autowired
    private OrderOutboxEventRepository  orderOutboxEventRepository;

    @Transactional
    public OrderResponse createOrder(OrderRequest orderRequest) {
        Order order = mapper.convertValue(orderRequest, Order.class);
        order.setOrderStatus(OrderStatus.PENDING);
        order.setCreated_at(Instant.now());

        OrderEntity orderEntity = mapper.convertValue(order, OrderEntity.class);

        orderRepository.save(orderEntity);

        OrderOutboxEventEntity orderOutboxEventEntity = new  OrderOutboxEventEntity();
        orderOutboxEventEntity.setOrderId(orderEntity.getId());
        orderOutboxEventEntity.setPayload(toJson(orderEntity));
        orderOutboxEventEntity.setCreated_at(Instant.now());
        orderOutboxEventEntity.setOrderEvent(OrderEvent.ORDER_CREATED);

        orderOutboxEventRepository.save(orderOutboxEventEntity);

        return new OrderResponse(UUID.randomUUID(), OrderStatus.PENDING);
    }

    private String toJson(OrderEntity orderEntity) {
        return mapper.writeValueAsString(orderEntity);
    }

}
