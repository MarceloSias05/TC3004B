package com.springboot.MyToDoList.domain.entities;

/**
 * Represents the DONE state of a TodoItem.
 * <p>
 * A done item cannot be marked done again. It can be reopened
 * to transition back to PENDING state.
 * </p>
 *
 * @see TodoItemState
 */
public class DoneState implements TodoItemState {

    /**
     * Marking a done item as done has no effect.
     *
     * @param item the todo item (no transition occurs)
     */
    @Override
    public void markDone(TodoItem item) {
        // Already done, no action needed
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
     * Returns the label for the DONE state.
     *
     * @return "DONE"
     */
    @Override
    public String getLabel() {
        return "DONE";
    }
}
