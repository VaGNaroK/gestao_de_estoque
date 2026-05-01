package com.vagnarok.gestaoestoque.controller;

import com.vagnarok.gestaoestoque.model.Marca;
import com.vagnarok.gestaoestoque.repository.MarcaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/marcas")
public class MarcaController {

    @Autowired
    private MarcaRepository marcaRepository;

    @GetMapping
    public List<Marca> listarTodas() {
        return marcaRepository.findAll();
    }

    @PostMapping
    public Marca cadastrar(@RequestBody Marca marca) {
        return marcaRepository.save(marca);
    }
}