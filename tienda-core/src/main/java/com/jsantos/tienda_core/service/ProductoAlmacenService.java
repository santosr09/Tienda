package com.jsantos.tienda_core.service;

import com.jsantos.tienda_core.model.dto.ProductoAlmacenDTO;
import com.jsantos.tienda_core.model.entity.ProductoAlmacen;
import com.jsantos.tienda_core.model.mapper.ProductoAlmacenMapper;
import com.jsantos.tienda_core.repository.ProductoAlmacenRepository;
import com.jsantos.tienda_core.repository.ProductoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ProductoAlmacenService {

    @Autowired
    private ProductoAlmacenRepository productoAlmacenRepository;

    @Autowired
    private ProductoRepository productoRepository;

    @Autowired
    private ProductoAlmacenMapper productoAlmacenMapper;

    public List<ProductoAlmacenDTO> findAll() {
        return productoAlmacenRepository.findAll()
                .stream()
                .map(productoAlmacenMapper::toDTO)
                .toList();
    }

    public Optional<ProductoAlmacenDTO> findById(Long id) {
        return productoAlmacenRepository.findById(id)
                .map(productoAlmacenMapper::toDTO);
    }

    public ProductoAlmacenDTO save(ProductoAlmacenDTO productoAlmacenDTO) {
        // Validar regla de negocio
        if (productoAlmacenDTO.getPrecioVenta() != null && productoAlmacenDTO.getPrecioVentaMinimo() != null) {
            if (productoAlmacenDTO.getPrecioVenta().compareTo(productoAlmacenDTO.getPrecioVentaMinimo()) < 0) {
                throw new IllegalArgumentException("El precioVenta no puede ser menor al precioVentaMinimo");
            }
        }

        ProductoAlmacen productoAlmacen = productoAlmacenMapper.toEntity(productoAlmacenDTO);

        productoAlmacen.setProducto(productoRepository.findById(productoAlmacenDTO.getProducto())
                .orElseThrow(() -> new IllegalArgumentException("Producto not found")));

        ProductoAlmacen savedProductoAlmacen = productoAlmacenRepository.save(productoAlmacen);
        return productoAlmacenMapper.toDTO(savedProductoAlmacen);
    }

    public void deleteById(Long id) {
        productoAlmacenRepository.deleteById(id);
    }
}