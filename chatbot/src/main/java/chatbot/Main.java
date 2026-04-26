package chatbot;

import chatbot.service.ChatService;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;
import java.util.Scanner;

public class Main {
    private static final String CONFIG_PATH = "chatbot/config.properties";
    private static final String DATA_PATH = "chatbot/data/conversation.json";

    public static void main(String[] args) {
        System.out.println("===========================================");
        System.out.println("  Chatbot de Atendimento ao Cidadão");
        System.out.println("  Arcoverde - Serviços Públicos");
        System.out.println("===========================================");
        System.out.println();

        try {
            Properties config = loadConfig();
            ChatService chatService = new ChatService(config, DATA_PATH);

            chatService.loadHistory();
            System.out.println("Histórico carregado (" + chatService.getHistorySize() + " mensagens)");
            System.out.println();

            System.out.println("Olá! Sou o assistente virtual de Arcoverde.");
            System.out.println("Posso ajudar com dúvidas sobre serviços públicos da cidade.");
            System.out.println("Digite 'sair' para encerrar ou 'limpar' para apagAR o histórico.");
            System.out.println();

            Scanner scanner = new Scanner(System.in);

            while (true) {
                System.out.print("Você: ");
                String input = scanner.nextLine().trim();

                if (input.isEmpty()) {
                    continue;
                }

                if (input.equalsIgnoreCase("sair")) {
                    System.out.println("\nEncerrando... Histórico salvo.");
                    break;
                }

                if (input.equalsIgnoreCase("limpar")) {
                    chatService.clearHistory();
                    System.out.println("Histórico limpo.");
                    System.out.println();
                    continue;
                }

                System.out.print("Chatbot: ");

                try {
                    String response = chatService.sendMessage(input);
                    System.out.println(response);
                    System.out.println();
                } catch (IOException e) {
                    String msg = e.getMessage();
                    if (msg.contains("429") || msg.contains("RESOURCE_EXHAUSTED") || msg.contains("Quota")) {
                        System.out.println("❌ Tokens da API esgotados. Por favor, tente novamente mais tarde.");
                    } else {
                        System.out.println("Erro de conexão: " + msg);
                    }
                    System.out.println();
                } catch (Exception e) {
                    System.out.println("Erro ao processar mensagem: " + e.getMessage());
                    System.out.println();
                }
            }

        } catch (IOException e) {
            System.out.println("Erro ao carregar configuração: " + e.getMessage());
            System.exit(1);
        }
    }

    private static Properties loadConfig() throws IOException {
        Properties config = new Properties();
        try (FileInputStream fis = new FileInputStream(CONFIG_PATH)) {
            config.load(fis);
        }

        if (config.getProperty("api.key") == null || config.getProperty("api.key").isEmpty()) {
            throw new IOException("API key não encontrada no config.properties");
        }

        return config;
    }
}