package com.restaurantetech.svcmenu.service.impl;

import com.restaurantetech.svcmenu.dto.request.DishRequest;
import com.restaurantetech.svcmenu.dto.response.DishResponse;
import com.restaurantetech.svcmenu.entity.Dish;
import com.restaurantetech.svcmenu.exception.ResourceNotFoundException;
import com.restaurantetech.svcmenu.mapper.DishMapper;
import com.restaurantetech.svcmenu.repository.DishRepository;
import com.restaurantetech.svcmenu.service.DishService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class DishServiceImpl implements DishService {

    private final DishRepository dishRepository;
    private final DishMapper dishMapper;

    @Override
    @Transactional
    public DishResponse create(DishRequest request) {
        Dish dish = dishMapper.toEntity(request);
        Dish saved = dishRepository.save(dish);
        return dishMapper.toResponse(saved);
    }

    @Override
    @Transactional(readOnly = true)
    public List<DishResponse> findAll() {
        return dishRepository.findAll()
                .stream()
                .map(dishMapper::toResponse)
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public DishResponse findById(Long id) {
        Dish dish = dishRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("El plato con id " + id + " no existe."));
        return dishMapper.toResponse(dish);
    }

    @Override
    @Transactional
    public DishResponse update(Long id, DishRequest request) {
        Dish dish = dishRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("El plato con id " + id + " no existe."));
        dishMapper.updateEntityFromRequest(request, dish);
        Dish updated = dishRepository.save(dish);
        return dishMapper.toResponse(updated);
    }

    @Override
    @Transactional
    public void delete(Long id) {
        Dish dish = dishRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("El plato con id " + id + " no existe."));
        dishRepository.delete(dish);
    }
}
