package cz.cvut.fel.omo.service;

import cz.cvut.fel.omo.model.event.Event;
import cz.cvut.fel.omo.model.event.handler.*;
import cz.cvut.fel.omo.model.sports_equipment.pool.SportEquipmentPool;

import java.util.ArrayList;
import java.util.List;

public final class SmartHomeSystem {
    private static SmartHomeSystem instance;
    private List<Event> events;
    private SportEquipmentPool sportEquipmentPool;
    private EventHandler eventChain;

    private SmartHomeSystem() {
        this.events = new ArrayList<Event>();
        this.sportEquipmentPool = new SportEquipmentPool();
        initializeEventChain();
    }

    public static SmartHomeSystem getInstance() {
        if (instance == null) {
            instance = new SmartHomeSystem();
        }
        return instance;
    }

    private void initializeEventChain() {
        EventHandler critical = new CriticalEventHandler();
        EventHandler high = new HighEventHandler();
        EventHandler medium = new MediumEventHandler();
        EventHandler low = new LowEventHandler();
        EventHandler info = new InfoEventHandler();

        critical.setNext(high);
        high.setNext(medium);
        medium.setNext(low);
        low.setNext(info);

        this.eventChain = critical;
    }

    public void logEvent(Event event) {
        events.add(event);
        eventChain.handle(event);
    }

    public List<Event> getEvents() {
        return new ArrayList<>(events);
    }
}