package com.trabalho.BaoziStore.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.trabalho.BaoziStore.model.Produto;

public interface ProdutoRepository extends JpaRepository<Produto, Long> { }