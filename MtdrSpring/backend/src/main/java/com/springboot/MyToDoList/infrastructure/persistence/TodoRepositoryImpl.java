package com.springboot.MyToDoList.infrastructure.persistence;

import com.springboot.MyToDoList.domain.entities.TodoItem;
import com.springboot.MyToDoList.domain.repositories.TodoRepository;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;

/**
 * Database Adapter — Adapter Pattern (Structural).
 * <p>
 * Adapts the Spring Data JPA {@link SpringDataTodoRepository}
 * to the domain {@link TodoRepository} interface, decoupling
 * the Oracle DB driver from the domain layer.
 * </p>
 *
 * @see TodoRepository
 */
@Component
public class TodoRepositoryImpl implements TodoRepository {

    private final SpringDataTodoRepository jpaRepository;

    /**
     * Constructs the adapter with the Spring Data JPA repository.
     *
     * @param jpaRepository the JPA repository to delegate to
     */
    public TodoRepositoryImpl(SpringDataTodoRepository jpaRepository) {
        this.jpaRepository = jpaRepository;
    }

    /** {@inheritDoc} */
    @Override
    public List<TodoItem> findAll() {
        return jpaRepository.findAll();
    }

    /** {@inheritDoc} */
    @Override
    public Optional<TodoItem> findById(Long id) {
        return jpaRepository.findById(id);
    }

    /** {@inheritDoc} */
    @Override
    public TodoItem save(TodoItem item) {
        return jpaRepository.save(item);
    }

    /** {@inheritDoc} */
    @Override
    public void deleteById(Long id) {
        jpaRepository.deleteById(id);
    }
}
