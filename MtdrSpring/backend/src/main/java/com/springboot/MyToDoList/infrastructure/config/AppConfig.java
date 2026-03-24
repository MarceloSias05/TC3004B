package com.springboot.MyToDoList.infrastructure.config;

import com.springboot.MyToDoList.domain.repositories.TodoRepository;
import com.springboot.MyToDoList.domain.usecases.*;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * Application configuration class.
 * <p>
 * Defines Spring beans for all domain use cases, injecting
 * the TodoRepository implementation via dependency injection.
 * </p>
 */
@Configuration
public class AppConfig {

    /**
     * Bean for the GetTodosUseCase.
     *
     * @param repository the todo repository
     * @return a configured GetTodosUseCase
     */
    @Bean
    public GetTodosUseCase getTodosUseCase(TodoRepository repository) {
        return new GetTodosUseCase(repository);
    }

    /**
     * Bean for the AddTodoUseCase.
     *
     * @param repository the todo repository
     * @return a configured AddTodoUseCase
     */
    @Bean
    public AddTodoUseCase addTodoUseCase(TodoRepository repository) {
        return new AddTodoUseCase(repository);
    }

    /**
     * Bean for the EditTodoUseCase.
     *
     * @param repository the todo repository
     * @return a configured EditTodoUseCase
     */
    @Bean
    public EditTodoUseCase editTodoUseCase(TodoRepository repository) {
        return new EditTodoUseCase(repository);
    }

    /**
     * Bean for the DeleteTodoUseCase.
     *
     * @param repository the todo repository
     * @return a configured DeleteTodoUseCase
     */
    @Bean
    public DeleteTodoUseCase deleteTodoUseCase(TodoRepository repository) {
        return new DeleteTodoUseCase(repository);
    }

    /**
     * Bean for the CompleteTodoUseCase.
     *
     * @param repository the todo repository
     * @return a configured CompleteTodoUseCase
     */
    @Bean
    public CompleteTodoUseCase completeTodoUseCase(TodoRepository repository) {
        return new CompleteTodoUseCase(repository);
    }
}
