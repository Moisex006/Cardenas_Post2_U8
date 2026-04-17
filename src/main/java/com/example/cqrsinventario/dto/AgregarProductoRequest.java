package com.example.cqrsinventario.dto;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.math.BigDecimal;

public record AgregarProductoRequest(
        @NotBlank String nombre,
        @NotBlank String categoria,
        @NotNull @DecimalMin("0.01") BigDecimal precioUnitario,
        @Min(0) int stockInicial
) {
}