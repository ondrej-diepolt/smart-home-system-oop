package cz.cvut.fel.omo.service;

import cz.cvut.fel.omo.model.event.Event;
import cz.cvut.fel.omo.model.event.handler.*;
import cz.cvut.fel.omo.model.observer.Observer;
import cz.cvut.fel.omo.model.sports_equipment.pool.SportEquipmentPool;
import lombok.extern.java.Log;

import java.util.ArrayList;
import java.util.List;

@Log
public final class SmartHomeSystem implements Observer {
    private static SmartHomeSystem instance;
    private List<Event> events;
    private SportEquipmentPool sportEquipmentPool;
    private EventHandler eventChain;

    private SmartHomeSystem() {
        this.events = new ArrayList<Event>();
        this.sportEquipmentPool = new SportEquipmentPool();
        initializeEventChain();
    }

    /**
     * Observer metoda - reaguje na změny v Observable objektech
     * @param source typ zdroje ("TemperatureSensor", "TV", atd.)
     * @param value nová hodnota (pro senzory) nebo stav (pro zařízení)
     */
    @Override
    public void update(String source, double value) {
        // Pro SENZORY: value = naměřená hodnota
        if (source.contains("Sensor")) {
            handleSensorUpdate(source, value);
        }
        // TODO Pro DEVICE:
        else {
            handleDeviceUpdate(source, value);
        }
    }

    private void handleSensorUpdate(String sensorType, double value) {
        log.info(String.format("Sensor update: %s = %.1f", sensorType, value));
        // TODO Senzor logika
    }

    private void handleDeviceUpdate(String deviceInfo, double state) {
        log.info(String.format("Device update: %s", deviceInfo));
        // TODO: Parsovat deviceInfo a vytvořit DeviceEvent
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