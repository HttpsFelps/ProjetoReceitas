package com.fatec.gerador_receitas.gerador_receitas.dto;

import java.util.List;

public class SolicitarReceitaDTO {
	private List<String> ingredientes;

	public List<String> getIngredientes() {
		return ingredientes;
	}

	public void setIngredientes(List<String> ingredientes) {
		this.ingredientes = ingredientes;
	}
}
