package com.jsantos.tienda_core.repository;

import com.jsantos.tienda_core.entity.Categoria;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CategoriaRepository extends JpaRepository<Categoria, Long> {
}
