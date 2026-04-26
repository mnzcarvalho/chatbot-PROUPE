package chatbot.api;

import chatbot.model.ChatMessage;
import chatbot.model.DeepSeekRequest;
import chatbot.model.DeepSeekResponse;
import com.google.gson.Gson;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.ArrayList;
import java.util.List;
import java.util.Properties;

public class DeepSeekClient {
    private final String apiKey;
    private final String model;
    private final String baseUrl;
    private final String apiUrl;
    private final HttpClient httpClient;
    private final Gson gson;

    public DeepSeekClient(Properties config) {
        this.apiKey = config.getProperty("api.key");
        this.model = config.getProperty("model", "deepseek-chat");
        this.baseUrl = config.getProperty("base.url", "https://api.deepseek.com");
        this.apiUrl = baseUrl + "/v1/chat/completions";
        this.httpClient = HttpClient.newHttpClient();
        this.gson = new Gson();
    }

    public String sendMessage(String userMessage, List<ChatMessage> history) throws IOException, InterruptedException {
        List<DeepSeekRequest.Message> messages = new ArrayList<>();

        for (ChatMessage msg : history) {
            String role = "user".equals(msg.getRole()) ? "user" : "assistant";
            messages.add(new DeepSeekRequest.Message(role, msg.getContent()));
        }

        messages.add(new DeepSeekRequest.Message("user", userMessage));

        DeepSeekRequest request = new DeepSeekRequest(model, messages);
        String jsonBody = gson.toJson(request);

        HttpRequest httpRequest = HttpRequest.newBuilder()
                .uri(URI.create(apiUrl))
                .header("Content-Type", "application/json")
                .header("Authorization", "Bearer " + apiKey)
                .POST(HttpRequest.BodyPublishers.ofString(jsonBody))
                .build();

        HttpResponse<String> response = httpClient.send(httpRequest, HttpResponse.BodyHandlers.ofString());

        if (response.statusCode() != 200) {
            throw new IOException("API call failed with status " + response.statusCode() + ": " + response.body());
        }

        DeepSeekResponse deepSeekResponse = gson.fromJson(response.body(), DeepSeekResponse.class);
        return deepSeekResponse.getText();
    }
}