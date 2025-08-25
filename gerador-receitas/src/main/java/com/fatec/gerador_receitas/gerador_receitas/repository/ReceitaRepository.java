package com.fatec.gerador_receitas.gerador_receitas.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.fatec.gerador_receitas.gerador_receitas.model.Receita;

public interface ReceitaRepository extends JpaRepository<Receita, Long>{}
