package com.jsantos.tienda_core.model.mapper;

import com.jsantos.tienda_core.model.dto.ProductoDTO;
import com.jsantos.tienda_core.model.entity.Producto;
import org.springframework.stereotype.Component;

@Component
public class ProductoMapper {

    public ProductoDTO toDTO(Producto producto) {
        ProductoDTO dto = new ProductoDTO();
        dto.setId(producto.getId());
        dto.setClave(producto.getClave());
        dto.setClaveAlterna(producto.getClaveAlterna());
        dto.setCategoria(producto.getCategoria().getId());
        dto.setMarca(producto.getMarca().getId());
        dto.setDescripcion(producto.getDescripcion());
        dto.setUnidadBase(producto.getUnidadBase());
        dto.setStatus(producto.getStatus());
        return dto;
    }

    public Producto toEntity(ProductoDTO dto) {
        Producto producto = new Producto();
        producto.setId(dto.getId());
        producto.setClave(dto.getClave());
        producto.setClaveAlterna(dto.getClaveAlterna());
        // Set categoria and marca as entities (fetch from DB in service layer)
        producto.setDescripcion(dto.getDescripcion());
        producto.setUnidadBase(dto.getUnidadBase());
        producto.setStatus(dto.getStatus());
        return producto;
    }
}
