package cz.cvut.fel.omo.model.event.handler;

import cz.cvut.fel.omo.model.event.DeviceEvent;
import cz.cvut.fel.omo.model.event.Event;
import cz.cvut.fel.omo.model.event.EventSeverity;
import cz.cvut.fel.omo.service.SmartHomeSystem;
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
        if (event instanceof DeviceEvent) {
            SmartHomeSystem.getInstance().getActiveRepairEvents().add(event);
            System.out.println("-> CRITICAL EVENT logged for repair queue.");
        }
    }
}
