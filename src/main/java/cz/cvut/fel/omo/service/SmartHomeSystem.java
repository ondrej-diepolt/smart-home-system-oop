package cz.cvut.fel.omo.service;

import cz.cvut.fel.omo.model.device.Device;
import cz.cvut.fel.omo.model.device.factory.DeviceFactory;
import cz.cvut.fel.omo.model.device.factory.DeviceType;
import cz.cvut.fel.omo.model.event.Event;
import cz.cvut.fel.omo.model.event.handler.*;
import cz.cvut.fel.omo.model.house.House;
import cz.cvut.fel.omo.model.house.Room;
import cz.cvut.fel.omo.model.observer.Observer;
import cz.cvut.fel.omo.model.sensor.Sensor;
import cz.cvut.fel.omo.model.sports_equipment.pool.SportEquipmentPool;
import lombok.Getter;
import lombok.extern.java.Log;

import java.util.ArrayList;
import java.util.List;

@Log
public final class SmartHomeSystem implements Observer {

    private static SmartHomeSystem instance;
    private List<Event> events;
    private SportEquipmentPool sportEquipmentPool;
    private EventHandler eventChain;

    @Getter
    private House house;
    @Getter
    private int currentTick = 0;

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

    // Vytváření objektu přes Device factory + rovnou přidání observeru
    // TODO Dává to takhle smysl? :D
    public Device createAndRegisterDevice(DeviceType type, Room room) {
        Device device = DeviceFactory.createDevice(type, room);
        device.registerObserver(this);
        return device;
    }

    public static SmartHomeSystem getInstance() {
        if (instance == null) {
            instance = new SmartHomeSystem();
        }
        return instance;
    }

    public void setHouse(House house) {
        this.house = house;
        log.info("House set for simulation: " + house.getAddress());
        registerAllSensors();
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

    public List<Event> getEvents() {
        return new ArrayList<>(events);
    }

    public void simulate() {

    }
}