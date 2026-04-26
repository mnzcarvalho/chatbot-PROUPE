package chatbot.model;

import java.util.List;

public class DeepSeekResponse {
    private String id;
    private String object;
    private long created;
    private String model;
    private List<Choice> choices;
    private Usage usage;

    public String getText() {
        if (choices == null || choices.isEmpty()) {
            return "";
        }
        return choices.get(0).getMessage().getContent();
    }

    public static class Choice {
        private int index;
        private Message message;
        private String finish_reason;

        public Message getMessage() {
            return message;
        }

        public void setMessage(Message message) {
            this.message = message;
        }
    }

    public static class Message {
        private String role;
        private String content;

        public String getContent() {
            return content;
        }

        public void setContent(String content) {
            this.content = content;
        }
    }

    public static class Usage {
        private int prompt_tokens;
        private int completion_tokens;
        private int total_tokens;

        public int getTotal_tokens() {
            return total_tokens;
        }
    }
}