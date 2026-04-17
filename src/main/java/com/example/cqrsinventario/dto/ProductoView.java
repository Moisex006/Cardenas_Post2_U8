package com.example.cqrsinventario.dto;

import java.math.BigDecimal;

public record ProductoView(
        String id,
        String nombre,
        String categoria,
        BigDecimal precioUnitario,
        int stockDisponible
) {
}