package com.springboot.MyToDoList.domain.usecases;

import com.springboot.MyToDoList.domain.entities.TodoItem;
import com.springboot.MyToDoList.domain.repositories.TodoRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

/**
 * Unit tests for {@link GetTodosUseCase}.
 */
@ExtendWith(MockitoExtension.class)
class GetTodosUseCaseTest {

    @Mock
    private TodoRepository repository;

    private GetTodosUseCase useCase;

    @BeforeEach
    void setUp() {
        useCase = new GetTodosUseCase(repository);
    }

    @Test
    @DisplayName("Should return all todo items from repository")
    void execute_ReturnsAllTodos() {
        TodoItem item1 = new TodoItem.Builder().description("Task 1").build();
        TodoItem item2 = new TodoItem.Builder().description("Task 2").build();
        when(repository.findAll()).thenReturn(Arrays.asList(item1, item2));

        List<TodoItem> result = useCase.execute();

        assertEquals(2, result.size());
        verify(repository, times(1)).findAll();
    }

    @Test
    @DisplayName("Should return empty list when no todos exist")
    void execute_ReturnsEmptyList() {
        when(repository.findAll()).thenReturn(Collections.emptyList());

        List<TodoItem> result = useCase.execute();

        assertTrue(result.isEmpty());
        verify(repository, times(1)).findAll();
    }
}
