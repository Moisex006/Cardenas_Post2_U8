package com.example.cqrsinventario.query.handler;

import com.example.cqrsinventario.dto.ProductoView;
import com.example.cqrsinventario.query.ListarProductosQuery;
import com.example.cqrsinventario.query.repository.ProductoReadRepository;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class ListarProductosQueryHandler {

    private final ProductoReadRepository readRepository;

    public ListarProductosQueryHandler(ProductoReadRepository readRepository) {
        this.readRepository = readRepository;
    }

    public List<ProductoView> handle(ListarProductosQuery query) {
        if (Boolean.TRUE.equals(query.soloDisponibles())) {
            return readRepository.listarDisponibles();
        }
        return readRepository.listarTodos();
    }
}