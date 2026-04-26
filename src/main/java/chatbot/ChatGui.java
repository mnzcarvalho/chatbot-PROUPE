package chatbot;

import chatbot.service.ChatService;
import chatbot.ui.ChatFrame;

import javax.swing.*;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class ChatGui {
    private static final String CONFIG_PATH = "config.properties";
    private static final String DATA_PATH = "data/conversation.json";

    public static void main(String[] args) {
        System.out.println("===========================================");
        System.out.println("  Chatbot de Atendimento ao Cidadão");
        System.out.println("  Arcoverde - Versão GUI");
        System.out.println("===========================================");

        try {
            Properties config = loadConfig();
            ChatService chatService = new ChatService(config, DATA_PATH);

            chatService.loadHistory();
            System.out.println("Histórico carregado (" + chatService.getHistorySize() + " mensagens)");
            System.out.println("Iniciando interface gráfica...\n");

            SwingUtilities.invokeLater(() -> {
                ChatFrame frame = new ChatFrame(chatService);
                frame.setVisible(true);
            });

        } catch (IOException e) {
            JOptionPane.showMessageDialog(null,
                "Erro ao carregar configuração: " + e.getMessage(),
                "Erro",
                JOptionPane.ERROR_MESSAGE);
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

        if (config.getProperty("serper.key") == null || config.getProperty("serper.key").isEmpty()) {
            throw new IOException("Serper key não encontrada no config.properties");
        }

        return config;
    }
}