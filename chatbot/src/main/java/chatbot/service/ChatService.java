package chatbot.service;

import chatbot.api.GeminiClient;
import chatbot.model.ChatMessage;
import chatbot.storage.FileStorage;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Properties;

public class ChatService {
    private final GeminiClient geminiClient;
    private final FileStorage fileStorage;
    private final List<ChatMessage> conversationHistory;

    public ChatService(Properties config, String storagePath) {
        this.geminiClient = new GeminiClient(config);
        this.fileStorage = new FileStorage(storagePath);
        this.conversationHistory = new ArrayList<>();
    }

    public void loadHistory() throws IOException {
        conversationHistory.clear();
        conversationHistory.addAll(fileStorage.loadMessages());
    }

    public String sendMessage(String message) throws IOException, InterruptedException {
        conversationHistory.add(new ChatMessage("user", message));

        String response = geminiClient.sendMessage(message, conversationHistory);

        conversationHistory.add(new ChatMessage("model", response));

        fileStorage.saveMessages(conversationHistory);

        return response;
    }

    public void clearHistory() throws IOException {
        conversationHistory.clear();
        fileStorage.clearMessages();
    }

    public int getHistorySize() {
        return conversationHistory.size();
    }

    public static class QuotaExceededException extends Exception {
        public QuotaExceededException(String message) {
            super(message);
        }
    }
}