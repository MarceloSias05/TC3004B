package com.springboot.MyToDoList.domain.entities;

/**
 * Represents the PENDING state of a TodoItem.
 * <p>
 * A pending item can transition to IN_PROGRESS (via markDone first step)
 * or directly to DONE. Reopening a pending item has no effect.
 * </p>
 *
 * @see TodoItemState
 */
public class PendingState implements TodoItemState {

    /**
     * Marks the todo item as done, transitioning to DONE state.
     *
     * @param item the todo item to mark as done
     */
    @Override
    public void markDone(TodoItem item) {
        item.setDone(true);
        item.setState(new DoneState());
    }

    /**
     * Reopening a pending item has no effect since it is already open.
     *
     * @param item the todo item (no transition occurs)
     */
    @Override
    public void reopen(TodoItem item) {
        // Already in pending state, no action needed
    }

    /**
     * Returns the label for the PENDING state.
     *
     * @return "PENDING"
     */
    @Override
    public String getLabel() {
        return "PENDING";
    }
}
