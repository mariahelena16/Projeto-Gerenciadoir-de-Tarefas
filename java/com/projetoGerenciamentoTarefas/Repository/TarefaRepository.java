package com.projetoGerenciamentoTarefas.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.projetoGerenciamentoTarefas.Entity.Tarefa;

@Repository
public interface TarefaRepository extends JpaRepository<Tarefa, Long> {}
