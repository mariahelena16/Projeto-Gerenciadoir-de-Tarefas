package com.projetoGerenciamentoTarefas.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.projetoGerenciamentoTarefas.Entity.ItemExcecucao;
import com.projetoGerenciamentoTarefas.Service.ItemExcecucaoService;

@RestController
@RequestMapping("/itemExcecucao")
public class ItemExcecucaoController {

	@Autowired
	private ItemExcecucaoService itemExcecucaoService;

	public ItemExcecucaoController(ItemExcecucaoService itemExcecucaoService) {
		this.itemExcecucaoService = itemExcecucaoService;
	}

	@GetMapping("/{id}")
	public ResponseEntity<ItemExcecucao> buscarItemExcecucaoId(@PathVariable Long id) {
		ItemExcecucao itemExcecucao = itemExcecucaoService.buscarItemExcecucaoPorId(id);
		if (itemExcecucao != null) {
			return ResponseEntity.ok(itemExcecucao);
		} else {
			return ResponseEntity.notFound().build();
		}
	}

	@GetMapping("/")
	public ResponseEntity<List<ItemExcecucao>> buscarTodosItensExcecucao() {
		List<ItemExcecucao> itens = itemExcecucaoService.buscarTodosItensExcecucao();
		return ResponseEntity.ok(itens);
	}

	@PostMapping("/")
	public ResponseEntity<ItemExcecucao> salvarItemExcecucao(@RequestBody ItemExcecucao itemExcecucao) {
		ItemExcecucao salvarItemExcecucao = itemExcecucaoService.salvarItemExcecucao(itemExcecucao);
		return ResponseEntity.status(HttpStatus.CREATED).body(salvarItemExcecucao);
	}

	@PutMapping("/{id}")
	public ResponseEntity<ItemExcecucao> alterarItemExcecucao(@PathVariable Long id,
			@RequestBody ItemExcecucao itemExcecucao) {
		ItemExcecucao atualizarItemExcecucao = itemExcecucaoService.atualizarItemExcecucao(id, itemExcecucao);
		if (atualizarItemExcecucao != null) {
			return ResponseEntity.ok(atualizarItemExcecucao);
		} else {
			return ResponseEntity.notFound().build();
		}
	}

	@DeleteMapping("/{id}")
	public ResponseEntity<ItemExcecucao> apagarItemExcecucao(@PathVariable Long id) {
		boolean apagarItemExcecucao = itemExcecucaoService.apagarItemExcecucao(id);
		if (apagarItemExcecucao) {
			return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
		} else {
			return ResponseEntity.notFound().build();
		}
	}
}