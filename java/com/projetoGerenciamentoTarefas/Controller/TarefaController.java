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

import com.projetoGerenciamentoTarefas.Entity.Tarefa;
import com.projetoGerenciamentoTarefas.Service.TarefaService;

@RestController
@RequestMapping("/tarefa")
public class TarefaController {

	@Autowired
	private TarefaService tarefaService;

	public TarefaController(TarefaService tarefaService) {
		this.tarefaService = tarefaService;
	}

	@GetMapping("/{id}")
	public ResponseEntity<Tarefa> buscarTarefasId(@PathVariable Long id) {
		Tarefa tarefa = tarefaService.buscarTarefasPorId(id);
		if (tarefa != null) {
			return ResponseEntity.ok(tarefa);
		} else {
			return ResponseEntity.notFound().build();
		}
	}

	@GetMapping("/")
	public ResponseEntity<List<Tarefa>> buscarTodasTarefas() {
		List<Tarefa> tarefas = tarefaService.buscarTodasTarefas();
		return ResponseEntity.ok(tarefas);
	}

	@PostMapping("/")
	public ResponseEntity<Tarefa> salvarTarefa(@RequestBody Tarefa tarefa) {
		Tarefa salvarTarefa = tarefaService.salvarTarefa(tarefa);
		return ResponseEntity.status(HttpStatus.CREATED).body(salvarTarefa);
	}

	@PutMapping("/{id}")
	public ResponseEntity<Tarefa> alterarTarefa(@PathVariable Long id, @RequestBody Tarefa tarefa) {
		Tarefa atualizarTarefa = tarefaService.atualizarTarefa(id, tarefa);
		if (atualizarTarefa != null) {
			return ResponseEntity.ok(atualizarTarefa);
		} else {
			return ResponseEntity.notFound().build();
		}
	}

	@DeleteMapping("/{id}")
	public ResponseEntity<Tarefa> apagarTarefa(@PathVariable Long id) {
		boolean apagarTarefa = tarefaService.apagarTarefa(id);
		if (apagarTarefa) {
			return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
		} else {
			return ResponseEntity.notFound().build();
		}
	}
}