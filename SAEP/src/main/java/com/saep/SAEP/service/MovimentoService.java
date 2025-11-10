package com.saep.SAEP.service;

import com.saep.SAEP.model.Movimento;
import com.saep.SAEP.model.Produto;
import com.saep.SAEP.repository.MovimentoRepository;
import com.saep.SAEP.repository.ProdutoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class MovimentoService {

    private final MovimentoRepository movimentoRepository;
    private final ProdutoRepository produtoRepository;

    public List<Movimento> listarTodos() {
        return movimentoRepository.findAll();
    }

    public Optional<Movimento> buscarPorId(Integer id) {
        return movimentoRepository.findById(id);
    }

    public Movimento salvar(Movimento movimento) {
        Integer produtoId = movimento.getProduto() != null ? movimento.getProduto().getId() : null;
        if (produtoId == null) {
            throw new RuntimeException("Produto não informado na movimentação");
        }

        Produto produto = produtoRepository.findById(produtoId)
                .orElseThrow(() -> new RuntimeException("Produto não encontrado"));

        String tipo = movimento.getTipo(); // "E" ou "S"
        double qtd = movimento.getQuantidade();

        if (tipo == null) {
            throw new RuntimeException("Tipo de movimentação inválido");
        }

        if (tipo.equalsIgnoreCase("E")) {
            produto.setEstoqueAtual(produto.getEstoqueAtual() + qtd);
        } else if (tipo.equalsIgnoreCase("S")) {
            double novo = produto.getEstoqueAtual() - qtd;
            if (novo < 0) {
                throw new RuntimeException("Estoque insuficiente para operação de saída");
            }
            produto.setEstoqueAtual(novo);
        } else {
            throw new RuntimeException("Tipo de movimentação desconhecido: use 'E' ou 'S'");
        }

        produtoRepository.save(produto);
        return movimentoRepository.save(movimento);
    }

    public void deletar(Integer id) {
        movimentoRepository.deleteById(id);
    }

    public List<Produto> listarProdutosComEstoqueBaixo() {
        return produtoRepository.findAll()
                .stream()
                .filter(p -> p.getEstoqueAtual() < p.getEstoqueMinimo())
                .toList();
    }
}
