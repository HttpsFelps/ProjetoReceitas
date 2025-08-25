package com.fatec.gerador_receitas.gerador_receitas.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.fatec.gerador_receitas.gerador_receitas.model.Receita;
import com.fatec.gerador_receitas.gerador_receitas.repository.ReceitaRepository;

@Service
public class ReceitaService {
	private final ReceitaRepository repR;
	
	public ReceitaService(ReceitaRepository repR) {
		this.repR = repR;
	}
	
	public Receita salvar(Receita receita) {
		return repR.save(receita);
	}
	
	public List<Receita> findAll() {
		return repR.findAll();
	}
}
