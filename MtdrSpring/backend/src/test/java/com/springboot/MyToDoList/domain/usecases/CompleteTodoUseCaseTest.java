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
 * Unit tests for {@link CompleteTodoUseCase}.
 */
@ExtendWith(MockitoExtension.class)
class CompleteTodoUseCaseTest {

    @Mock
    private TodoRepository repository;

    private CompleteTodoUseCase useCase;

    @BeforeEach
    void setUp() {
        useCase = new CompleteTodoUseCase(repository);
    }

    @Test
    @DisplayName("Should mark a pending todo as done")
    void markDone_SetsItemToDone() {
        TodoItem item = new TodoItem.Builder().description("Test").build();
        item.setId(1L);
        when(repository.findById(1L)).thenReturn(Optional.of(item));
        when(repository.save(any(TodoItem.class))).thenAnswer(inv -> inv.getArgument(0));

        TodoItem result = useCase.markDone(1L);

        assertTrue(result.getDone());
        assertEquals("DONE", result.getStateLabel());
        verify(repository).save(item);
    }

    @Test
    @DisplayName("Should reopen a completed todo")
    void markUndone_ReopensItem() {
        TodoItem item = new TodoItem.Builder().description("Test").done(true).build();
        item.setId(1L);
        when(repository.findById(1L)).thenReturn(Optional.of(item));
        when(repository.save(any(TodoItem.class))).thenAnswer(inv -> inv.getArgument(0));

        TodoItem result = useCase.markUndone(1L);

        assertFalse(result.getDone());
        assertEquals("PENDING", result.getStateLabel());
        verify(repository).save(item);
    }

    @Test
    @DisplayName("Should throw when marking non-existent todo as done")
    void markDone_ThrowsForNonExistent() {
        when(repository.findById(99L)).thenReturn(Optional.empty());

        assertThrows(RuntimeException.class, () -> useCase.markDone(99L));
        verify(repository, never()).save(any());
    }

    @Test
    @DisplayName("Should throw when reopening non-existent todo")
    void markUndone_ThrowsForNonExistent() {
        when(repository.findById(99L)).thenReturn(Optional.empty());

        assertThrows(RuntimeException.class, () -> useCase.markUndone(99L));
        verify(repository, never()).save(any());
    }
}
