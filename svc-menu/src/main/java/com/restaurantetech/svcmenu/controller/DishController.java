package com.restaurantetech.svcmenu.controller;

import com.restaurantetech.svcmenu.dto.request.DishRequest;
import com.restaurantetech.svcmenu.dto.response.DishResponse;
import com.restaurantetech.svcmenu.service.DishService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/menu/dishes")
@RequiredArgsConstructor
@Tag(name = "Dishes", description = "Gestion del menu de platos")
public class DishController {

    private final DishService dishService;

    @PostMapping
    @Operation(summary = "Crear un nuevo plato")
    public ResponseEntity<DishResponse> create(@Valid @RequestBody DishRequest request) {
        DishResponse response = dishService.create(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @GetMapping
    @Operation(summary = "Listar todos los platos")
    public ResponseEntity<List<DishResponse>> findAll() {
        return ResponseEntity.ok(dishService.findAll());
    }

    @GetMapping("/{id}")
    @Operation(summary = "Obtener un plato por id")
    public ResponseEntity<DishResponse> findById(@PathVariable Long id) {
        return ResponseEntity.ok(dishService.findById(id));
    }

    @PutMapping("/{id}")
    @Operation(summary = "Actualizar un plato existente")
    public ResponseEntity<DishResponse> update(@PathVariable Long id, @Valid @RequestBody DishRequest request) {
        return ResponseEntity.ok(dishService.update(id, request));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Eliminar un plato")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        dishService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
