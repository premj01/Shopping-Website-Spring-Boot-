package com.ecomerse.ecomerse.services;

import com.ecomerse.ecomerse.model.Product;
import com.google.genai.Client;
import com.google.genai.types.GenerateContentResponse;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

import java.util.concurrent.CompletableFuture;

@Service
public class AiServiceTextGen {

    private final Client client;

    public AiServiceTextGen(Client client) {
        this.client = client;
    }

    public String promptInoutForAi(String prompt){
        System.out.println("Genereting in AI level 2");

        GenerateContentResponse response =  client.models.generateContent("gemini-2.5-flash",
                prompt,null );
        return  response.text();
    }
    @Async
    public CompletableFuture<String>askAIUsingProduct(Product product, String question) {
        String prompt = """
                Product info:
                %s
                
                Question:
                %s
                
                """.formatted(product, question);
        System.out.println("Genereting in AI level 1");
        return CompletableFuture.completedFuture(
                promptInoutForAi(prompt)
        );
    }
}

