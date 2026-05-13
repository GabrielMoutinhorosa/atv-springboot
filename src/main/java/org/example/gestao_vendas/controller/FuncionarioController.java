package org.example.gestao_vendas.controller;

import org.example.gestao_vendas.model.Funcionario;
import org.example.gestao_vendas.service.FuncionarioService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/funcionarios")
public class FuncionarioController {

    private final FuncionarioService funcionarioService;

    public FuncionarioController(FuncionarioService funcionarioService) {
        this.funcionarioService = funcionarioService;
    }

    @GetMapping
    public List<Funcionario> listarTodos() {
        return funcionarioService.listarTodos();
    }

    @PostMapping
    public Funcionario adicionar(@RequestBody Funcionario funcionario) {
        return funcionarioService.adicionar(funcionario);
    }
}