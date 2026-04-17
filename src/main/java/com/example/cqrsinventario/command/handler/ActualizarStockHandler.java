package com.example.cqrsinventario.command.handler;

import com.example.cqrsinventario.command.ActualizarStockCommand;
import com.example.cqrsinventario.command.repository.ProductoWriteRepository;
import com.example.cqrsinventario.domain.entity.Producto;
import com.example.cqrsinventario.domain.valueobject.ProductoId;
import org.springframework.stereotype.Component;

import java.util.UUID;

@Component
public class ActualizarStockHandler {

    private final ProductoWriteRepository writeRepository;

    public ActualizarStockHandler(ProductoWriteRepository writeRepository) {
        this.writeRepository = writeRepository;
    }

    public void handle(ActualizarStockCommand cmd) {
        Producto producto = writeRepository.buscarPorId(new ProductoId(UUID.fromString(cmd.productoId())))
                .orElseThrow(() -> new IllegalArgumentException("Producto no encontrado"));

        if (cmd.delta() > 0) {
            producto.incrementarStock(cmd.delta());
        } else if (cmd.delta() < 0) {
            producto.reducirStock(Math.abs(cmd.delta()));
        } else {
            throw new IllegalArgumentException("El delta no puede ser cero");
        }

        writeRepository.guardar(producto);
    }
}