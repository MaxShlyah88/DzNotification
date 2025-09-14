package org.example;

import java.time.LocalDateTime;

public class SmsNotification extends Notification {

    public SmsNotification(String phoneNumber) {
        super(phoneNumber);
    }

    @Override
    protected void validateRecipient(String phoneNumber) {
        if (phoneNumber == null || !phoneNumber.matches("\\d{10,15}")) {
            throw new IllegalArgumentException("Invalid phone number: " + phoneNumber);
        }
    }

    @Override
    public String describe() {
        return "SMS: +" + recipient;
    }

    @Override
    public boolean canSendNow() {
        int hour = LocalDateTime.now().getHour();
        return hour >= 8 && hour < 22; // С 8:00 до 22:00
    }

}