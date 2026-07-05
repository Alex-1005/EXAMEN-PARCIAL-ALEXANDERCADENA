package com.restaurantetech.svcorders.service.impl;

import com.restaurantetech.svcorders.client.MenuClient;
import com.restaurantetech.svcorders.dto.request.OrderRequest;
import com.restaurantetech.svcorders.dto.response.DishResponse;
import com.restaurantetech.svcorders.dto.response.OrderResponse;
import com.restaurantetech.svcorders.entity.Order;
import com.restaurantetech.svcorders.entity.OrderStatus;
import com.restaurantetech.svcorders.exception.DishNotAvailableException;
import com.restaurantetech.svcorders.exception.ResourceNotFoundException;
import com.restaurantetech.svcorders.mapper.OrderMapper;
import com.restaurantetech.svcorders.repository.OrderRepository;
import com.restaurantetech.svcorders.service.OrderService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;

@Service
@RequiredArgsConstructor
public class OrderServiceImpl implements OrderService {

    private final OrderRepository orderRepository;
    private final OrderMapper orderMapper;
    private final MenuClient menuClient;

    @Override
    @Transactional
    public OrderResponse create(OrderRequest request) {
        DishResponse dish = menuClient.getDishById(request.getDishId());

        if (Boolean.FALSE.equals(dish.getAvailable())) {
            throw new DishNotAvailableException("El plato no esta disponible.");
        }

        BigDecimal total = dish.getPrice().multiply(BigDecimal.valueOf(request.getQuantity()));

        Order order = Order.builder()
                .customerName(request.getCustomerName())
                .dishId(request.getDishId())
                .quantity(request.getQuantity())
                .total(total)
                .status(OrderStatus.PENDING)
                .build();

        Order saved = orderRepository.save(order);
        return orderMapper.toResponse(saved);
    }

    @Override
    @Transactional(readOnly = true)
    public List<OrderResponse> findAll() {
        return orderRepository.findAll()
                .stream()
                .map(orderMapper::toResponse)
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public OrderResponse findById(Long id) {
        Order order = orderRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("El pedido con id " + id + " no existe."));
        return orderMapper.toResponse(order);
    }

    @Override
    @Transactional
    public void delete(Long id) {
        Order order = orderRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("El pedido con id " + id + " no existe."));
        orderRepository.delete(order);
    }
}
