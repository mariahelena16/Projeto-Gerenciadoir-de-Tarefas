package com.projetoGerenciamentoTarefas.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.projetoGerenciamentoTarefas.Entity.ItemExcecucao;

@Repository
public interface ItemExcecucaoRepository extends JpaRepository<ItemExcecucao, Long> {}
