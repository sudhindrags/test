package com.ifmpmt.backend.service;

import jakarta.annotation.PreDestroy;
import org.springframework.stereotype.Service;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

@Service
public class NotificationService {
    private final ExecutorService pool = Executors.newFixedThreadPool(4);

    public void sendTaskNotification(String toEmail, String subject, String body) {
        pool.submit(() -> {
            // simulate sending email: just log to stdout
            System.out.println("[Notification] To: " + toEmail + " | Subject: " + subject + " | Body: " + body);
            try { Thread.sleep(300); } catch (InterruptedException ignored) {}
        });
    }

    @PreDestroy
    public void shutdown() {
        pool.shutdown();
        try {
            if (!pool.awaitTermination(2, TimeUnit.SECONDS)) pool.shutdownNow();
        } catch (InterruptedException e) {
            pool.shutdownNow();
        }
    }
}
