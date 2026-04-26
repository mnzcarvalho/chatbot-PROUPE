package chatbot.service;

import chatbot.api.GeminiClient;
import chatbot.api.SerperClient;
import chatbot.model.ChatMessage;
import chatbot.storage.FileStorage;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Properties;

public class ChatService {
    private final GeminiClient geminiClient;
    private final SerperClient serperClient;
    private final FileStorage fileStorage;
    private final List<ChatMessage> conversationHistory;

    public ChatService(Properties config, String storagePath) {
        this.geminiClient = new GeminiClient(config);
        this.serperClient = new SerperClient(config);
        this.fileStorage = new FileStorage(storagePath);
        this.conversationHistory = new ArrayList<>();
    }

    public void loadHistory() throws IOException {
        conversationHistory.clear();
        conversationHistory.addAll(fileStorage.loadMessages());
    }

    public String sendMessage(String message) throws IOException, InterruptedException {
        conversationHistory.add(new ChatMessage("user", message));

        Thread.sleep(2000);

        String searchResults = serperClient.search(message + " Arcoverde");

        String promptWithContext = """
            Você é um assistente virtual de atendimento ao cidadão de Arcoverde, Pernambuco, Brasil.
            Use as informações de busca abaixo para responder a pergunta do usuário.
            Se as informações da busca forem relevantes, incorpore-as na sua resposta.
            Se não houver informações relevantes, responda com base no seu conhecimento.

            Informações da busca:
            %s

            Pergunta do usuário: %s
            """.formatted(searchResults, message);

        String response = geminiClient.sendMessage(promptWithContext, conversationHistory);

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