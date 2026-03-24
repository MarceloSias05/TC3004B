package com.springboot.MyToDoList.infrastructure.persistence;

import com.springboot.MyToDoList.domain.entities.TodoItem;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 * Spring Data JPA repository for TodoItem entities.
 * <p>
 * This is the internal infrastructure interface that extends
 * JpaRepository. It is used by {@link TodoRepositoryImpl} as
 * part of the Database Adapter pattern.
 * </p>
 */
@Repository
public interface SpringDataTodoRepository extends JpaRepository<TodoItem, Long> {
}
