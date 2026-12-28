package com.claude.aiagent;

import com.claude.aiagent.util.NotificationService;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;
import com.claude.aiagent.service.ClaudeService;
import org.springframework.scheduling.annotation.EnableAsync;
import org.springframework.scheduling.annotation.EnableScheduling;

@SpringBootApplication
@EnableScheduling
@EnableAsync
public class AiagentApplication {

	public static void main(String[] args) {
		ApplicationContext context = SpringApplication.run(AiagentApplication.class, args);
		// Get the ClaudeService bean and call its method
		ClaudeService claudeService = context.getBean(ClaudeService.class);
		claudeService.printMessageContent();
//		SpringApplication.run(AiagentApplication.class, args);
		NotificationService ns = context.getBean(NotificationService.class);
		ns.sendEmailAsync("suchitalla@gmail.com");

	}

}
