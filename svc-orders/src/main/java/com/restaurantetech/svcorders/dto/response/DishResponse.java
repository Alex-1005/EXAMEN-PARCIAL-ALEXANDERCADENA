package com.restaurantetech.svcorders.dto.response;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class DishResponse {

    private Long id;
    private String name;
    private String description;
    private String category;
    private BigDecimal price;
    private Boolean available;
}
