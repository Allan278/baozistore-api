package com.baozistore.api.controller;

import com.baozistore.api.model.Produto;
import com.baozistore.api.repository.ProdutoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/produtos")
public class ProdutoController {

    @Autowired
    private ProdutoRepository repository;

    @PostMapping // Criar
    public Produto criar(@RequestBody Produto produto) {
        return repository.save(produto);
    }

    @GetMapping // Listar todos
    public List<Produto> listar() {
        return repository.findAll();
    }

    @GetMapping("/{id}") // Consultar por ID
    public Produto buscar(@PathVariable Long id) {
        return repository.findById(id).orElse(null);
    }

    @DeleteMapping("/{id}") // Apagar
    public void deletar(@PathVariable Long id) {
        repository.deleteById(id);
    }
}