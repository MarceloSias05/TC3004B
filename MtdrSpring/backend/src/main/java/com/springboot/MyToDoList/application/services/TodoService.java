package com.springboot.MyToDoList.application.services;

import com.springboot.MyToDoList.application.dtos.TodoItemDTO;
import com.springboot.MyToDoList.domain.entities.TodoItem;
import com.springboot.MyToDoList.domain.usecases.*;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

/**
 * Application service that orchestrates use cases for TodoItem operations.
 * <p>
 * Acts as a facade between the presentation layer and the domain use cases,
 * handling DTO-to-entity mapping.
 * </p>
 */
@Service
public class TodoService {

    private final GetTodosUseCase getTodosUseCase;
    private final AddTodoUseCase addTodoUseCase;
    private final EditTodoUseCase editTodoUseCase;
    private final DeleteTodoUseCase deleteTodoUseCase;
    private final CompleteTodoUseCase completeTodoUseCase;

    /**
     * Constructs the TodoService with all required use cases.
     *
     * @param getTodosUseCase      use case for listing todos
     * @param addTodoUseCase       use case for adding a todo
     * @param editTodoUseCase      use case for editing a todo
     * @param deleteTodoUseCase    use case for deleting a todo
     * @param completeTodoUseCase  use case for completing/undoing a todo
     */
    public TodoService(GetTodosUseCase getTodosUseCase,
                       AddTodoUseCase addTodoUseCase,
                       EditTodoUseCase editTodoUseCase,
                       DeleteTodoUseCase deleteTodoUseCase,
                       CompleteTodoUseCase completeTodoUseCase) {
        this.getTodosUseCase = getTodosUseCase;
        this.addTodoUseCase = addTodoUseCase;
        this.editTodoUseCase = editTodoUseCase;
        this.deleteTodoUseCase = deleteTodoUseCase;
        this.completeTodoUseCase = completeTodoUseCase;
    }

    /**
     * Retrieves all todo items as DTOs.
     *
     * @return list of TodoItemDTOs
     */
    public List<TodoItemDTO> getAllTodos() {
        return getTodosUseCase.execute().stream()
                .map(this::toDTO)
                .collect(Collectors.toList());
    }

    /**
     * Adds a new todo item from a DTO.
     *
     * @param dto the todo item data
     * @return the created TodoItemDTO with generated ID
     */
    public TodoItemDTO addTodo(TodoItemDTO dto) {
        TodoItem item = new TodoItem.Builder()
                .description(dto.getDescription())
                .dueDate(dto.getDueDate())
                .priority(dto.getPriority())
                .build();
        return toDTO(addTodoUseCase.execute(item));
    }

    /**
     * Updates an existing todo item.
     *
     * @param id  the ID of the item to update
     * @param dto the updated data
     * @return the updated TodoItemDTO
     */
    public TodoItemDTO editTodo(Long id, TodoItemDTO dto) {
        TodoItem updatedItem = new TodoItem.Builder()
                .description(dto.getDescription())
                .done(dto.getDone())
                .dueDate(dto.getDueDate())
                .priority(dto.getPriority())
                .build();
        return toDTO(editTodoUseCase.execute(id, updatedItem));
    }

    /**
     * Deletes a todo item by ID.
     *
     * @param id the ID of the item to delete
     */
    public void deleteTodo(Long id) {
        deleteTodoUseCase.execute(id);
    }

    /**
     * Marks a todo item as done.
     *
     * @param id the ID of the item to complete
     * @return the updated TodoItemDTO
     */
    public TodoItemDTO markDone(Long id) {
        return toDTO(completeTodoUseCase.markDone(id));
    }

    /**
     * Reopens a completed todo item (marks as undone).
     *
     * @param id the ID of the item to reopen
     * @return the updated TodoItemDTO
     */
    public TodoItemDTO markUndone(Long id) {
        return toDTO(completeTodoUseCase.markUndone(id));
    }

    /**
     * Converts a domain TodoItem entity to a TodoItemDTO.
     *
     * @param item the domain entity
     * @return the DTO representation
     */
    private TodoItemDTO toDTO(TodoItem item) {
        return new TodoItemDTO(
                item.getId(),
                item.getDescription(),
                item.getCreationTs(),
                item.getDone(),
                item.getDueDate(),
                item.getPriority(),
                item.getStateLabel()
        );
    }
}
