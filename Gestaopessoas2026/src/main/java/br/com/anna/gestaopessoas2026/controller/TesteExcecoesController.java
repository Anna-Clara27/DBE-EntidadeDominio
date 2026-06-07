package br.com.anna.gestaopessoas2026.controller;

import br.com.anna.gestaopessoas2026.exceptions.AcessoNaoAutorizadoException;
import br.com.anna.gestaopessoas2026.exceptions.RequisicaoInvalidaException;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;



@RestController
@RequestMapping("/teste")
public class TesteExcecoesController {

@GetMapping("/int/{v1}")
    public String erroInterno(@PathVariable Integer v1){
        if(v1 == 0){
            throw new RuntimeException("Erro interno simulado");
        }
        return "OK";
    }

    @GetMapping("/bad/{v1}")
    public String badRequest(@PathVariable Integer v1){
        if(v1 == 400){
            throw new RequisicaoInvalidaException("Requisição inválida");
        }
        return "OK";
    }

    @GetMapping("/nao/{v1}")
    public String naoAutorizado(@PathVariable Integer v1){
        if(v1 == 401){
            throw new AcessoNaoAutorizadoException("Acesso não autorizado");
        }
        return "OK";
    }
}