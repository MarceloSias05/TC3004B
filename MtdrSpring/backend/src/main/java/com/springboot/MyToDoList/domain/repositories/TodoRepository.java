package com.springboot.MyToDoList.domain.repositories;

import com.springboot.MyToDoList.domain.entities.TodoItem;
import java.util.List;
import java.util.Optional;

/**
 * Repository interface for TodoItem persistence operations.
 * <p>
 * Follows the Dependency Inversion Principle: the domain layer
 * defines this interface, and the infrastructure layer provides
 * the concrete implementation (Adapter Pattern).
 * </p>
 *
 * @see com.springboot.MyToDoList.infrastructure.persistence.TodoRepositoryImpl
 */
public interface TodoRepository {

    /**
     * Retrieves all todo items.
     *
     * @return a list of all todo items
     */
    List<TodoItem> findAll();

    /**
     * Finds a todo item by its unique identifier.
     *
     * @param id the todo item ID
     * @return an Optional containing the item, or empty if not found
     */
    Optional<TodoItem> findById(Long id);

    /**
     * Saves a todo item (creates or updates).
     *
     * @param item the todo item to save
     * @return the saved todo item with generated ID
     */
    TodoItem save(TodoItem item);

    /**
     * Deletes a todo item by its unique identifier.
     *
     * @param id the todo item ID
     */
    void deleteById(Long id);
}
