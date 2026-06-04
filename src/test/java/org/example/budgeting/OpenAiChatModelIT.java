package org.example.budgeting;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.condition.EnabledIfEnvironmentVariable;
import org.springframework.ai.chat.model.ChatModel;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest
@EnabledIfEnvironmentVariable(named = "GROQ_API_KEY", matches = ".+")
public class OpenAiChatModelIT {

    @Autowired
    private ChatModel chatModel;

    @Test
    void should_receiveResponse_when_chatModelIsCalled() {
        // Executa a chamada para a API usando a interface genérica do Spring AI
        var response = chatModel.call("Gere um registro de budgeting, com descrição de gasto, valor e categoria.");

        // Validações do teste
        assertThat(response).isNotEmpty();

        // Print limpo apenas para você visualizar a resposta no console
        System.out.println("\n================ RESPOSTA RECEBIDA ================");
        System.out.println(response);
        System.out.println("===================================================\n");
    }
}