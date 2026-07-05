package com.restaurantetech.svcmenu.repository;

import com.restaurantetech.svcmenu.entity.Dish;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DishRepository extends JpaRepository<Dish, Long> {
}
