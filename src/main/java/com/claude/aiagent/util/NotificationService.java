package com.claude.aiagent.util;

import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

@Service
public class NotificationService {
    @Async("taskExecutor")
    public void sendEmailAsync(String recipient) {
        // Executes in a separate thread without blocking the caller
        System.out.println("Sending email to " + recipient + " on " + Thread.currentThread().getName());
    }
}