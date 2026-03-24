package com.springboot.MyToDoList.domain.usecases;

import com.springboot.MyToDoList.domain.entities.TodoItem;
import com.springboot.MyToDoList.domain.repositories.TodoRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

/**
 * Unit tests for {@link AddTodoUseCase}.
 */
@ExtendWith(MockitoExtension.class)
class AddTodoUseCaseTest {

    @Mock
    private TodoRepository repository;

    private AddTodoUseCase useCase;

    @BeforeEach
    void setUp() {
        useCase = new AddTodoUseCase(repository);
    }

    @Test
    @DisplayName("Should save a valid todo item")
    void execute_SavesValidItem() {
        TodoItem item = new TodoItem.Builder().description("Buy milk").build();
        when(repository.save(any(TodoItem.class))).thenReturn(item);

        TodoItem result = useCase.execute(item);

        assertNotNull(result);
        assertEquals("Buy milk", result.getDescription());
        verify(repository, times(1)).save(item);
    }

    @Test
    @DisplayName("Should throw exception for null description")
    void execute_ThrowsForNullDescription() {
        TodoItem item = new TodoItem.Builder().build();

        assertThrows(IllegalArgumentException.class, () -> useCase.execute(item));
        verify(repository, never()).save(any());
    }

    @Test
    @DisplayName("Should throw exception for blank description")
    void execute_ThrowsForBlankDescription() {
        TodoItem item = new TodoItem.Builder().description("   ").build();

        assertThrows(IllegalArgumentException.class, () -> useCase.execute(item));
        verify(repository, never()).save(any());
    }

    @Test
    @DisplayName("Should pass the correct entity to repository")
    void execute_PassesCorrectEntity() {
        TodoItem item = new TodoItem.Builder()
                .description("Complete homework")
                .priority(1)
                .build();
        when(repository.save(any(TodoItem.class))).thenReturn(item);

        useCase.execute(item);

        ArgumentCaptor<TodoItem> captor = ArgumentCaptor.forClass(TodoItem.class);
        verify(repository).save(captor.capture());
        assertEquals("Complete homework", captor.getValue().getDescription());
        assertEquals(1, captor.getValue().getPriority());
    }
}
