package com.trabalho.BaoziStore.service;

import java.time.LocalDate;
import java.util.List;

import org.springframework.stereotype.Service;

import com.trabalho.BaoziStore.model.Cliente;
import com.trabalho.BaoziStore.repository.ClienteRepository;

@Service
public class ClienteService {

    private final ClienteRepository clienteRepository;

    public ClienteService(ClienteRepository clienteRepository) {
        this.clienteRepository = clienteRepository;
    }

    public Cliente criarCliente(Cliente cliente) {

        if (cliente.getNome() == null || cliente.getNome().isEmpty()) {
            throw new IllegalStateException("O nome do cliente não pode ser nulo ou vazio.");
        }

        if (cliente.getClienteDesde() == null) {
            cliente.setClienteDesde(LocalDate.now());
        }

        return clienteRepository.save(cliente);
    }

    public Cliente buscarClientePorId(Long id) {
        return clienteRepository.findById(id).orElseThrow(() -> new IllegalStateException("Cliente não encontrado com o ID: " + id));
    } 

    public List<Cliente> buscarTodosClientes() {
        return clienteRepository.findAll();
    }

    public void deletarCliente(Long id) {
        if (!clienteRepository.existsById(id)) {
            throw new IllegalStateException("Não é possível deletar. Cliente não encontrado.");
        }
        clienteRepository.deleteById(id);
    }
}
