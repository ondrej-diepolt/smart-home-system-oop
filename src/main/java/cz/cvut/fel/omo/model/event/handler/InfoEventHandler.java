package cz.cvut.fel.omo.model.event.handler;

import cz.cvut.fel.omo.model.event.Event;
import cz.cvut.fel.omo.model.event.EventSeverity;

/**
 * Handler for informational events.
 * Acts as a fallback handler to log info events or unhandled events.
 */
public class InfoEventHandler extends EventHandler {

    @Override
    protected boolean canHandle(Event event) {
        return true;
    }

    @Override
    protected void process(Event event) {
        if (event.getSeverity() == EventSeverity.INFO) {
            System.out.println(event.getMessage());
            // TODO: Log info, asi Notify někoho
        } else {
            // Info handler jako Fallback handler
            System.out.println("UNHANDLED: " + event.getMessage() + " (severity: " + event.getSeverity() + ")");
        }
    }
}