package com.springboot.MyToDoList.domain.usecases;

import com.springboot.MyToDoList.domain.entities.TodoItem;
import com.springboot.MyToDoList.domain.repositories.TodoRepository;

/**
 * Use case for completing or undoing a todo item.
 * <p>
 * Uses the State Pattern on the TodoItem to delegate
 * the state transition (markDone / reopen).
 * </p>
 */
public class CompleteTodoUseCase {

    private final TodoRepository repository;

    /**
     * Creates a new CompleteTodoUseCase with the given repository.
     *
     * @param repository the todo repository
     */
    public CompleteTodoUseCase(TodoRepository repository) {
        this.repository = repository;
    }

    /**
     * Marks a todo item as done.
     *
     * @param id the ID of the item to complete
     * @return the updated todo item
     * @throws RuntimeException if the item is not found
     */
    public TodoItem markDone(Long id) {
        TodoItem item = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("TodoItem not found with id: " + id));
        item.markDone();
        return repository.save(item);
    }

    /**
     * Reopens a completed todo item (marks as undone).
     *
     * @param id the ID of the item to reopen
     * @return the updated todo item
     * @throws RuntimeException if the item is not found
     */
    public TodoItem markUndone(Long id) {
        TodoItem item = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("TodoItem not found with id: " + id));
        item.reopen();
        return repository.save(item);
    }
}
