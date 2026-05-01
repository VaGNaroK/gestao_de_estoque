package com.vagnarok.gestaoestoque.controller;

import com.vagnarok.gestaoestoque.model.Modelo;
import com.vagnarok.gestaoestoque.repository.ModeloRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/modelos")
public class ModeloController {

    @Autowired
    private ModeloRepository modeloRepository;

    @GetMapping
    public List<Modelo> listarTodos() {
        return modeloRepository.findAll();
    }

    @PostMapping
    public Modelo cadastrar(@RequestBody Modelo modelo) {
        return modeloRepository.save(modelo);
    }
}