package com.springboot.MyToDoList.infrastructure.telegram;

import jakarta.annotation.PostConstruct;
import org.springframework.context.annotation.Configuration;
import org.telegram.telegrambots.meta.TelegramBotsApi;
import org.telegram.telegrambots.meta.exceptions.TelegramApiException;
import org.telegram.telegrambots.updatesreceivers.DefaultBotSession;

/**
 * Controller that registers the Telegram bot with the Telegram API
 * upon application startup.
 */
@Configuration
public class BotController {

    private final TelegramBotAdapter telegramBotAdapter;

    /**
     * Constructs the BotController.
     *
     * @param telegramBotAdapter the Telegram bot adapter to register
     */
    public BotController(TelegramBotAdapter telegramBotAdapter) {
        this.telegramBotAdapter = telegramBotAdapter;
    }

    /**
     * Registers the Telegram bot after the Spring context is initialized.
     * If the bot token is not configured, registration is skipped silently.
     */
    @PostConstruct
    public void registerBot() {
        try {
            TelegramBotsApi botsApi = new TelegramBotsApi(DefaultBotSession.class);
            botsApi.registerBot(telegramBotAdapter);
            System.out.println("✅ Telegram Bot registered successfully!");
        } catch (TelegramApiException e) {
            System.err.println("⚠️ Could not register Telegram Bot: " + e.getMessage());
            System.err.println("   The REST API will still work without the bot.");
        }
    }
}
