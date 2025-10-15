package com.chatbot.chatbotspringboot.model;

import lombok.Data;

@Data
public class WebhookRequest {
    private QueryResult queryResult;
    private String responseId;
}
