package com.claude.aiagent.service;

import com.anthropic.client.AnthropicClient;
import com.anthropic.client.okhttp.AnthropicOkHttpClient;
import com.anthropic.models.messages.Message;
import com.anthropic.models.messages.MessageCreateParams;
import com.anthropic.models.messages.Model;
import org.springframework.stereotype.Service;

@Service
public class ClaudeService {
    AnthropicClient client = AnthropicOkHttpClient.fromEnv();

    MessageCreateParams params = MessageCreateParams.builder()
            .maxTokens(1024L)
            .addUserMessage("Hello, Claude!")
            .model(Model.CLAUDE_OPUS_5_6) // Or Model.CLAUDE_SONNET_5_6
            .build();

    public void printMessageContent() {
        Message message = client.messages().create(params);
        System.out.println(message.content());
    }
}
