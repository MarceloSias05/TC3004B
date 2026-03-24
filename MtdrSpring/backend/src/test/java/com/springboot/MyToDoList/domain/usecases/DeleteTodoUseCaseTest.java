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
import static org.mockito.Mockito.*;

/**
 * Unit tests for {@link DeleteTodoUseCase}.
 */
@ExtendWith(MockitoExtension.class)
class DeleteTodoUseCaseTest {

    @Mock
    private TodoRepository repository;

    private DeleteTodoUseCase useCase;

    @BeforeEach
    void setUp() {
        useCase = new DeleteTodoUseCase(repository);
    }

    @Test
    @DisplayName("Should delete an existing todo item")
    void execute_DeletesExistingItem() {
        TodoItem item = new TodoItem.Builder().description("To delete").build();
        when(repository.findById(1L)).thenReturn(Optional.of(item));
        doNothing().when(repository).deleteById(1L);

        assertDoesNotThrow(() -> useCase.execute(1L));

        verify(repository, times(1)).findById(1L);
        verify(repository, times(1)).deleteById(1L);
    }

    @Test
    @DisplayName("Should throw when deleting non-existent todo")
    void execute_ThrowsForNonExistent() {
        when(repository.findById(99L)).thenReturn(Optional.empty());

        assertThrows(RuntimeException.class, () -> useCase.execute(99L));
        verify(repository, never()).deleteById(any());
    }
}
