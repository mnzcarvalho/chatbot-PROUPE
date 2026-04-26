package chatbot.ui;

import chatbot.model.ChatMessage;
import chatbot.service.ChatService;

import javax.swing.*;
import java.awt.*;
import java.awt.event.KeyEvent;
import java.io.IOException;
import java.util.List;

public class ChatFrame extends JFrame {
    private JTextArea chatArea;
    private JTextField inputField;
    private JButton sendButton;
    private JButton clearButton;
    private JLabel statusLabel;
    private ChatService chatService;
    private boolean isProcessing;

    public ChatFrame(ChatService chatService) {
        this.chatService = chatService;

        setTitle("Chatbot Arcoverde - Serviços Públicos");
        setSize(500, 450);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        initComponents();
        loadHistory();
    }

    private void initComponents() {
        setLayout(new BorderLayout(10, 10));

        JPanel titlePanel = new JPanel();
        titlePanel.setBackground(new Color(51, 122, 183));
        titlePanel.setPreferredSize(new Dimension(500, 50));

        JLabel title = new JLabel("Chatbot de Atendimento ao Cidadão");
        title.setFont(new Font("Arial", Font.BOLD, 18));
        title.setForeground(Color.WHITE);
        titlePanel.add(title);

        add(titlePanel, BorderLayout.NORTH);

        chatArea = new JTextArea();
        chatArea.setEditable(false);
        chatArea.setFont(new Font("Arial", Font.PLAIN, 14));
        chatArea.setLineWrap(true);
        chatArea.setWrapStyleWord(true);
        chatArea.setBackground(new Color(245, 245, 245));

        JScrollPane scrollPane = new JScrollPane(chatArea);
        scrollPane.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED);
        add(scrollPane, BorderLayout.CENTER);

        JPanel inputPanel = new JPanel(new BorderLayout(5, 5));
        inputPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        inputField = new JTextField();
        inputField.setFont(new Font("Arial", Font.PLAIN, 14));
        inputField.addActionListener(e -> sendMessage());

        sendButton = new JButton("Enviar");
        sendButton.setFont(new Font("Arial", Font.BOLD, 12));
        sendButton.setBackground(new Color(51, 122, 183));
        sendButton.setForeground(Color.WHITE);
        sendButton.setFocusPainted(false);
        sendButton.addActionListener(e -> sendMessage());

        clearButton = new JButton("Limpar");
        clearButton.setFont(new Font("Arial", Font.PLAIN, 12));
        clearButton.setBackground(new Color(220, 53, 69));
        clearButton.setForeground(Color.WHITE);
        clearButton.setFocusPainted(false);
        clearButton.addActionListener(e -> clearChat());

        JPanel buttonPanel = new JPanel(new GridLayout(2, 1, 5, 5));
        buttonPanel.add(sendButton);
        buttonPanel.add(clearButton);

        inputPanel.add(buttonPanel, BorderLayout.EAST);
        inputPanel.add(inputField, BorderLayout.CENTER);

        add(inputPanel, BorderLayout.SOUTH);

        statusLabel = new JLabel("Pronto");
        statusLabel.setFont(new Font("Arial", Font.ITALIC, 11));
        statusLabel.setForeground(Color.GRAY);
    }

    private void loadHistory() {
        appendMessage("系统", "Olá! Sou o assistente virtual de Arcoverde.");
        appendMessage("系统", "Posso ajudar com dúvidas sobre serviços públicos da cidade.");
        appendMessage("系统", "Digite sua pergunta e pressione Enviar.\n");
    }

    private void sendMessage() {
        if (isProcessing) {
            return;
        }

        String message = inputField.getText().trim();
        if (message.isEmpty()) {
            return;
        }

        inputField.setText("");
        appendMessage("Você", message);

        isProcessing = true;
        sendButton.setEnabled(false);
        setStatus("Carregando...");

        new Thread(() -> {
            try {
                Thread.sleep(2000);

                String response = chatService.sendMessage(message);

                SwingUtilities.invokeLater(() -> {
                    appendMessage("Chatbot", response);
                    isProcessing = false;
                    sendButton.setEnabled(true);
                    setStatus("Pronto");
                });
            } catch (IOException | InterruptedException e) {
                SwingUtilities.invokeLater(() -> {
                    appendMessage("Erro", "❌ " + e.getMessage());
                    isProcessing = false;
                    sendButton.setEnabled(true);
                    setStatus("Erro occurred");
                });
            }
        }).start();
    }

    private void clearChat() {
        chatArea.setText("");
        try {
            chatService.clearHistory();
            loadHistory();
            setStatus("Histórico limpo");
        } catch (IOException e) {
            appendMessage("Erro", "Erro ao limpar histórico: " + e.getMessage());
        }
    }

    private void appendMessage(String sender, String message) {
        chatArea.append(sender + ": " + message + "\n\n");
        chatArea.setCaretPosition(chatArea.getText().length());
    }

    private void setStatus(String status) {
        statusLabel.setText(status);
    }
}