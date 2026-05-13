package org.example.gestao_vendas.service;

import org.example.gestao_vendas.model.Venda;
import org.example.gestao_vendas.repository.VendaRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class VendaService {

    private final VendaRepository repository;

    public VendaService(VendaRepository repository) {
        this.repository = repository;
    }

    public Venda adicionar(Venda venda) {
        // REGRA DE NEGÓCIO: Calculando o valor total antes de salvar no banco
        double total = venda.getValorProduto() * venda.getQtd();
        venda.setValorTotalVenda(total);

        return repository.save(venda);
    }

    public List<Venda> listarTodos() {
        return repository.findAll();
    }
}