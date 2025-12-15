package cz.cvut.fel.omo.model.event.handler;

import cz.cvut.fel.omo.model.event.Event;
import cz.cvut.fel.omo.model.event.EventSeverity;
import lombok.extern.java.Log;

@Log
public class InfoEventHandler extends EventHandler {

    @Override
    protected boolean canHandle(Event event) {
        return true;
    }

    @Override
    protected void process(Event event) {
        if (event.getSeverity() == EventSeverity.INFO) {
            System.out.println("INFO: " + event.getMessage());
            // TODO: Log info, asi Notify někoho
        } else {
            // Info handler jako Fallback handler
            System.out.println("UNHANDLED: " + event.getMessage() + " (severity: " + event.getSeverity() + ")");
        }
    }
}