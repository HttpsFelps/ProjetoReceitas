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
        this.client = new Client(); // pega a chave da variável de ambiente
    }

    private String buildPrompt(List<String> ingredients) {
        StringJoiner j = new StringJoiner(", ");
        ingredients.forEach(i -> j.add(i.trim()));
        return "Você é um chef de cozinha. Crie UMA receita prática usando APENAS estes ingredientes se possível: " + j +
               "\nResponda em português com: Título, Ingredientes (com quantidades) e Modo de Preparo em passos.";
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
