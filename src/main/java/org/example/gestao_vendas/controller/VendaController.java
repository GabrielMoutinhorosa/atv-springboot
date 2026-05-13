package org.example.gestao_vendas.controller;

import org.example.gestao_vendas.model.Venda;
import org.example.gestao_vendas.service.VendaService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/vendas")
public class VendaController {

    private final VendaService vendaService;

    public VendaController(VendaService vendaService) {
        this.vendaService = vendaService;
    }

    @GetMapping
    public List<Venda> listarTodos() {
        return vendaService.listarTodos();
    }

    @PostMapping
    public Venda adicionar(@RequestBody Venda venda) {
        return vendaService.adicionar(venda);
    }
}