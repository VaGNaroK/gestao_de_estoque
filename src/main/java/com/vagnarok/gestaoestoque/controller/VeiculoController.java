package com.vagnarok.gestaoestoque.controller;

import com.vagnarok.gestaoestoque.model.Veiculo;
import com.vagnarok.gestaoestoque.repository.VeiculoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/veiculos")
public class VeiculoController {

    @Autowired
    private VeiculoRepository veiculoRepository;

    @GetMapping
    public List<Veiculo> listarTodos() {
        return veiculoRepository.findAll();
    }

    // Rota de filtro atualizada com o parâmetro de preço máximo
    @GetMapping("/filtro")
    public List<Veiculo> filtrar(
            @RequestParam(required = false) String marca,
            @RequestParam(required = false) String modelo,
            @RequestParam(required = false) Integer ano,
            @RequestParam(required = false) String status,
            @RequestParam(required = false) Double precoMaximo) {

        return veiculoRepository.filtrarVeiculos(marca, modelo, ano, status, precoMaximo);
    }

    @PostMapping
    public Veiculo cadastrar(@RequestBody Veiculo veiculo) {
        return veiculoRepository.save(veiculo);
    }

    @PutMapping("/{id}")
    public Veiculo atualizar(@PathVariable Long id, @RequestBody Veiculo veiculoAtualizado) {
        Veiculo veiculoExistente = veiculoRepository.findById(id).orElseThrow();

        veiculoExistente.setPreco(veiculoAtualizado.getPreco());
        veiculoExistente.setQuilometragem(veiculoAtualizado.getQuilometragem());
        veiculoExistente.setStatus(veiculoAtualizado.getStatus());

        return veiculoRepository.save(veiculoExistente);
    }

    @DeleteMapping("/{id}")
    public void deletar(@PathVariable Long id) {
        veiculoRepository.deleteById(id);
    }
}