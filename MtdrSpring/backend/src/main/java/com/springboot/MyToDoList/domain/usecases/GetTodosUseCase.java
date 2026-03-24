package com.springboot.MyToDoList.domain.usecases;

import com.springboot.MyToDoList.domain.entities.TodoItem;
import com.springboot.MyToDoList.domain.repositories.TodoRepository;
import java.util.List;

/**
 * Use case for retrieving all todo items.
 * <p>
 * Encapsulates the business logic for listing todos,
 * following the Single Responsibility Principle.
 * </p>
 */
public class GetTodosUseCase {

    private final TodoRepository repository;

    /**
     * Creates a new GetTodosUseCase with the given repository.
     *
     * @param repository the todo repository
     */
    public GetTodosUseCase(TodoRepository repository) {
        this.repository = repository;
    }

    /**
     * Executes the use case and returns all todo items.
     *
     * @return a list of all todo items
     */
    public List<TodoItem> execute() {
        return repository.findAll();
    }
}
