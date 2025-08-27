package com.fatec.gerador_receitas.gerador_receitas.service;

import java.util.List;
import java.util.StringJoiner;

import org.springframework.stereotype.Service;

import com.google.api.client.util.Value;
import com.google.genai.Client;
import com.google.genai.types.GenerateContentResponse;

import jakarta.annotation.PostConstruct;
@Service
public class GeminiService {

    private Client client;

    @Value("${app.gemini.model}")
    private String model;


    @PostConstruct
    public void init() {
        this.client = new Client(); // chave da variável de ambiente
    }

    private String buildPrompt(List<String> ingredients) {
        StringJoiner j = new StringJoiner(", ");
        ingredients.forEach(i -> j.add(i.trim()));
        return "Você é um chef. Crie UMA receita prática usando APENAS os seguintes ingredientes: " + j +
               ". Se algum dos itens na lista não for um ingrediente de comida, responda APENAS 'Impossível gerar esta receita.' " +
               "Caso contrário, responda com o seguinte formato exato: " +
               "Nome da Receita: [NOME DA RECEITA]\n\n" +
               "Ingredientes: [LISTA DE INGREDIENTES COM QUANTIDADES]\n" +
               "Modo de Preparo: [PASSOS DO MODO DE PREPARO]";
    }

    public String suggest(List<String> ingredients) {
        String prompt = buildPrompt(ingredients);
        GenerateContentResponse resp = client.models.generateContent(
        	    "gemini-2.5-flash",
        	    prompt,
        	    null
        	);

        return resp.text();
    }
}
