package cz.cvut.fel.omo.service;

import cz.cvut.fel.omo.model.event.Event;
import cz.cvut.fel.omo.model.event.handler.*;
import cz.cvut.fel.omo.model.house.House;
import cz.cvut.fel.omo.model.observer.Observer;
import cz.cvut.fel.omo.model.report.visitor.TextFileReportVisitor;
import cz.cvut.fel.omo.model.sensor.Sensor;
import cz.cvut.fel.omo.model.sports_equipment.pool.SportEquipmentPool;
import lombok.Getter;
import lombok.Setter;
import lombok.extern.java.Log;

import java.util.ArrayList;
import java.util.List;

@Log
@Getter
@Setter
public final class SmartHomeSystem implements Observer {

    private static SmartHomeSystem instance;
    private List<Event> events;
    private SportEquipmentPool sportEquipmentPool;
    private EventHandler eventChain;
    private House house;
    private TextFileReportVisitor textFileReportVisitor;
    private int currentTick = 0;

    private SmartHomeSystem() {
        this.events = new ArrayList<>();
        this.sportEquipmentPool = new SportEquipmentPool();
        this.textFileReportVisitor = new TextFileReportVisitor();
        initializeEventChain();
    }

    public static SmartHomeSystem getInstance() {
        if (instance == null) {
            instance = new SmartHomeSystem();
        }
        return instance;
    }

    @Override
    public void update(String source, double value) {
        if (source.contains("Sensor")) {
            handleSensorUpdate(source, value);
        }
        else {
            handleDeviceUpdate(source, value);
        }
    }

    private void handleSensorUpdate(String sensorType, double value) {
        log.info(String.format("Sensor update: %s = %.1f", sensorType, value));
    }

    private void handleDeviceUpdate(String deviceInfo, double state) {
        log.info(String.format("Device update: %s, State: %s", deviceInfo, state));
    }

    public void registerSensor(Sensor sensor) {
        if (sensor == null) {
            log.warning("Cannot register null sensor");
            return;
        }
        sensor.registerObserver(this);
        log.info(String.format("Sensor %s registered", sensor.getType()));
    }

    private void registerAllSensors() {
        if (house == null) {
            log.warning("Cannot register sensors - house not set");
            return;
        }

        for (Sensor sensor : house.getAllSensors()) {
            registerSensor(sensor);
        }
        log.info("All sensors registered");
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

    public void generateReports() {
        textFileReportVisitor.visit(house);
        System.out.println("HOUSE CONFIGURATION REPORT GENERATED");
    }

    public void startSimulation(int i, double v) {

    }
}