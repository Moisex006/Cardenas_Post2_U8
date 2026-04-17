package com.example.cqrsinventario.dto;

import jakarta.validation.constraints.NotBlank;

public record ActualizarStockRequest(
        int delta,
        @NotBlank String motivo
) {
}