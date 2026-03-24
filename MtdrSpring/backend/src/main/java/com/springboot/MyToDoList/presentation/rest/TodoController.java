package com.springboot.MyToDoList.presentation.rest;

import com.springboot.MyToDoList.application.dtos.TodoItemDTO;
import com.springboot.MyToDoList.application.services.TodoService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * REST Controller for TodoItem CRUD operations.
 * <p>
 * Exposes 6 endpoints for managing todo items:
 * <ul>
 *   <li>GET    /todolist           — list all todos</li>
 *   <li>POST   /todolist           — create a new todo</li>
 *   <li>PUT    /todolist/{id}      — update a todo</li>
 *   <li>DELETE /todolist/{id}      — delete a todo</li>
 *   <li>PUT    /todolist/{id}/done   — mark as done</li>
 *   <li>PUT    /todolist/{id}/undone — revert to pending</li>
 * </ul>
 * </p>
 */
@RestController
@RequestMapping("/todolist")
public class TodoController {

    private final TodoService todoService;

    /**
     * Constructs the TodoController with the given service.
     *
     * @param todoService the application service for todo operations
     */
    public TodoController(TodoService todoService) {
        this.todoService = todoService;
    }

    /**
     * Lists all todo items.
     *
     * @return 200 OK with a list of TodoItemDTOs
     */
    @GetMapping
    public ResponseEntity<List<TodoItemDTO>> getAllTodos() {
        return ResponseEntity.ok(todoService.getAllTodos());
    }

    /**
     * Creates a new todo item.
     *
     * @param dto the todo item data (validated)
     * @return 201 Created with the created TodoItemDTO
     */
    @PostMapping
    public ResponseEntity<TodoItemDTO> createTodo(@Valid @RequestBody TodoItemDTO dto) {
        TodoItemDTO created = todoService.addTodo(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    /**
     * Updates an existing todo item.
     *
     * @param id  the ID of the item to update
     * @param dto the updated data
     * @return 200 OK with the updated TodoItemDTO
     */
    @PutMapping("/{id}")
    public ResponseEntity<TodoItemDTO> updateTodo(@PathVariable Long id,
                                                   @Valid @RequestBody TodoItemDTO dto) {
        TodoItemDTO updated = todoService.editTodo(id, dto);
        return ResponseEntity.ok(updated);
    }

    /**
     * Deletes a todo item by ID.
     *
     * @param id the ID of the item to delete
     * @return 204 No Content on success
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteTodo(@PathVariable Long id) {
        todoService.deleteTodo(id);
        return ResponseEntity.noContent().build();
    }

    /**
     * Marks a todo item as done.
     *
     * @param id the ID of the item to complete
     * @return 200 OK with the updated TodoItemDTO
     */
    @PutMapping("/{id}/done")
    public ResponseEntity<TodoItemDTO> markDone(@PathVariable Long id) {
        TodoItemDTO updated = todoService.markDone(id);
        return ResponseEntity.ok(updated);
    }

    /**
     * Reverts a todo item to pending (undone).
     *
     * @param id the ID of the item to reopen
     * @return 200 OK with the updated TodoItemDTO
     */
    @PutMapping("/{id}/undone")
    public ResponseEntity<TodoItemDTO> markUndone(@PathVariable Long id) {
        TodoItemDTO updated = todoService.markUndone(id);
        return ResponseEntity.ok(updated);
    }
}
