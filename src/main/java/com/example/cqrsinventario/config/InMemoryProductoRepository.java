package com.example.cqrsinventario.config;

import com.example.cqrsinventario.command.repository.ProductoWriteRepository;
import com.example.cqrsinventario.domain.entity.Producto;
import com.example.cqrsinventario.domain.valueobject.ProductoId;
import com.example.cqrsinventario.dto.ProductoView;
import com.example.cqrsinventario.query.repository.ProductoReadRepository;
import org.springframework.stereotype.Component;

import java.util.*;
import java.util.concurrent.ConcurrentHashMap;

@Component
public class InMemoryProductoRepository implements ProductoWriteRepository, ProductoReadRepository {

    private final Map<String, Producto> db = new ConcurrentHashMap<>();

    @Override
    public void guardar(Producto producto) {
        db.put(producto.getId().toString(), producto);
    }

    @Override
    public Optional<Producto> buscarPorId(ProductoId id) {
        return Optional.ofNullable(db.get(id.toString()));
    }

    @Override
    public Optional<ProductoView> buscarPorId(String id) {
        Producto producto = db.get(id);
        return Optional.ofNullable(producto).map(this::toView);
    }

    @Override
    public List<ProductoView> listarTodos() {
        return db.values().stream().map(this::toView).toList();
    }

    @Override
    public List<ProductoView> listarDisponibles() {
        return db.values().stream()
                .filter(p -> p.getStockDisponible() > 0)
                .map(this::toView)
                .toList();
    }

    private ProductoView toView(Producto producto) {
        return new ProductoView(
                producto.getId().toString(),
                producto.getNombre(),
                producto.getCategoria(),
                producto.getPrecioUnitario(),
                producto.getStockDisponible()
        );
    }
}
