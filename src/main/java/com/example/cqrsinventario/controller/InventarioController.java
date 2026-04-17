package com.example.cqrsinventario.controller;

import com.example.cqrsinventario.command.ActualizarStockCommand;
import com.example.cqrsinventario.command.AgregarProductoCommand;
import com.example.cqrsinventario.command.handler.ActualizarStockHandler;
import com.example.cqrsinventario.command.handler.AgregarProductoHandler;
import com.example.cqrsinventario.dto.ActualizarStockRequest;
import com.example.cqrsinventario.dto.AgregarProductoRequest;
import com.example.cqrsinventario.dto.ProductoView;
import com.example.cqrsinventario.query.BuscarProductoQuery;
import com.example.cqrsinventario.query.ListarProductosQuery;
import com.example.cqrsinventario.query.handler.BuscarProductoQueryHandler;
import com.example.cqrsinventario.query.handler.ListarProductosQueryHandler;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/inventario/productos")
public class InventarioController {

    private final AgregarProductoHandler agregarProductoHandler;
    private final ActualizarStockHandler actualizarStockHandler;
    private final BuscarProductoQueryHandler buscarProductoQueryHandler;
    private final ListarProductosQueryHandler listarProductosQueryHandler;

    public InventarioController(
            AgregarProductoHandler agregarProductoHandler,
            ActualizarStockHandler actualizarStockHandler,
            BuscarProductoQueryHandler buscarProductoQueryHandler,
            ListarProductosQueryHandler listarProductosQueryHandler
    ) {
        this.agregarProductoHandler = agregarProductoHandler;
        this.actualizarStockHandler = actualizarStockHandler;
        this.buscarProductoQueryHandler = buscarProductoQueryHandler;
        this.listarProductosQueryHandler = listarProductosQueryHandler;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Map<String, String> agregar(@Valid @RequestBody AgregarProductoRequest req) {
        var id = agregarProductoHandler.handle(
                new AgregarProductoCommand(
                        req.nombre(),
                        req.categoria(),
                        req.precioUnitario(),
                        req.stockInicial()
                )
        );

        return Map.of("productoId", id.toString());
    }

    @PatchMapping("/{id}/stock")
    public Map<String, String> actualizarStock(@PathVariable String id,
                                               @Valid @RequestBody ActualizarStockRequest req) {
        actualizarStockHandler.handle(
                new ActualizarStockCommand(id, req.delta(), req.motivo())
        );
        return Map.of("mensaje", "Stock actualizado correctamente");
    }

    @GetMapping("/{id}")
    public ProductoView buscar(@PathVariable String id) {
        return buscarProductoQueryHandler.handle(new BuscarProductoQuery(id));
    }

    @GetMapping
    public List<ProductoView> listar(@RequestParam(required = false) Boolean soloDisponibles) {
        return listarProductosQueryHandler.handle(new ListarProductosQuery(soloDisponibles));
    }
}