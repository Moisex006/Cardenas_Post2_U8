package com.example.cqrsinventario.command.repository;

import com.example.cqrsinventario.domain.entity.Producto;
import com.example.cqrsinventario.domain.valueobject.ProductoId;

import java.util.Optional;

public interface ProductoWriteRepository {
    void guardar(Producto producto);
    Optional<Producto> buscarPorId(ProductoId id);
}