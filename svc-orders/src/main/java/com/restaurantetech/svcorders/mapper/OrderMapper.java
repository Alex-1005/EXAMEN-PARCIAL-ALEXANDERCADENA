package com.restaurantetech.svcorders.mapper;

import com.restaurantetech.svcorders.dto.response.OrderResponse;
import com.restaurantetech.svcorders.entity.Order;
import org.springframework.stereotype.Component;

@Component
public class OrderMapper {

    public OrderResponse toResponse(Order order) {
        return OrderResponse.builder()
                .id(order.getId())
                .customerName(order.getCustomerName())
                .dishId(order.getDishId())
                .quantity(order.getQuantity())
                .total(order.getTotal())
                .status(order.getStatus())
                .createdAt(order.getCreatedAt())
                .build();
    }
}
