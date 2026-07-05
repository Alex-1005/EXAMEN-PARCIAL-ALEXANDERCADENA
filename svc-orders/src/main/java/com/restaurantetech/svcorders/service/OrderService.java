package com.restaurantetech.svcorders.service;

import com.restaurantetech.svcorders.dto.request.OrderRequest;
import com.restaurantetech.svcorders.dto.response.OrderResponse;

import java.util.List;

public interface OrderService {

    OrderResponse create(OrderRequest request);

    List<OrderResponse> findAll();

    OrderResponse findById(Long id);

    void delete(Long id);
}
