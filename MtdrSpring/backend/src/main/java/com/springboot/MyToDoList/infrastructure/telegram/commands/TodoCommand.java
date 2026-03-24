package com.springboot.MyToDoList.infrastructure.telegram.commands;

import org.telegram.telegrambots.meta.api.objects.Update;

/**
 * Template Method Pattern (Behavioral) — abstract class for Telegram bot commands.
 * <p>
 * Defines the skeleton of the command execution algorithm:
 * {@code validate() → process() → notify()}.
 * Subclasses implement the specific steps.
 * </p>
 *
 * @see AddTodoCommand
 * @see DeleteTodoCommand
 * @see CompleteTodoCommand
 */
public abstract class TodoCommand {

    /**
     * Template method that executes the command in a fixed sequence:
     * validate, process, then notify.
     *
     * @param update the Telegram update containing the user message
     * @return the response message to send back to the user
     */
    public final String execute(Update update) {
        if (!validate(update)) {
            return "❌ Invalid input. Please try again.";
        }
        String result = process(update);
        return notify(result);
    }

    /**
     * Validates the input from the Telegram update.
     *
     * @param update the Telegram update
     * @return true if the input is valid, false otherwise
     */
    protected abstract boolean validate(Update update);

    /**
     * Processes the command logic (e.g., add, delete, complete a todo).
     *
     * @param update the Telegram update
     * @return a result message describing the outcome
     */
    protected abstract String process(Update update);

    /**
     * Formats and returns the notification message to send to the user.
     * Default implementation returns the result as-is.
     *
     * @param result the result from the process step
     * @return the formatted message
     */
    protected String notify(String result) {
        return "✅ " + result;
    }
}
