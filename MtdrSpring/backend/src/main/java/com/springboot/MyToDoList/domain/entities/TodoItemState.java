package com.springboot.MyToDoList.domain.entities;

/**
 * State Pattern interface for TodoItem lifecycle management.
 * <p>
 * Defines the contract for state transitions and labeling
 * in the todo item lifecycle: PENDING → IN_PROGRESS → DONE.
 * </p>
 *
 * @see PendingState
 * @see InProgressState
 * @see DoneState
 */
public interface TodoItemState {

    /**
     * Transitions the todo item to the DONE state.
     *
     * @param item the todo item to transition
     */
    void markDone(TodoItem item);

    /**
     * Reopens the todo item, transitioning it back to PENDING state.
     *
     * @param item the todo item to reopen
     */
    void reopen(TodoItem item);

    /**
     * Returns the human-readable label for this state.
     *
     * @return the state label (e.g., "PENDING", "IN_PROGRESS", "DONE")
     */
    String getLabel();
}
