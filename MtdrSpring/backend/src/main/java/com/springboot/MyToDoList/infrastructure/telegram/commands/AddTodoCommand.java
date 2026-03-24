package com.springboot.MyToDoList.infrastructure.telegram.commands;

import com.springboot.MyToDoList.application.dtos.TodoItemDTO;
import com.springboot.MyToDoList.application.services.TodoService;
import org.telegram.telegrambots.meta.api.objects.Update;

/**
 * Concrete Template Method implementation for adding a new todo item.
 * <p>
 * Validates that the message text is not empty, creates the todo,
 * and returns a confirmation message.
 * </p>
 *
 * @see TodoCommand
 */
public class AddTodoCommand extends TodoCommand {

    private final TodoService todoService;

    /**
     * Constructs an AddTodoCommand with the given service.
     *
     * @param todoService the todo service for persistence
     */
    public AddTodoCommand(TodoService todoService) {
        this.todoService = todoService;
    }

    /** {@inheritDoc} */
    @Override
    protected boolean validate(Update update) {
        String text = update.getMessage().getText();
        return text != null && !text.trim().isEmpty();
    }

    /** {@inheritDoc} */
    @Override
    protected String process(Update update) {
        String description = update.getMessage().getText().trim();
        TodoItemDTO dto = new TodoItemDTO();
        dto.setDescription(description);
        TodoItemDTO created = todoService.addTodo(dto);
        return "Todo added: \"" + created.getDescription() + "\" (ID: " + created.getId() + ")";
    }
}
