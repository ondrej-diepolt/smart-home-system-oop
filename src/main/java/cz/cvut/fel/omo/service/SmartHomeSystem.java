package cz.cvut.fel.omo.service;

import cz.cvut.fel.omo.model.Event;

import java.util.ArrayList;
import java.util.List;

public final class SmartHomeSystem {
    private static SmartHomeSystem instance;
    private List<Event> events;

    private SmartHomeSystem() {
        this.events = new ArrayList<Event>();
    }

    public static SmartHomeSystem getInstance() {
        if (instance == null) {
            instance = new SmartHomeSystem();
        }
        return instance;
    }

    public void logEvent(Event event) {
        events.add(event);
    }

    public List<Event> getEvents() {
        return new ArrayList<>(events);
    }

    public void generateReport(ReportType type) {
        // TODO: implementace až budeme mít Visitor pattern
    }
}