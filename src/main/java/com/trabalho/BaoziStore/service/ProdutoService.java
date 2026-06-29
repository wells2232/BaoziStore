package com.trabalho.BaoziStore.service;

import java.math.BigDecimal;
import java.util.List;

import org.springframework.stereotype.Service;

import com.trabalho.BaoziStore.model.Produto;
import com.trabalho.BaoziStore.repository.ProdutoRepository;

@Service
public class ProdutoService {

    private final ProdutoRepository produtoRepository;

    public ProdutoService(ProdutoRepository produtoRepository) {
        this.produtoRepository = produtoRepository;
    }

    public Produto criarProduto(Produto produto) {

        if (produto.getNome() == null || produto.getNome().isEmpty()) {
            throw new IllegalStateException("O nome do produto não pode ser nulo ou vazio.");
        }

        if (produto.getPreco().compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalStateException("O preço do produto deve ser maior que zero.");
        }

        return produtoRepository.save(produto);
    }

    public Produto buscarProdutoPorId(Long id) {
        return produtoRepository.findById(id).orElseThrow(() -> new IllegalStateException("Produto não encontrado com o ID: " + id));
    }

    public List<Produto> buscarTodosProdutos() {
        return produtoRepository.findAll();
    }

    public void deletarProduto(Long id) {
        if (!produtoRepository.existsById(id)) {
            throw new IllegalStateException("Não é possível deletar. Produto não encontrado.");
        }
        produtoRepository.deleteById(id);
    }
}