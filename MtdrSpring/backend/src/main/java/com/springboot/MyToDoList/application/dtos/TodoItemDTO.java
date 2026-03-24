package com.springboot.MyToDoList.application.dtos;

import jakarta.validation.constraints.NotBlank;
import java.time.LocalDateTime;

/**
 * Data Transfer Object for TodoItem.
 * <p>
 * Used to transfer data between the presentation layer and
 * the application layer, with validation annotations.
 * </p>
 */
public class TodoItemDTO {

    private Long id;

    /** Description of the todo item. Must not be blank when creating. */
    @NotBlank(message = "Description must not be blank")
    private String description;

    private LocalDateTime creationTs;

    private Boolean done;

    private LocalDateTime dueDate;

    private Integer priority;

    private String stateLabel;

    /** Default constructor. */
    public TodoItemDTO() {}

    /**
     * Constructs a TodoItemDTO with all fields.
     *
     * @param id          the item ID
     * @param description the description
     * @param creationTs  the creation timestamp
     * @param done        whether the item is done
     * @param dueDate     the due date
     * @param priority    the priority level
     * @param stateLabel  the state label
     */
    public TodoItemDTO(Long id, String description, LocalDateTime creationTs,
                       Boolean done, LocalDateTime dueDate, Integer priority,
                       String stateLabel) {
        this.id = id;
        this.description = description;
        this.creationTs = creationTs;
        this.done = done;
        this.dueDate = dueDate;
        this.priority = priority;
        this.stateLabel = stateLabel;
    }

    // ─── Getters & Setters ───────────────────────────────────────────

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public LocalDateTime getCreationTs() { return creationTs; }
    public void setCreationTs(LocalDateTime creationTs) { this.creationTs = creationTs; }

    public Boolean getDone() { return done; }
    public void setDone(Boolean done) { this.done = done; }

    public LocalDateTime getDueDate() { return dueDate; }
    public void setDueDate(LocalDateTime dueDate) { this.dueDate = dueDate; }

    public Integer getPriority() { return priority; }
    public void setPriority(Integer priority) { this.priority = priority; }

    public String getStateLabel() { return stateLabel; }
    public void setStateLabel(String stateLabel) { this.stateLabel = stateLabel; }
}
