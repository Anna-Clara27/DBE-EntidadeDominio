package br.com.anna.gestaopessoas2026.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import br.com.anna.gestaopessoas2026.model.Pessoa;
import br.com.anna.gestaopessoas2026.services.PessoaService;

@RestController
@RequestMapping("/pessoas")
public class PessoaController {

  @Autowired
    private PessoaService service;

    @GetMapping("/{id}")
    public Pessoa buscarPorId(@PathVariable String id){
        return service.buscarPorId(id);
    }

    @GetMapping
    public List<Pessoa> buscarTodas(){
        return service.buscarTodas();
    }

    @PostMapping(consumes = MediaType.APPLICATION_JSON_VALUE,
            produces = MediaType.APPLICATION_JSON_VALUE)
    public Pessoa criar(@RequestBody Pessoa pessoa){
        return service.criar(pessoa);
    }

    @PutMapping(consumes = MediaType.APPLICATION_JSON_VALUE,
            produces = MediaType.APPLICATION_JSON_VALUE)
    public Pessoa atualizar(@RequestBody Pessoa pessoa){
        return service.atualizar(pessoa);
    }

    @DeleteMapping("/{id}")
    public void deletar(@PathVariable String id){
        service.deletar(id);
    }
}