package com.springboot.MyToDoList.infrastructure.telegram.commands;

import com.springboot.MyToDoList.application.services.TodoService;
import org.telegram.telegrambots.meta.api.objects.Update;

/**
 * Concrete Template Method implementation for deleting a todo item.
 * <p>
 * Validates that the message contains a numeric todo ID,
 * deletes the item, and returns confirmation.
 * </p>
 *
 * @see TodoCommand
 */
public class DeleteTodoCommand extends TodoCommand {

    private final TodoService todoService;

    /**
     * Constructs a DeleteTodoCommand with the given service.
     *
     * @param todoService the todo service for persistence
     */
    public DeleteTodoCommand(TodoService todoService) {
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
        todoService.deleteTodo(id);
        return "Todo #" + id + " has been deleted.";
    }
}
