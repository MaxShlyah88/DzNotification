package org.example;

public class EmailNotification extends Notification {

    public EmailNotification(String email) {
        super(email);
    }

    @Override
    protected void validateRecipient(String email) {
        if (email == null || !email.contains("@")) {
            throw new IllegalArgumentException("Invalid email address: " + email);
        }
    }

    @Override
    public String describe() {
        return "Email: " + recipient;
    }

    @Override
    public boolean canSendNow() {
        return true; // Email доступен всегда
    }

}