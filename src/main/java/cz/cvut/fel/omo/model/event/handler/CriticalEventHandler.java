package cz.cvut.fel.omo.model.event.handler;

import cz.cvut.fel.omo.model.event.Event;
import cz.cvut.fel.omo.model.event.EventSeverity;
import lombok.extern.java.Log;

@Log
public class CriticalEventHandler extends EventHandler {

    @Override
    protected boolean canHandle(Event event) {
        return event.getSeverity() == EventSeverity.CRITICAL;
    }

    @Override
    protected void process(Event event) {
        System.out.println("CRITICAL: " + event.getMessage());
        // TODO: Emergency actions
    }
}
