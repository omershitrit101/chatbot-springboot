package com.chatbot.chatbotspringboot.controller;
import com.chatbot.chatbotspringboot.model.WebhookRequest;
import org.springframework.web.bind.annotation.*;
import java.util.*;

@RestController
@RequestMapping("/webhook")
public class DialogflowWebhookController {

    @PostMapping
    public Map<String, Object> handleWebhook(@RequestBody WebhookRequest request) {
        String intentName = request.getQueryResult().getIntent().getDisplayName();
        Map<String, Object> parameters = request.getQueryResult().getParameters();

        String responseText;

        // Handle response based on the recognized intent from Dialogflow
        switch (intentName) {
            case "SearchProductIntent":
                String product = (String) parameters.get("product");
                responseText = "I searched for the product: " + product + " on eBay (mock response)";
                break;

            case "WeatherIntent":
                String city = (String) parameters.get("geo-city");
                responseText = "The weather in " + city + " is sunny (mock response)";
                break;

            case "MovieIntent":
                String movie = (String) parameters.get("movie");
                responseText = "The movie " + movie + " has a rating of 8.5 on IMDb (mock response)";
                break;

            default:
                responseText = "Sorry, I didn’t understand your request. Please try again.";
        }

        // Constructing the response in the format expected by Dialogflow
        Map<String, Object> text = Map.of("text", List.of(responseText));
        Map<String, Object> message = Map.of("text", text);
        Map<String, Object> response = Map.of("fulfillmentMessages", List.of(message));

        return response;
    }
}
