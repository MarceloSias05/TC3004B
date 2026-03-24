package com.springboot.MyToDoList.presentation.rest;

/**
 * Custom exception thrown when a TodoItem is not found.
 * <p>
 * Handled by {@link GlobalExceptionHandler} to return 404 responses.
 * </p>
 */
public class TodoNotFoundException extends RuntimeException {

    /**
     * Constructs a TodoNotFoundException with a message.
     *
     * @param message the error message
     */
    public TodoNotFoundException(String message) {
        super(message);
    }

    /**
     * Constructs a TodoNotFoundException for a specific ID.
     *
     * @param id the ID that was not found
     * @return a new TodoNotFoundException
     */
    public static TodoNotFoundException withId(Long id) {
        return new TodoNotFoundException("TodoItem not found with id: " + id);
    }
}
