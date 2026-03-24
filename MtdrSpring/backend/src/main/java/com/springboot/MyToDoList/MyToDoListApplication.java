package com.springboot.MyToDoList;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Main entry point for the My Todo List Spring Boot application.
 * <p>
 * This application provides a REST API for managing todo items,
 * along with a Telegram bot interface for user interaction.
 * </p>
 *
 * @author TC3004B Team
 */
@SpringBootApplication
@org.springframework.boot.context.properties.EnableConfigurationProperties(com.springboot.MyToDoList.infrastructure.config.BotConfig.class)
public class MyToDoListApplication {

    /**
     * Starts the Spring Boot application.
     *
     * @param args command-line arguments
     */
    public static void main(String[] args) {
        SpringApplication.run(MyToDoListApplication.class, args);
    }
}
