package com.springboot.MyToDoList.domain.entities;

/**
 * Represents the IN_PROGRESS state of a TodoItem.
 * <p>
 * An in-progress item can transition to DONE or be reopened back to PENDING.
 * </p>
 *
 * @see TodoItemState
 */
public class InProgressState implements TodoItemState {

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
     * Reopens the todo item, transitioning back to PENDING state.
     *
     * @param item the todo item to reopen
     */
    @Override
    public void reopen(TodoItem item) {
        item.setDone(false);
        item.setState(new PendingState());
    }

    /**
     * Returns the label for the IN_PROGRESS state.
     *
     * @return "IN_PROGRESS"
     */
    @Override
    public String getLabel() {
        return "IN_PROGRESS";
    }
}
