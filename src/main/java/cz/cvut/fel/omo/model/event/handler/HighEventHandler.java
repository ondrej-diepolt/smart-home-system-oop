package cz.cvut.fel.omo.model.event.handler;

import cz.cvut.fel.omo.model.event.Event;
import cz.cvut.fel.omo.model.event.EventSeverity;
import lombok.extern.java.Log;

@Log
public class HighEventHandler extends EventHandler {

    @Override
    protected boolean canHandle(Event event) {
        return event.getSeverity() == EventSeverity.HIGH;
    }

    @Override
    protected void process(Event event) {
        System.out.println("HIGH PRIORITY: " + event.getMessage());
        // TODO: ACTION CO SE BUDE DÍT
    }
}
