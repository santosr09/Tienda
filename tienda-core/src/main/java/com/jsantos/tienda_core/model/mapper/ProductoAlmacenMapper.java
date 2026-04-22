package com.jsantos.tienda_core.model.mapper;

import com.jsantos.tienda_core.model.dto.ProductoAlmacenDTO;
import com.jsantos.tienda_core.model.entity.ProductoAlmacen;
import org.springframework.stereotype.Component;

@Component
public class ProductoAlmacenMapper {

    public ProductoAlmacenDTO toDTO(ProductoAlmacen productoAlmacen) {
        ProductoAlmacenDTO dto = new ProductoAlmacenDTO();
        dto.setId(productoAlmacen.getId());
        dto.setProducto(productoAlmacen.getProducto().getId());
        dto.setExistenciaMaxima(productoAlmacen.getExistenciaMaxima());
        dto.setExistenciaMinima(productoAlmacen.getExistenciaMinima());
        dto.setExistenciaVirtual(productoAlmacen.getExistenciaVirtual());
        dto.setExistencia(productoAlmacen.getExistencia());
        dto.setPrecioCompraUltimo(productoAlmacen.getPrecioCompraUltimo());
        dto.setPrecioCompraPromedio(productoAlmacen.getPrecioCompraPromedio());
        dto.setPrecioVentaMinimo(productoAlmacen.getPrecioVentaMinimo());
        dto.setPrecioVentaCalculado(productoAlmacen.getPrecioVentaCalculado());
        dto.setPrecioVenta(productoAlmacen.getPrecioVenta());
        return dto;
    }

    public ProductoAlmacen toEntity(ProductoAlmacenDTO dto) {
        ProductoAlmacen productoAlmacen = new ProductoAlmacen();
        productoAlmacen.setId(dto.getId());
        productoAlmacen.setExistenciaMaxima(dto.getExistenciaMaxima());
        productoAlmacen.setExistenciaMinima(dto.getExistenciaMinima());
        productoAlmacen.setExistenciaVirtual(dto.getExistenciaVirtual());
        productoAlmacen.setExistencia(dto.getExistencia());
        productoAlmacen.setPrecioCompraUltimo(dto.getPrecioCompraUltimo());
        productoAlmacen.setPrecioCompraPromedio(dto.getPrecioCompraPromedio());
        productoAlmacen.setPrecioVentaMinimo(dto.getPrecioVentaMinimo());
        productoAlmacen.setPrecioVentaCalculado(dto.getPrecioVentaCalculado());
        productoAlmacen.setPrecioVenta(dto.getPrecioVenta());
        return productoAlmacen;
    }
}
