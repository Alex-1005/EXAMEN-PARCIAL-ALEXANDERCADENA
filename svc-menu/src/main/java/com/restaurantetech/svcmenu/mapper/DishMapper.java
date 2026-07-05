package com.restaurantetech.svcmenu.mapper;

import com.restaurantetech.svcmenu.dto.request.DishRequest;
import com.restaurantetech.svcmenu.dto.response.DishResponse;
import com.restaurantetech.svcmenu.entity.Dish;
import org.springframework.stereotype.Component;

@Component
public class DishMapper {

    public Dish toEntity(DishRequest request) {
        return Dish.builder()
                .name(request.getName())
                .description(request.getDescription())
                .category(request.getCategory())
                .price(request.getPrice())
                .available(request.getAvailable())
                .build();
    }

    public void updateEntityFromRequest(DishRequest request, Dish dish) {
        dish.setName(request.getName());
        dish.setDescription(request.getDescription());
        dish.setCategory(request.getCategory());
        dish.setPrice(request.getPrice());
        dish.setAvailable(request.getAvailable());
    }

    public DishResponse toResponse(Dish dish) {
        return DishResponse.builder()
                .id(dish.getId())
                .name(dish.getName())
                .description(dish.getDescription())
                .category(dish.getCategory())
                .price(dish.getPrice())
                .available(dish.getAvailable())
                .build();
    }
}
