package com.jsantos.tienda_core.repository;

import com.jsantos.tienda_core.model.entity.Producto;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductoRepository extends JpaRepository<Producto, Long> {
}