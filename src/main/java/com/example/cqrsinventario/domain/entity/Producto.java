package com.example.cqrsinventario.domain.entity;

import com.example.cqrsinventario.domain.valueobject.ProductoId;

import java.math.BigDecimal;
import java.util.Objects;

public class Producto {

    private final ProductoId id;
    private final String nombre;
    private final String categoria;
    private final BigDecimal precioUnitario;
    private int stockDisponible;

    public Producto(ProductoId id, String nombre, String categoria, BigDecimal precioUnitario, int stockInicial) {
        Objects.requireNonNull(id, "El id es obligatorio");
        if (nombre == null || nombre.isBlank()) {
            throw new IllegalArgumentException("El nombre es obligatorio");
        }
        if (categoria == null || categoria.isBlank()) {
            throw new IllegalArgumentException("La categoría es obligatoria");
        }
        Objects.requireNonNull(precioUnitario, "El precio es obligatorio");
        if (precioUnitario.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("El precio debe ser mayor a cero");
        }
        if (stockInicial < 0) {
            throw new IllegalArgumentException("El stock inicial no puede ser negativo");
        }

        this.id = id;
        this.nombre = nombre;
        this.categoria = categoria;
        this.precioUnitario = precioUnitario;
        this.stockDisponible = stockInicial;
    }

    public void incrementarStock(int unidades) {
        if (unidades <= 0) {
            throw new IllegalArgumentException("Las unidades deben ser positivas");
        }
        this.stockDisponible += unidades;
    }

    public void reducirStock(int unidades) {
        if (unidades <= 0) {
            throw new IllegalArgumentException("Las unidades deben ser positivas");
        }
        if (unidades > this.stockDisponible) {
            throw new IllegalArgumentException("Stock insuficiente");
        }
        this.stockDisponible -= unidades;
    }

    public ProductoId getId() {
        return id;
    }

    public String getNombre() {
        return nombre;
    }

    public String getCategoria() {
        return categoria;
    }

    public BigDecimal getPrecioUnitario() {
        return precioUnitario;
    }

    public int getStockDisponible() {
        return stockDisponible;
    }
}