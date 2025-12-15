package cz.cvut.fel.omo.model.device;

import cz.cvut.fel.omo.model.device.factory.DeviceType;
import cz.cvut.fel.omo.model.device.state.DeviceState;
import cz.cvut.fel.omo.model.device.state.OffState;
import cz.cvut.fel.omo.model.event.DeviceEvent;
import cz.cvut.fel.omo.model.event.EventSeverity;
import cz.cvut.fel.omo.model.house.Room;
import cz.cvut.fel.omo.model.observer.Observable;
import cz.cvut.fel.omo.model.observer.Observer;
import cz.cvut.fel.omo.model.report.visitor.Visitable;
import cz.cvut.fel.omo.model.report.visitor.Visitor;
import cz.cvut.fel.omo.service.SmartHomeSystem;
import lombok.Getter;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

@Getter
public abstract class Device implements Observable, Visitable {
    private final int id;
    private final DeviceType type;
    @Setter
    private String customName;
    @Setter
    private Room room;
    private DeviceState state;
    private final List<Observer> observers;
    private double activeTimeInHours = 0;
    private int durability;
    private final int maxDurability;
    private final double powerConsumption;
    private double energyConsumed = 0;

    public Device(int id, DeviceType type) {
        this.id = id;
        this.type = type;
        this.state = new OffState();
        this.maxDurability = getMaxDurabilityForType(type);
        this.durability = maxDurability;
        this.powerConsumption = getPowerConsumptionForType(type);
        this.observers = new ArrayList<>();
    }

    // ========== Observable Pattern Metody ==========

    @Override
    public void registerObserver(Observer observer) {
        if (observer != null && !observers.contains(observer)) {
            observers.add(observer);
            System.out.println(String.format("Observer registered for %s", getName()));
        }
    }

    @Override
    public void removeObserver(Observer observer) {
        if (observers.remove(observer)) {
            System.out.println(String.format("Observer removed from %s", getName()));
        }
    }

    @Override
    public void notifyObservers() {
        String deviceInfo = String.format("%s:%s", getName(), getStateName());
        for (Observer observer : observers) {
            observer.update(deviceInfo, durability);
        }
    }

    // State pattern
    public void turnOn() {
        DeviceState oldState = this.state;
        this.state = state.turnOn();

        if (oldState != this.state) {
            this.activeTimeInHours = 0;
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
            SmartHomeSystem.getInstance().logEvent(
                new DeviceEvent(
                    String.format("CRITICAL: Device %s failed (Durability: %d).", getName(), durability),
                    EventSeverity.CRITICAL,
                    this
                )
            );
            notifyObservers();
        }
    }

    public void repair() {
        DeviceState oldState = this.state;
        this.state = state.repair();
        this.durability = maxDurability;
        System.out.println(String.format("%s has been repaired to full durability (%d)",
                getName(), maxDurability));

        if (oldState != this.state) {
            notifyObservers();
        }
    }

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

    public void use(double tickHours) {
        state.use(this,  tickHours);
    }

    // Room managment
    public void moveToRoom(Room newRoom) {
        if (newRoom != null) {
            newRoom.addDevice(this);
        } else if (this.room != null) {
            this.room.removeDevice(this);
        }
    }

    public Device setRoom(Room newRoom) {
        room = newRoom;
        return this;
    }

    // Name Managment
    public String getName() {
        return customName != null ? customName : (type.name() + id);
    }

    // Consumption
    public void addEnergyConsumed(double amount) {
        energyConsumed += amount;
    }

    public void decreaseDurability() {
        if (!isOn() || isBroken()) return;

        durability--;

        if (durability <= 0) {
            durability = 0;
            breakDevice();
            System.out.println(String.format("%s has worn out and broke down!", getName()));
        }
    }

    private int getMaxDurabilityForType(DeviceType type) {
        return switch (type) {
            case TV, LIGHTS -> 1000;
            case DISHWASHER, WASHER, AIR_CONDITIONER -> 500;
            case STOVE, THERMOSTAT -> 700;
            case WINDOW_SHADE -> 1500;
        };
    }

    private double getPowerConsumptionForType(DeviceType type) {
        return switch (type) {
            case TV -> 0.1;
            case LIGHTS -> 0.05;
            case DISHWASHER -> 1.0;
            case WASHER -> 0.5;
            case AIR_CONDITIONER -> 2.5;
            case STOVE -> 3.0;
            case THERMOSTAT -> 0.01;
            case WINDOW_SHADE -> 0.02;
        };
    }

    @Override
    public void accept(Visitor visitor) {
        visitor.visit(this);
    }
}