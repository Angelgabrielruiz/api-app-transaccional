package com.angelruiz.api_app_transaccional.product.dto;

import jakarta.validation.constraints.*;
import lombok.*;
import java.math.BigDecimal;

@Getter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ProductRequest {

    @NotBlank(message = "Nombre requerido")
    private String name;

    @NotNull(message = "Precio requerido")
    @DecimalMin(value = "0.01", message = "Precio debe ser mayor a 0")
    private BigDecimal price;

    @NotNull(message = "Stock requerido")
    @Min(value = 0, message = "Stock no puede ser negativo")
    private Integer stock;
}