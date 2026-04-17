package com.example.cqrsinventario.command.handler;

import com.example.cqrsinventario.command.AgregarProductoCommand;
import com.example.cqrsinventario.command.repository.ProductoWriteRepository;
import com.example.cqrsinventario.domain.entity.Producto;
import com.example.cqrsinventario.domain.valueobject.ProductoId;
import org.springframework.stereotype.Component;

@Component
public class AgregarProductoHandler {

    private final ProductoWriteRepository writeRepository;

    public AgregarProductoHandler(ProductoWriteRepository writeRepository) {
        this.writeRepository = writeRepository;
    }

    public ProductoId handle(AgregarProductoCommand cmd) {
        Producto producto = new Producto(
                ProductoId.nuevo(),
                cmd.nombre(),
                cmd.categoria(),
                cmd.precioUnitario(),
                cmd.stockInicial()
        );

        writeRepository.guardar(producto);
        return producto.getId();
    }
}