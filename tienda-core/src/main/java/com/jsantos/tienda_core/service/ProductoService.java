package com.jsantos.tienda_core.service;

import com.jsantos.tienda_core.model.dto.ProductoDTO;
import com.jsantos.tienda_core.model.entity.Producto;
import com.jsantos.tienda_core.model.mapper.ProductoMapper;
import com.jsantos.tienda_core.repository.CategoriaRepository;
import com.jsantos.tienda_core.repository.MarcaRepository;
import com.jsantos.tienda_core.repository.ProductoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ProductoService {

    @Autowired
    private ProductoRepository productoRepository;

    @Autowired
    private CategoriaRepository categoriaRepository;

    @Autowired
    private MarcaRepository marcaRepository;

    @Autowired
    private ProductoMapper productoMapper;

    public List<ProductoDTO> findAll() {
        return productoRepository.findAll()
                .stream()
                .map(productoMapper::toDTO)
                .toList();
    }

    public Optional<ProductoDTO> findById(Long id) {
        return productoRepository.findById(id)
                .map(productoMapper::toDTO);
    }

    public ProductoDTO save(ProductoDTO productoDTO) {
        Producto producto = productoMapper.toEntity(productoDTO);

        // Fetch Categoria and Marca entities using their IDs
        producto.setCategoria(categoriaRepository.findById(productoDTO.getCategoria())
                .orElseThrow(() -> new IllegalArgumentException("Categoria not found")));
        producto.setMarca(marcaRepository.findById(productoDTO.getMarca())
                .orElseThrow(() -> new IllegalArgumentException("Marca not found")));

        // Save the Producto entity
        Producto savedProducto = productoRepository.save(producto);

        // Convert back to DTO and return
        return productoMapper.toDTO(savedProducto);
    }

    public void deleteById(Long id) {
        productoRepository.deleteById(id);
    }
}
