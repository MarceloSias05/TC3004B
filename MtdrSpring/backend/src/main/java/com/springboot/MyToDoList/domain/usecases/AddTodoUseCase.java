package com.springboot.MyToDoList.domain.usecases;

import com.springboot.MyToDoList.domain.entities.TodoItem;
import com.springboot.MyToDoList.domain.repositories.TodoRepository;

/**
 * Use case for adding a new todo item.
 * <p>
 * Validates the item and persists it through the repository.
 * </p>
 */
public class AddTodoUseCase {

    private final TodoRepository repository;

    /**
     * Creates a new AddTodoUseCase with the given repository.
     *
     * @param repository the todo repository
     */
    public AddTodoUseCase(TodoRepository repository) {
        this.repository = repository;
    }

    /**
     * Executes the use case to save a new todo item.
     *
     * @param item the todo item to add
     * @return the saved todo item with generated ID
     * @throws IllegalArgumentException if description is null or blank
     */
    public TodoItem execute(TodoItem item) {
        if (item.getDescription() == null || item.getDescription().isBlank()) {
            throw new IllegalArgumentException("Todo description must not be blank");
        }
        return repository.save(item);
    }
}
