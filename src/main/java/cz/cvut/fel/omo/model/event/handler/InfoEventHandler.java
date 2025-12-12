package cz.cvut.fel.omo.model.event.handler;

import cz.cvut.fel.omo.model.event.Event;
import cz.cvut.fel.omo.model.event.EventSeverity;
import lombok.extern.java.Log;

@Log
public class InfoEventHandler extends EventHandler {

    @Override
    protected boolean canHandle(Event event) {
        return event.getSeverity() == EventSeverity.INFO;
    }

    @Override
    protected void process(Event event) {
        log.info("INFO: " + event.getMessage());
        // TODO: Log info, asi Notify někoho
    }
}