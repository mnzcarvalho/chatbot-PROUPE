package chatbot.api;

import chatbot.model.SearchRequest;
import chatbot.model.SearchResponse;
import com.google.gson.Gson;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.Properties;

public class SerperClient {
    private final String apiKey;
    private final String apiUrl;
    private final HttpClient httpClient;
    private final Gson gson;

    public SerperClient(Properties config) {
        this.apiKey = config.getProperty("serper.key");
        this.apiUrl = "https://google.serper.dev/search";
        this.httpClient = HttpClient.newHttpClient();
        this.gson = new Gson();
    }

    public String search(String query) throws IOException, InterruptedException {
        SearchRequest request = new SearchRequest(query);
        String jsonBody = gson.toJson(request);

        HttpRequest httpRequest = HttpRequest.newBuilder()
                .uri(URI.create(apiUrl))
                .header("Content-Type", "application/json")
                .header("X-API-KEY", apiKey)
                .POST(HttpRequest.BodyPublishers.ofString(jsonBody))
                .build();

        HttpResponse<String> response = httpClient.send(httpRequest, HttpResponse.BodyHandlers.ofString());

        if (response.statusCode() != 200) {
            throw new IOException("Search failed with status " + response.statusCode() + ": " + response.body());
        }

        SearchResponse searchResponse = gson.fromJson(response.body(), SearchResponse.class);
        return searchResponse.getFormattedResults();
    }
}