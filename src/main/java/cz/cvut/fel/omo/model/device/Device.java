package cz.cvut.fel.omo.model.device;

import cz.cvut.fel.omo.model.device.factory.DeviceType;
import cz.cvut.fel.omo.model.device.state.DeviceState;
import cz.cvut.fel.omo.model.device.state.OffState;
import cz.cvut.fel.omo.model.house.Room;
import cz.cvut.fel.omo.model.observer.Observable;
import cz.cvut.fel.omo.model.observer.Observer;
import lombok.Getter;
import lombok.extern.java.Log;

import java.util.ArrayList;
import java.util.List;

@Log
@Getter
public abstract class Device implements Observable {
    private final int id;
    private final DeviceType type;
    private String customName;
    private Room room;
    private DeviceState state;
    private final List<Observer> observers;

    @Getter
    private int durability;
    private final int maxDurability;

    public Device(int id, DeviceType type) {
        this.id = id;
        this.type = type;
        this.state = new OffState();
        this.maxDurability = getMaxDurabilityForType(type);
        this.durability = maxDurability;
        this.observers = new ArrayList<>();
    }

    // ========== Observable Pattern Metody ==========

    @Override
    public void registerObserver(Observer observer) {
        if (observer != null && !observers.contains(observer)) {
            observers.add(observer);
            log.info(String.format("Observer registered for %s", getName()));
        }
    }

    @Override
    public void removeObserver(Observer observer) {
        if (observers.remove(observer)) {
            log.info(String.format("Observer removed from %s", getName()));
        }
    }

    @Override
    public void notifyObservers() {
        String deviceInfo = String.format("%s:%s", getName(), getStateName());
        for (Observer observer : observers) {
            observer.update(deviceInfo, durability);
        }
    }

    // State Hlavní Metody!
    public void turnOn() {
        DeviceState oldState = this.state;
        this.state = state.turnOn();

        if (oldState != this.state) {
            notifyObservers();
        }
    }

    public void turnOff() {
        DeviceState oldState = this.state;
        this.state = state.turnOff();

        if (oldState != this.state) {
            notifyObservers();
        }
    }

    public void breakDevice() {
        DeviceState oldState = this.state;
        this.state = state.breakDevice();
        if (oldState != this.state) {
            notifyObservers();
        }
    }

    public void repair() {
        DeviceState oldState = this.state;
        this.state = state.repair();
        this.durability = maxDurability;
        log.info(String.format("%s has been repaired to full durability (%d)",
                getName(), maxDurability));

        if (oldState != this.state) {
            notifyObservers();
        }
    }

    // State pomocné Metody!

    public String getStateName() {
        return state.getStateName();
    }

    public boolean isOn() {
        return state.getStateName().equals("ON");
    }

    public boolean isOff() {
        return state.getStateName().equals("OFF");
    }

    public boolean isBroken() {
        return state.getStateName().equals("BROKEN");
    }

    // Room managment

    public void setRoom(Room room) {
        this.room = room;
    }

    public void moveToRoom(Room newRoom) {
        if (newRoom != null) {
            newRoom.addDevice(this);
        } else if (this.room != null) {
            this.room.removeDevice(this);
        }
    }

    // Name Managment

    public String getName() {
        return customName != null ? customName : (type.name() + id);
    }

    public void setCustomName(String customName) {
        this.customName = customName;
    }

    // TODO Spotřeba energie, životnost?
    private static int getMaxDurabilityForType(DeviceType type) {
        switch (type) {
            case TV:
            case LIGHTS:
                return 1000;

            case DISHWASHER:
            case WASHER:
            case AIR_CONDITIONER:
                return 500;

            case STOVE:
            case THERMOSTAT:
                return 700;

            case WINDOW_SHADE:
                return 1500;

            default:
                return 500;
        }
    }

    public void decreaseDurability() {
        if (!isOn()) {
            return;
        }

        if (isBroken()) {
            return;
        }

        durability--;

        if (durability <= 0) {
            durability = 0;
            breakDevice();
            log.warning(String.format("%s has worn out and broke down!", getName()));
        }
    }
}