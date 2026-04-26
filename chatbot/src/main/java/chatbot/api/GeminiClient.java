package chatbot.api;

import chatbot.model.ChatMessage;
import chatbot.model.GeminiRequest;
import chatbot.model.GeminiResponse;
import com.google.gson.Gson;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.ArrayList;
import java.util.List;
import java.util.Properties;

public class GeminiClient {
    private final String apiKey;
    private final String model;
    private final String apiUrl;
    private final HttpClient httpClient;
    private final Gson gson;

    public GeminiClient(Properties config) {
        this.apiKey = config.getProperty("api.key");
        this.model = config.getProperty("model", "gemini-2.0-flash");
        this.apiUrl = "https://generativelanguage.googleapis.com/v1beta/models/" + model + ":generateContent?key=" + apiKey;
        this.httpClient = HttpClient.newHttpClient();
        this.gson = new Gson();
    }

    public String sendMessage(String userMessage, List<ChatMessage> history) throws IOException, InterruptedException {
        List<GeminiRequest.Content> contents = new ArrayList<>();

        for (ChatMessage msg : history) {
            contents.add(new GeminiRequest.Content(List.of(new GeminiRequest.Part(msg.getContent()))));
        }

        contents.add(new GeminiRequest.Content(List.of(new GeminiRequest.Part(userMessage))));

        GeminiRequest request = new GeminiRequest(contents);
        String jsonBody = gson.toJson(request);

        HttpRequest httpRequest = HttpRequest.newBuilder()
                .uri(URI.create(apiUrl))
                .header("Content-Type", "application/json")
                .POST(HttpRequest.BodyPublishers.ofString(jsonBody))
                .build();

        HttpResponse<String> response = httpClient.send(httpRequest, HttpResponse.BodyHandlers.ofString());

        if (response.statusCode() != 200) {
            throw new IOException("API call failed with status " + response.statusCode() + ": " + response.body());
        }

        GeminiResponse geminiResponse = gson.fromJson(response.body(), GeminiResponse.class);
        return geminiResponse.getText();
    }
}