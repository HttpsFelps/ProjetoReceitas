package com.fatec.gerador_receitas.gerador_receitas.controller;

import java.util.List;
import java.util.Map;
import java.util.Optional;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

import com.fatec.gerador_receitas.gerador_receitas.dto.SolicitarReceitaDTO;
import com.fatec.gerador_receitas.gerador_receitas.model.Receita;
import com.fatec.gerador_receitas.gerador_receitas.repository.ReceitaRepository;
import com.fatec.gerador_receitas.gerador_receitas.service.GeminiService;
import com.fatec.gerador_receitas.gerador_receitas.service.ReceitaService;

@RestController
@RequestMapping("/api/receitas")
public class ReceitaController {
	private final GeminiService servG;
	private final ReceitaService servR;
	private final ReceitaRepository repR;
	
	public ReceitaController(GeminiService servG, ReceitaService servR, ReceitaRepository repR) {
		super();
		this.servG = servG;
		this.servR = servR;
		this.repR = repR;
	}
	
	@GetMapping
	public ResponseEntity<List<Receita>> listarTodos(){
		return ResponseEntity.ok(servR.findAll());
	}
	
	@DeleteMapping("/{id}")
	public ResponseEntity<?> removerAvaliacao(@PathVariable Long id) {
		Optional<Receita> op = repR.findById(id);
		
		if(op.isPresent()) {
			Receita receita = op.get();
			repR.deleteById(id);
			return ResponseEntity.ok(receita);
		} else {
			return ResponseEntity.status(HttpStatus.NOT_FOUND).body(Map.of("Erro", "Nenhuma receita encontrada"));
		}
	}
	@GetMapping(value = "/{id}")
	public Receita retornaReceita(@PathVariable Long id) {
		Optional<Receita> op = repR.findById(id);
		if (op.isPresent()) {
			return op.get();
		} else {
			throw new ResponseStatusException(HttpStatus.NOT_FOUND);
		}
	}
	
	@PostMapping
	public ResponseEntity<Receita> criarReceita(@RequestBody SolicitarReceitaDTO solicitar){
		String texto = servG.suggest(solicitar.getIngredientes());
		String titulo = "Receita com: "+String.join(", ", solicitar.getIngredientes());
		Receita salva = servR.salvar(new Receita(null, titulo, texto));
		return ResponseEntity.ok(salva);
	}
}
