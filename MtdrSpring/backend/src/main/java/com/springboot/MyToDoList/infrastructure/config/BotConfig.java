package com.springboot.MyToDoList.infrastructure.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Configuration;

/**
 * Configuration class for Telegram Bot properties.
 * <p>
 * Reads the bot token and name from application.properties.
 * </p>
 */
@org.springframework.boot.context.properties.ConfigurationProperties(prefix = "telegram.bot")
public class BotConfig {

    private String token;
    private String name;

    public String getToken() {
        return token;
    }

    public void setToken(String token) {
        this.token = token;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}
