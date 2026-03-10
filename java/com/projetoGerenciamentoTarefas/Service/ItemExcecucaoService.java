package com.projetoGerenciamentoTarefas.Service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.projetoGerenciamentoTarefas.Entity.ItemExcecucao;
import com.projetoGerenciamentoTarefas.Repository.ItemExcecucaoRepository;

@Service
public class ItemExcecucaoService {

	final private ItemExcecucaoRepository itemExcecucaoRepository;

	public ItemExcecucaoService(ItemExcecucaoRepository itemExcecucaoRepository) {
		this.itemExcecucaoRepository = itemExcecucaoRepository;
	}

	public List<ItemExcecucao> buscarTodosItensExcecucao() {
		return itemExcecucaoRepository.findAll();
	}

	public ItemExcecucao buscarItemExcecucaoPorId(Long id) {
		Optional<ItemExcecucao> itemExcecucao = itemExcecucaoRepository.findById(id);
		return itemExcecucao.orElse(null);
	}

	public ItemExcecucao salvarItemExcecucao(ItemExcecucao atItemExcecucao) {
		return itemExcecucaoRepository.save(atItemExcecucao);
	}

	public ItemExcecucao atualizarItemExcecucao(Long id, ItemExcecucao atItemExcecucao) {
		Optional<ItemExcecucao> exeItemExcecucao = itemExcecucaoRepository.findById(id);
		if (exeItemExcecucao.isPresent()) {
			atItemExcecucao.setId(id);
			return itemExcecucaoRepository.save(atItemExcecucao);
		} else {
			return null;
		}
	}

	public Boolean apagarItemExcecucao(Long id) {
		Optional<ItemExcecucao> exeItemExcecucao = itemExcecucaoRepository.findById(id);
		if (exeItemExcecucao.isPresent()) {
			itemExcecucaoRepository.deleteById(id);
			return true;
		}
		return false;
	}
}