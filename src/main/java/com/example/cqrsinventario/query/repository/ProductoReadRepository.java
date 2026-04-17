package com.example.cqrsinventario.query.repository;

import com.example.cqrsinventario.dto.ProductoView;

import java.util.List;
import java.util.Optional;

public interface ProductoReadRepository {
    Optional<ProductoView> buscarPorId(String id);
    List<ProductoView> listarTodos();
    List<ProductoView> listarDisponibles();
}