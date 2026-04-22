package com.jsantos.tienda_core.model.entity;

import jakarta.persistence.*;
import java.math.BigDecimal;

@Entity
@Table(name = "producto_almacen")
public class ProductoAlmacen {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY) // Auto-generate ID
    private Long id;

    @ManyToOne
    @JoinColumn(name = "id_producto", referencedColumnName = "id")
    private Producto producto;

    private BigDecimal existenciaMaxima;
    private BigDecimal existenciaMinima;
    private BigDecimal existenciaVirtual;
    private BigDecimal existencia;
    private BigDecimal precioCompraUltimo;
    private BigDecimal precioCompraPromedio;
    private BigDecimal precioVentaMinimo;
    private BigDecimal precioVentaCalculado;
    private BigDecimal precioVenta;

    // Getters and Setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Producto getProducto() {
        return producto;
    }

    public void setProducto(Producto producto) {
        this.producto = producto;
    }

    public BigDecimal getExistenciaMaxima() {
        return existenciaMaxima;
    }

    public void setExistenciaMaxima(BigDecimal existenciaMaxima) {
        this.existenciaMaxima = existenciaMaxima;
    }

    public BigDecimal getExistenciaMinima() {
        return existenciaMinima;
    }

    public void setExistenciaMinima(BigDecimal existenciaMinima) {
        this.existenciaMinima = existenciaMinima;
    }

    public BigDecimal getExistenciaVirtual() {
        return existenciaVirtual;
    }

    public void setExistenciaVirtual(BigDecimal existenciaVirtual) {
        this.existenciaVirtual = existenciaVirtual;
    }

    public BigDecimal getExistencia() {
        return existencia;
    }

    public void setExistencia(BigDecimal existencia) {
        this.existencia = existencia;
    }

    public BigDecimal getPrecioCompraUltimo() {
        return precioCompraUltimo;
    }

    public void setPrecioCompraUltimo(BigDecimal precioCompraUltimo) {
        this.precioCompraUltimo = precioCompraUltimo;
    }

    public BigDecimal getPrecioCompraPromedio() {
        return precioCompraPromedio;
    }

    public void setPrecioCompraPromedio(BigDecimal precioCompraPromedio) {
        this.precioCompraPromedio = precioCompraPromedio;
    }

    public BigDecimal getPrecioVentaMinimo() {
        return precioVentaMinimo;
    }

    public void setPrecioVentaMinimo(BigDecimal precioVentaMinimo) {
        this.precioVentaMinimo = precioVentaMinimo;
    }

    public BigDecimal getPrecioVentaCalculado() {
        return precioVentaCalculado;
    }

    public void setPrecioVentaCalculado(BigDecimal precioVentaCalculado) {
        this.precioVentaCalculado = precioVentaCalculado;
    }

    public BigDecimal getPrecioVenta() {
        return precioVenta;
    }

    public void setPrecioVenta(BigDecimal precioVenta) {
        this.precioVenta = precioVenta;
    }
}
