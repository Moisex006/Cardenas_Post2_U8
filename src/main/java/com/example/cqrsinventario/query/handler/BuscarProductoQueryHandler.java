package com.example.cqrsinventario.query.handler;

import com.example.cqrsinventario.dto.ProductoView;
import com.example.cqrsinventario.query.BuscarProductoQuery;
import com.example.cqrsinventario.query.repository.ProductoReadRepository;
import org.springframework.stereotype.Component;

@Component
public class BuscarProductoQueryHandler {

    private final ProductoReadRepository readRepository;

    public BuscarProductoQueryHandler(ProductoReadRepository readRepository) {
        this.readRepository = readRepository;
    }

    public ProductoView handle(BuscarProductoQuery query) {
        return readRepository.buscarPorId(query.productoId())
                .orElseThrow(() -> new IllegalArgumentException("Producto no encontrado"));
    }
}
