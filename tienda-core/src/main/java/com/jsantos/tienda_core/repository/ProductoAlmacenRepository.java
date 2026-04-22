package com.jsantos.tienda_core.repository;

import com.jsantos.tienda_core.model.entity.ProductoAlmacen;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductoAlmacenRepository extends JpaRepository<ProductoAlmacen, Long> {
}
