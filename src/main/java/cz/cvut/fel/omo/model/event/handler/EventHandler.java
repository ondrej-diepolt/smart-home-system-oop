package cz.cvut.fel.omo.model.event.handler;

import cz.cvut.fel.omo.model.event.Event;
import lombok.extern.java.Log;

@Log
public abstract class EventHandler {
    private EventHandler nextHandler;

    public void setNext(EventHandler next) {
        this.nextHandler = next;
    }

    public void handle(Event event) {
        if (canHandle(event)) {
            process(event);
        } else if (nextHandler != null) {
            nextHandler.handle(event);
        } else {
            log.warning("No handler found for: " + event);
        }
    }

    protected abstract boolean canHandle(Event event);
    protected abstract void process(Event event);
}
