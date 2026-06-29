package com.trabalho.BaoziStore.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.trabalho.BaoziStore.model.Pedido;
import com.trabalho.BaoziStore.model.Cliente;
import com.trabalho.BaoziStore.model.Produto;
import com.trabalho.BaoziStore.repository.ClienteRepository;
import com.trabalho.BaoziStore.repository.PedidoRepository;
import com.trabalho.BaoziStore.repository.ProdutoRepository;

@Service
public class PedidoService {

    private final PedidoRepository pedidoRepository;
    private final ClienteRepository clienteRepository;
    private final ProdutoRepository produtoRepository;

    public PedidoService(PedidoRepository pedidoRepository, ClienteRepository clienteRepository, ProdutoRepository produtoRepository) {
        this.pedidoRepository = pedidoRepository;
        this.clienteRepository = clienteRepository;
        this.produtoRepository = produtoRepository;
    }

    public Pedido criarPedido(Pedido pedido) {
        if (pedido.getCliente() == null || pedido.getCliente().getId() == null || pedido.getProduto() == null || pedido.getProduto().getId() == null) {
            throw new IllegalStateException("O pedido deve estar associado a um cliente e a um produto.");
        }

        Cliente cliente = clienteRepository.findById(pedido.getCliente().getId())
                .orElseThrow(() -> new IllegalStateException("Cliente não encontrado com o ID: " + pedido.getCliente().getId()));

        Produto produto = produtoRepository.findById(pedido.getProduto().getId())
                .orElseThrow(() -> new IllegalStateException("Produto não encontrado com o ID: " + pedido.getProduto().getId()));

        if (produto.getEstoque() == null || !produto.getEstoque()) {
            throw new IllegalStateException("Não é possível criar o pedido. O produto está fora de estoque.");
        }

        if (pedido.getQuantidade() <= 0) {
            throw new IllegalStateException("A quantidade do pedido deve ser maior que zero.");
        }

        pedido.setCliente(cliente);
        pedido.setProduto(produto);

        return pedidoRepository.save(pedido);
    }

    public Pedido buscarPedidoPorId(Long id) {
        return pedidoRepository.findById(id).orElseThrow(() -> new IllegalStateException("Pedido não encontrado com o ID: " + id));
    }

    public List<Pedido> buscarTodosPedidos() {
        return pedidoRepository.findAll();
    }

    public void deletarPedido(Long id) {
        if (!pedidoRepository.existsById(id)) {
            throw new IllegalStateException("Não é possível deletar. Pedido não encontrado.");
        }
        pedidoRepository.deleteById(id);
    }
}