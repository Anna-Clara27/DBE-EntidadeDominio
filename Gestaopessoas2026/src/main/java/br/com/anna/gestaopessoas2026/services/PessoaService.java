package br.com.anna.gestaopessoas2026.services;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

import br.com.anna.gestaopessoas2026.model.Pessoa;

@Service
public class PessoaService {

   public Pessoa buscarPorId(String id) {
        Pessoa p = new Pessoa();
        p.setId(Long.valueOf(id));
        p.setNome("Anna Clara");
        p.setSobrenome("Almeida");
        p.setEndereco("Rua A");
        p.setGenero("Feminino");
        return p;
    }

    public List<Pessoa> buscarTodas() {
        List<Pessoa> lista = new ArrayList<>();
        lista.add(buscarPorId("1"));
        lista.add(buscarPorId("2"));
        return lista;
    }

    public Pessoa criar(Pessoa pessoa) {
        return pessoa;
    }

    public Pessoa atualizar(Pessoa pessoa) {
        return pessoa;
    }

    public void deletar(String id) {
    }
}