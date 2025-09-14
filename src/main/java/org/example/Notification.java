package org.example;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public abstract class Notification {
    protected final String recipient;
    protected String lastStatus;
    protected final List<String> history;
    protected final Random random;

    private static final DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");

    public Notification(String recipient) {
        validateRecipient(recipient);
        this.recipient = recipient;
        this.lastStatus = "none";
        this.history = new ArrayList<>();
        this.random = new Random();
    }

    protected abstract void validateRecipient(String recipient);

    public void sendMessage(String message) {
        if (!canSendNow()) {
            throw new IllegalStateException("Cannot send notification now");
        }

        boolean success = random.nextDouble() >= 0.1; // 90% успеха
        String status = success ? "sent" : "failed";
        this.lastStatus = status;

        String timestamp = LocalDateTime.now().format(formatter);
        String historyEntry = String.format("[%s] %s: \"%s\"", timestamp, status, message);
        history.add(historyEntry);

        if (!success) {
            throw new RuntimeException("Failed to send message");
        }
    }

    public String getStatus() {
        return lastStatus;
    }

    public abstract String describe();

    public abstract boolean canSendNow();

    public String messageHistory() {
        return String.join("\n", history);
    }

    public String getRecipient() {
        return recipient;
    }

}