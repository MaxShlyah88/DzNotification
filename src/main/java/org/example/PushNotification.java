package org.example;

import java.util.HashSet;
import java.util.Set;

public class PushNotification extends Notification {
    private static final Set<String> onlineUsers = new HashSet<>();

    public PushNotification(String deviceId) {
        super(deviceId);
    }

    @Override
    protected void validateRecipient(String deviceId) {
        if (deviceId == null || deviceId.length() < 8) {
            throw new IllegalArgumentException("Invalid device ID: " + deviceId);
        }
    }

    @Override
    public String describe() {
        return "Push: device " + recipient;
    }

    @Override
    public boolean canSendNow() {
        return onlineUsers.contains(recipient); // Доступно только если пользователь онлайн
    }

    // Методы для управления онлайн-статусом
    public static void setUserOnline(String deviceId) {
        onlineUsers.add(deviceId);
    }

    public static void setUserOffline(String deviceId) {
        onlineUsers.remove(deviceId);
    }

    public static boolean isUserOnline(String deviceId) {
        return onlineUsers.contains(deviceId);
    }

}