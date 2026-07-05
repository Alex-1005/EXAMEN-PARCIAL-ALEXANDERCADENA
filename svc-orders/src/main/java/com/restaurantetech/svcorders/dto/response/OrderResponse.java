package com.restaurantetech.svcorders.dto.response;

import com.restaurantetech.svcorders.entity.OrderStatus;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class OrderResponse {

    private Long id;
    private String customerName;
    private Long dishId;
    private Integer quantity;
    private BigDecimal total;
    private OrderStatus status;
    private LocalDateTime createdAt;
}
