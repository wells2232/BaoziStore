package com.trabalho.BaoziStore.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.trabalho.BaoziStore.model.Cliente;

public interface ClienteRepository extends JpaRepository<Cliente, Long> { }