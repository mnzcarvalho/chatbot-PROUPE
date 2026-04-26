package chatbot.storage;

import chatbot.model.ChatMessage;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.TypeAdapter;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonWriter;

import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

public class FileStorage {
    private final Path filePath;
    private final Gson gson;

    public FileStorage(String filePath) {
        this.filePath = Path.of(filePath);
        this.gson = new GsonBuilder()
                .registerTypeAdapter(LocalDateTime.class, new LocalDateTimeAdapter())
                .setPrettyPrinting()
                .create();
    }

    public List<ChatMessage> loadMessages() throws IOException {
        if (!Files.exists(filePath)) {
            return new ArrayList<>();
        }

        try (FileReader reader = new FileReader(filePath.toFile())) {
            ChatMessage[] messages = gson.fromJson(reader, ChatMessage[].class);
            if (messages == null) {
                return new ArrayList<>();
            }
            return new ArrayList<>(List.of(messages));
        }
    }

    public void saveMessages(List<ChatMessage> messages) throws IOException {
        try (FileWriter writer = new FileWriter(filePath.toFile())) {
            gson.toJson(messages, writer);
        }
    }

    public void clearMessages() throws IOException {
        saveMessages(new ArrayList<>());
    }

    private static class LocalDateTimeAdapter extends TypeAdapter<LocalDateTime> {
        private final DateTimeFormatter formatter = DateTimeFormatter.ISO_LOCAL_DATE_TIME;

        @Override
        public void write(JsonWriter out, LocalDateTime value) throws IOException {
            if (value == null) {
                out.nullValue();
            } else {
                out.value(value.format(formatter));
            }
        }

        @Override
        public LocalDateTime read(JsonReader in) throws IOException {
            if (in.peek() == com.google.gson.stream.JsonToken.NULL) {
                in.nextNull();
                return null;
            }
            return LocalDateTime.parse(in.nextString(), formatter);
        }
    }
}