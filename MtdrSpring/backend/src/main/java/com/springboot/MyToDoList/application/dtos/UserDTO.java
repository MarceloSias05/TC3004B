package com.springboot.MyToDoList.application.dtos;

import jakarta.validation.constraints.NotBlank;

/**
 * Data Transfer Object for User.
 * <p>
 * Used to transfer user data between layers.
 * </p>
 */
public class UserDTO {

    private Long id;

    /** The user's display name. */
    @NotBlank(message = "Username must not be blank")
    private String username;

    /** The Telegram chat ID. */
    private Long chatId;

    /** Default constructor. */
    public UserDTO() {}

    /**
     * Constructs a UserDTO with all fields.
     *
     * @param id       the user ID
     * @param username the display name
     * @param chatId   the Telegram chat ID
     */
    public UserDTO(Long id, String username, Long chatId) {
        this.id = id;
        this.username = username;
        this.chatId = chatId;
    }

    // ─── Getters & Setters ───────────────────────────────────────────

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }

    public Long getChatId() { return chatId; }
    public void setChatId(Long chatId) { this.chatId = chatId; }
}
