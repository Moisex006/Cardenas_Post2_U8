package com.example.cqrsinventario.command;

public record ActualizarStockCommand(
        String productoId,
        int delta,
        String motivo
) {
}