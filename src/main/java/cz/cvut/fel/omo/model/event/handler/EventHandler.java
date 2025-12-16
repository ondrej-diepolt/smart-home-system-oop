package cz.cvut.fel.omo.model.event.handler;

import cz.cvut.fel.omo.model.event.Event;

/**
 * Abstract base class for handling events in a chain-of-responsibility pattern.
 * Each handler processes events it can handle or passes them to the next handler.
 */
public abstract class EventHandler {
    /**
     * The next handler in the chain.
     */
    private EventHandler nextHandler;

    /**
     * Sets the next handler in the chain.
     *
     * @param next the next EventHandler
     */
    public void setNext(EventHandler next) {
        this.nextHandler = next;
    }

    /**
     * Handles the event if this handler can process it,
     * otherwise delegates to the next handler.
     *
     * @param event the event to handle
     */
    public void handle(Event event) {
        if (canHandle(event)) {
            process(event);
        } else{
            nextHandler.handle(event);
        }
    }
    /**
     * Determines if this handler can process the given event.
     *
     * @param event the event to check
     * @return true if can handle, false otherwise
     */
    protected abstract boolean canHandle(Event event);
    /**
     * Processes the event.
     *
     * @param event the event to process
     */
    protected abstract void process(Event event);
}
