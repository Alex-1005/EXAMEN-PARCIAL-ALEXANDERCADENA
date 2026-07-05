package com.restaurantetech.svcorders.repository;

import com.restaurantetech.svcorders.entity.Order;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OrderRepository extends JpaRepository<Order, Long> {
}
