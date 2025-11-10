package com.saep.SAEP.service;

import com.saep.SAEP.model.Produto;
import com.saep.SAEP.repository.ProdutoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class ProdutoService {

    private final ProdutoRepository produtoRepository;

    public List<Produto> listarTodos() {
        return produtoRepository.findAll();
    }

    public Optional<Produto> buscarPorId(Integer id) {
        return produtoRepository.findById(id);
    }

    public Produto salvar(Produto produto) {
        return produtoRepository.save(produto);
    }

    public Optional<Produto> atualizar(Integer id, Produto produtoAtualizado) {
        return produtoRepository.findById(id)
                .map(produto -> {
                    produto.setDescricao(produtoAtualizado.getDescricao());
                    produto.setTipo(produtoAtualizado.getTipo());
                    produto.setUnidadeMedida(produtoAtualizado.getUnidadeMedida());
                    produto.setEstoqueMinimo(produtoAtualizado.getEstoqueMinimo());
                    produto.setEstoqueAtual(produtoAtualizado.getEstoqueAtual());
                    return produtoRepository.save(produto);
                });
    }

    public void deletar(Integer id) {
        produtoRepository.deleteById(id);
    }
}
