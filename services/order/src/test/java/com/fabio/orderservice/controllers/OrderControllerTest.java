package com.fabio.orderservice.controllers;

import com.fabio.orderservice.models.OrderStatus;
import com.fabio.orderservice.models.dtos.OrderItemRequest;
import com.fabio.orderservice.models.dtos.OrderRequest;
import com.fabio.orderservice.models.dtos.OrderResponse;
import com.fabio.orderservice.services.OrderService;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.mock.web.MockHttpServletRequest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;
import tools.jackson.databind.ObjectMapper;

import java.math.BigDecimal;
import java.util.List;
import java.util.UUID;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verifyNoInteractions;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(OrderController.class)
class OrderControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @MockitoBean
    private OrderService orderService;

    private final UUID ORDER_ID = UUID.randomUUID();
    private final UUID CUSTOMER_ID = UUID.randomUUID();
    private final UUID ORDER_ITEM_1_ID = UUID.randomUUID();
    private final UUID ORDER_ITEM_2_ID = UUID.randomUUID();

    @BeforeEach
    void setUp() {
        MockHttpServletRequest request = new MockHttpServletRequest("POST", "/api/order");
        RequestContextHolder.setRequestAttributes(new ServletRequestAttributes(request));
    }

    @AfterEach
    void tearDown() {
        RequestContextHolder.resetRequestAttributes();
    }

    @Test
    @DisplayName("When create order passing valid request should return a valid response")
    void whenCreateOrderPassingValidRequestShouldReturnValidResponse() throws Exception {
        OrderItemRequest orderItem1Request = new OrderItemRequest(ORDER_ITEM_1_ID, "pen",2, BigDecimal.valueOf(1.9));
        OrderItemRequest orderItem2Request = new OrderItemRequest(ORDER_ITEM_2_ID, "ruller",4, BigDecimal.valueOf(5.44));
        OrderRequest orderRequest = new OrderRequest(CUSTOMER_ID, "USD", List.of(orderItem1Request, orderItem2Request));
        OrderResponse orderResponse = new OrderResponse(ORDER_ID, OrderStatus.PENDING);

        when(orderService.createOrder(any())).thenReturn(orderResponse);

        mockMvc.perform(post("/api/orders") // Check if your path is /api/orders or /api/order
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(orderRequest)))
                .andExpect(status().isCreated())
                .andExpect(content().json(objectMapper.writeValueAsString(orderResponse)));
    }

    @Test
    @DisplayName("When orderRequest has no customerId throws MethodArgumentNotValidException")
    void whenOrderRequestHasNoCustomerIdThrowsMethodArgumentNotValidException() throws Exception {
        OrderItemRequest orderItem1Request = new OrderItemRequest(ORDER_ITEM_1_ID, "pen",2, BigDecimal.valueOf(1.9));
        OrderItemRequest orderItem2Request = new OrderItemRequest(ORDER_ITEM_2_ID, "ruler",4, BigDecimal.valueOf(5.44));
        OrderRequest orderRequest = new OrderRequest(null, "USD", List.of(orderItem1Request, orderItem2Request));

        mockMvc.perform(post("/api/orders")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(orderRequest)))
                .andExpect(status().isBadRequest())
                .andExpect(result -> assertThat(result.getResolvedException())
                        .isInstanceOf(MethodArgumentNotValidException.class));

        verifyNoInteractions(orderService);
    }
}