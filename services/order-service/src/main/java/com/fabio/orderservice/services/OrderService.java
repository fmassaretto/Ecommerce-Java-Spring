package com.fabio.orderservice.services;

import com.fabio.orderservice.Repositories.OrderOutboxEventRepository;
import com.fabio.orderservice.Repositories.OrderRepository;
import com.fabio.orderservice.models.Order;
import com.fabio.orderservice.models.OrderEvent;
import com.fabio.orderservice.models.OrderStatus;
import com.fabio.orderservice.models.dtos.OrderCreatedEvent;
import com.fabio.orderservice.models.dtos.OrderItemEvent;
import com.fabio.orderservice.models.dtos.OrderRequest;
import com.fabio.orderservice.models.dtos.OrderResponse;
import com.fabio.orderservice.models.entities.OrderEntity;
import com.fabio.orderservice.models.entities.OrderOutboxEventEntity;
import com.fabio.orderservice.models.mappers.OrderMapper;
import com.google.gson.Gson;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Instant;

@Service
public class OrderService {

    @Autowired
    private OrderMapper mapper;

    @Autowired
    private OrderRepository orderRepository;

    @Autowired
    private OrderOutboxEventRepository  orderOutboxEventRepository;

    @Transactional
    public OrderResponse createOrder(OrderRequest orderRequest) {
        Order order = mapper.OrderRequestToOrder(orderRequest);
        order.setOrderStatus(OrderStatus.PENDING);
        order.setCreatedAt(Instant.now());
        order.setTotalAmount(order.calculateTotalAmount());

        OrderEntity orderEntity = mapper.OrderToOrderEntity(order);

        orderEntity = orderRepository.save(orderEntity);

        OrderCreatedEvent orderCreatedEvent = new OrderCreatedEvent(
                orderEntity.getId(),
                orderEntity.getCustomerId(),
                orderEntity.getCurrency(),
                orderEntity.getTotalAmount(),
                orderEntity.getCreatedAt(),
                orderEntity.getOrderItems().stream()
                        .map(item -> new OrderItemEvent(
                                item.getProductId(),
                                item.getQuantity(),
                                item.getUnitPrice(),
                                item.getSubTotal()
                        ))
                        .toList()
        );

        OrderOutboxEventEntity outboxEvent = new OrderOutboxEventEntity();

        outboxEvent.setOrderId(orderEntity.getId());
        outboxEvent.setCreated_at(Instant.now());
        outboxEvent.setPublished(false);
        outboxEvent.setOrderEvent(OrderEvent.ORDER_CREATED);
        outboxEvent.setPayload(
                new Gson().toJson(orderCreatedEvent)
        );

        orderOutboxEventRepository.save(outboxEvent);

        return new OrderResponse(orderEntity.getId(), order.getOrderStatus());
    }

}
