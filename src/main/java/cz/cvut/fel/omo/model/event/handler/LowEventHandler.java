package cz.cvut.fel.omo.model.event.handler;

import cz.cvut.fel.omo.model.event.Event;
import cz.cvut.fel.omo.model.event.EventSeverity;
import lombok.extern.java.Log;

@Log
public class LowEventHandler extends EventHandler {

    @Override
    protected boolean canHandle(Event event) {
        return event.getSeverity() == EventSeverity.LOW;
    }

    @Override
    protected void process(Event event) {
        log.warning("LOW PRIORITY: " + event.getMessage());
        // TODO: ACTION
    }
}