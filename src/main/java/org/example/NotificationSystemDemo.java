package org.example;

public class NotificationSystemDemo {
    public static void main(String[] args) {
        System.out.println("=== Система уведомлений ===\n");

        try {
            // Создаем уведомления
            EmailNotification email = new EmailNotification("user@example.com");
            SmsNotification sms = new SmsNotification("1234567890");
            PushNotification push = new PushNotification("ZX80B12345");

            // Устанавливаем пользователя онлайн для push-уведомлений
            PushNotification.setUserOnline("ZX80B12345");

            System.out.println(email.describe());
            System.out.println(sms.describe());
            System.out.println(push.describe());
            System.out.println();

            // Пытаемся отправить сообщения
            try {
                email.sendMessage("Hello");
                System.out.println("Email отправлен: " + email.getStatus());
            } catch (Exception e) {
                System.out.println("Email ошибка: " + e.getMessage());
            }

            try {
                if (sms.canSendNow()) {
                    sms.sendMessage("SMS text");
                    System.out.println("SMS отправлен: " + sms.getStatus());
                } else {
                    System.out.println("SMS отправка невозможна — вне допустимого времени");
                }
            } catch (Exception e) {
                System.out.println("SMS ошибка: " + e.getMessage());
            }

            try {
                if (push.canSendNow()) {
                    push.sendMessage("Ping");
                    System.out.println("Push отправлен: " + push.getStatus());
                } else {
                    System.out.println("Push отправка невозможна — пользователь оффлайн");
                }
            } catch (Exception e) {
                System.out.println("Push ошибка: " + e.getMessage());
            }

            System.out.println("\n=== История сообщений ===");
            System.out.println("Email:\n" + email.messageHistory());
            System.out.println("\nPush:\n" + push.messageHistory());

        } catch (IllegalArgumentException e) {
            System.out.println("Ошибка создания уведомления: " + e.getMessage());
        }

        // Тестирование валидации
        System.out.println("\n=== Тестирование валидации ===");
        try {
            new EmailNotification("invalid-email");
        } catch (IllegalArgumentException e) {
            System.out.println("Email validation: " + e.getMessage());
        }

        try {
            new SmsNotification("123");
        } catch (IllegalArgumentException e) {
            System.out.println("SMS validation: " + e.getMessage());
        }

        try {
            new PushNotification("short");
        } catch (IllegalArgumentException e) {
            System.out.println("Push validation: " + e.getMessage());
        }
    }

}