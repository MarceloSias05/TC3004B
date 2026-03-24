package com.springboot.MyToDoList.infrastructure.telegram.commands;

import com.springboot.MyToDoList.application.dtos.TodoItemDTO;
import com.springboot.MyToDoList.application.services.TodoService;
import org.telegram.telegrambots.meta.api.objects.Update;

/**
 * Concrete Template Method implementation for completing a todo item.
 * <p>
 * Validates that the message contains a numeric todo ID,
 * marks the item as done, and returns confirmation.
 * </p>
 *
 * @see TodoCommand
 */
public class CompleteTodoCommand extends TodoCommand {

    private final TodoService todoService;

    /**
     * Constructs a CompleteTodoCommand with the given service.
     *
     * @param todoService the todo service for persistence
     */
    public CompleteTodoCommand(TodoService todoService) {
        this.todoService = todoService;
    }

    /** {@inheritDoc} */
    @Override
    protected boolean validate(Update update) {
        String text = update.getMessage().getText();
        if (text == null || text.trim().isEmpty()) {
            return false;
        }
        try {
            Long.parseLong(text.trim());
            return true;
        } catch (NumberFormatException e) {
            return false;
        }
    }

    /** {@inheritDoc} */
    @Override
    protected String process(Update update) {
        Long id = Long.parseLong(update.getMessage().getText().trim());
        TodoItemDTO completed = todoService.markDone(id);
        return "Todo #" + id + " marked as DONE: \"" + completed.getDescription() + "\"";
    }
}
