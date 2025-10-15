package com.chatbot.chatbotspringboot.model;

import lombok.Data;

import java.util.Map;

@Data
public class QueryResult {
    private String queryText;
    private Intent intent;
    private Map<String, Object> parameters;
    }