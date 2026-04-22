package com.jsantos.tienda_core.repository;

import com.jsantos.tienda_core.model.entity.Marca;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MarcaRepository extends JpaRepository<Marca, Long> {

}