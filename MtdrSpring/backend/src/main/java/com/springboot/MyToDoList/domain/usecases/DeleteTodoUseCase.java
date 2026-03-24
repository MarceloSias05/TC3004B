package com.springboot.MyToDoList.domain.usecases;

import com.springboot.MyToDoList.domain.repositories.TodoRepository;

/**
 * Use case for deleting a todo item by ID.
 */
public class DeleteTodoUseCase {

    private final TodoRepository repository;

    /**
     * Creates a new DeleteTodoUseCase with the given repository.
     *
     * @param repository the todo repository
     */
    public DeleteTodoUseCase(TodoRepository repository) {
        this.repository = repository;
    }

    /**
     * Executes the use case to delete a todo item.
     *
     * @param id the ID of the item to delete
     * @throws RuntimeException if the item with the given ID is not found
     */
    public void execute(Long id) {
        repository.findById(id)
                .orElseThrow(() -> new RuntimeException("TodoItem not found with id: " + id));
        repository.deleteById(id);
    }
}
