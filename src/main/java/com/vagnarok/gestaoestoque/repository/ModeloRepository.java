package com.vagnarok.gestaoestoque.repository;

import com.vagnarok.gestaoestoque.model.Modelo;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ModeloRepository extends JpaRepository<Modelo, Long> {
}