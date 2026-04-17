package com.example.cqrsinventario.domain.valueobject;

import java.util.Objects;
import java.util.UUID;

public record ProductoId(UUID valor) {

    public ProductoId {
        Objects.requireNonNull(valor, "El id no puede ser nulo");
    }

    public static ProductoId nuevo() {
        return new ProductoId(UUID.randomUUID());
    }

    @Override
    public String toString() {
        return valor.toString();
    }
}