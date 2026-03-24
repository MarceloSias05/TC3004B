package com.springboot.MyToDoList.domain.usecases;

import com.springboot.MyToDoList.domain.entities.TodoItem;
import com.springboot.MyToDoList.domain.repositories.TodoRepository;

/**
 * Use case for editing an existing todo item.
 * <p>
 * Finds the item by ID, updates its fields, and saves.
 * </p>
 */
public class EditTodoUseCase {

    private final TodoRepository repository;

    /**
     * Creates a new EditTodoUseCase with the given repository.
     *
     * @param repository the todo repository
     */
    public EditTodoUseCase(TodoRepository repository) {
        this.repository = repository;
    }

    /**
     * Executes the use case to update an existing todo item.
     *
     * @param id          the ID of the item to edit
     * @param updatedItem the item containing updated fields
     * @return the updated todo item
     * @throws RuntimeException if the item with the given ID is not found
     */
    public TodoItem execute(Long id, TodoItem updatedItem) {
        TodoItem existing = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("TodoItem not found with id: " + id));

        if (updatedItem.getDescription() != null && !updatedItem.getDescription().isBlank()) {
            existing.setDescription(updatedItem.getDescription());
        }
        if (updatedItem.getDone() != null) {
            existing.setDone(updatedItem.getDone());
        }
        if (updatedItem.getDueDate() != null) {
            existing.setDueDate(updatedItem.getDueDate());
        }
        if (updatedItem.getPriority() != null) {
            existing.setPriority(updatedItem.getPriority());
        }

        return repository.save(existing);
    }
}
