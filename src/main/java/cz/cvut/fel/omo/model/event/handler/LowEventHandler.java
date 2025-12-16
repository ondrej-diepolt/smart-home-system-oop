package cz.cvut.fel.omo.model.event.handler;

import cz.cvut.fel.omo.model.event.DeviceEvent;
import cz.cvut.fel.omo.model.event.Event;
import cz.cvut.fel.omo.model.event.EventSeverity;
import cz.cvut.fel.omo.service.SmartHomeSystem;

/**
 * Handler for low severity events.
 * Logs low priority device events and adds them to the repair queue.
 */
public class LowEventHandler extends EventHandler {

    @Override
    protected boolean canHandle(Event event) {
        return event.getSeverity() == EventSeverity.LOW;
    }

    @Override
    protected void process(Event event) {
        System.out.println(event.getMessage());
        if (event instanceof DeviceEvent) {
            SmartHomeSystem.getInstance().getActiveRepairEvents().add(event);
            System.out.println("-> LOW EVENT logged for repair queue.");
        }
    }
}