package com.restaurantetech.svcmenu.dto.request;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class DishRequest {

    @NotBlank(message = "El nombre del plato es obligatorio.")
    private String name;

    private String description;

    @NotBlank(message = "La categoria es obligatoria.")
    private String category;

    @NotNull(message = "El precio es obligatorio.")
    @DecimalMin(value = "0.0", inclusive = false, message = "El precio debe ser mayor que cero.")
    private BigDecimal price;

    @NotNull(message = "El campo available es obligatorio.")
    private Boolean available;
}
