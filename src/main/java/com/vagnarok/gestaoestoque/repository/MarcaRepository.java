package com.vagnarok.gestaoestoque.repository;

import com.vagnarok.gestaoestoque.model.Marca;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MarcaRepository extends JpaRepository<Marca, Long> {
}