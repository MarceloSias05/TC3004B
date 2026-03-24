package com.springboot.MyToDoList.domain.usecases;

import com.springboot.MyToDoList.domain.entities.TodoItem;
import com.springboot.MyToDoList.domain.repositories.TodoRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

/**
 * Unit tests for {@link EditTodoUseCase}.
 */
@ExtendWith(MockitoExtension.class)
class EditTodoUseCaseTest {

    @Mock
    private TodoRepository repository;

    private EditTodoUseCase useCase;

    @BeforeEach
    void setUp() {
        useCase = new EditTodoUseCase(repository);
    }

    @Test
    @DisplayName("Should update description of existing todo")
    void execute_UpdatesDescription() {
        TodoItem existing = new TodoItem.Builder().description("Old task").build();
        existing.setId(1L);
        when(repository.findById(1L)).thenReturn(Optional.of(existing));
        when(repository.save(any(TodoItem.class))).thenReturn(existing);

        TodoItem update = new TodoItem.Builder().description("New task").build();
        TodoItem result = useCase.execute(1L, update);

        assertEquals("New task", result.getDescription());
        verify(repository, times(1)).save(existing);
    }

    @Test
    @DisplayName("Should throw when editing non-existent todo")
    void execute_ThrowsForNonExistent() {
        when(repository.findById(99L)).thenReturn(Optional.empty());
        TodoItem update = new TodoItem.Builder().description("Updated").build();

        assertThrows(RuntimeException.class, () -> useCase.execute(99L, update));
        verify(repository, never()).save(any());
    }

    @Test
    @DisplayName("Should only update non-null fields")
    void execute_PartialUpdate() {
        TodoItem existing = new TodoItem.Builder()
                .description("Original")
                .priority(3)
                .build();
        existing.setId(1L);
        when(repository.findById(1L)).thenReturn(Optional.of(existing));
        when(repository.save(any(TodoItem.class))).thenReturn(existing);

        // Only update priority
        TodoItem update = new TodoItem.Builder().priority(1).build();
        TodoItem result = useCase.execute(1L, update);

        assertEquals("Original", result.getDescription()); // unchanged
        assertEquals(1, result.getPriority()); // updated
    }
}
