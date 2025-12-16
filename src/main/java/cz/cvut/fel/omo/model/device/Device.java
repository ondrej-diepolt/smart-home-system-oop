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

/**
 * Abstract base class representing a device in the smart home system.
 * Implements observable pattern to notify observers about state changes,
 * and visitor pattern for reporting purposes.
 *
 * Each device has an id, type, current state, durability, power consumption,
 * and tracks energy consumption and active time.
 */
@Getter
public abstract class Device implements Observable, Visitable {
    /** Unique identifier of the device */
    private final int id;
    /** Device type enum */
    private final DeviceType type;
    /** Custom user-set name for the device */
    @Setter
    private String customName;
    /** Room in which the device is located */
    @Setter
    private Room room;
    /** Current state of the device (on, off, broken, etc.) */
    private DeviceState state;
    /** List of observers subscribed to this device */
    private final List<Observer> observers;
    /** Active time in hours since last turned on */
    private double activeTimeInHours = 0;
    /** Current durability of the device */
    private int durability;
    /** Maximum durability for the device type */
    private final int maxDurability;
    /** Power consumption rate (kW) of the device */
    private final double powerConsumption;
    /** Total energy consumed by this device */
    private double energyConsumed = 0;

    /**
     * Constructs a device with given id and type.
     * Initializes default state and device properties based on type.
     *
     * @param id unique device identifier
     * @param type type of device (enum)
     */
    public Device(int id, DeviceType type) {
        this.id = id;
        this.type = type;
        this.state = new OffState();
        this.maxDurability = getMaxDurabilityForType(type);
        this.durability = maxDurability;
        this.powerConsumption = getPowerConsumptionForType(type);
        this.observers = new ArrayList<>();
    }

    /**
     * Registers an observer to receive updates about this device.
     *
     * @param observer the observer to register
     */
    @Override
    public void registerObserver(Observer observer) {
        if (observer != null && !observers.contains(observer)) {
            observers.add(observer);
            System.out.println(String.format("Observer registered for %s", getName()));
        }
    }

    /**
     * Removes a previously registered observer.
     *
     * @param observer the observer to remove
     */
    @Override
    public void removeObserver(Observer observer) {
        if (observers.remove(observer)) {
            System.out.println(String.format("Observer removed from %s", getName()));
        }
    }

    /**
     * Notifies all registered observers about a state change.
     */
    @Override
    public void notifyObservers() {
        String deviceInfo = String.format("%s:%s", getName(), getStateName());
        for (Observer observer : observers) {
            observer.update(deviceInfo, durability);
        }
    }

    /**
     * Turns the device on.
     * Resets active time and notifies observers if state changes.
     */
    public void turnOn() {
        DeviceState oldState = this.state;
        this.state = state.turnOn();

        if (oldState != this.state) {
            this.activeTimeInHours = 0;
            notifyObservers();
        }
    }

    /**
     * Turns the device off.
     * Notifies observers if state changes.
     */
    public void turnOff() {
        DeviceState oldState = this.state;
        this.state = state.turnOff();

        if (oldState != this.state) {
            notifyObservers();
        }
    }

    /**
     * Breaks the device (changes state to broken),
     * logs a critical event and notifies observers.
     */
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

    /**
     * Repairs the device to full durability and updates state.
     */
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

    /**
     * Returns the current state name of the device.
     *
     * @return state name as string
     */
    public String getStateName() {
        return state.getStateName();
    }

    /**
     * Checks if the device is currently on.
     *
     * @return true if on, false otherwise
     */
    public boolean isOn() {
        return state.getStateName().equals("ON");
    }

    /**
     * Checks if the device is currently off.
     *
     * @return true if off, false otherwise
     */
    public boolean isOff() {
        return state.getStateName().equals("OFF");
    }

    /**
     * Checks if the device is broken.
     *
     * @return true if broken, false otherwise
     */
    public boolean isBroken() {
        return state.getStateName().equals("BROKEN");
    }

    /**
     * Uses the device for a given time period in hours.
     *
     * @param tickHours time in hours the device is used
     */
    public void use(double tickHours) {
        state.use(this,  tickHours);
    }

    /**
     * Moves the device to a new room.
     *
     * @param newRoom the room to move the device to
     */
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


    /**
     * Returns the device name, custom name if set, otherwise default type + id.
     *
     * @return device name as string
     */
    public String getName() {
        return customName != null ? customName : (type.name() + id);
    }

    /**
     * Adds energy consumed by this device.
     *
     * @param amount energy amount in kWh
     */
    public void addEnergyConsumed(double amount) {
        energyConsumed += amount;
    }

    /**
     * Decreases durability by one if device is on and not broken.
     * If durability reaches zero, device breaks down.
     */
    public void decreaseDurability() {
        if (!isOn() || isBroken()) return;

        durability--;

        if (durability <= 0) {
            durability = 0;
            breakDevice();
            System.out.println(String.format("%s has worn out and broke down!", getName()));
        }
    }

    /**
     * Returns max durability for given device type.
     *
     * @param type device type
     * @return max durability integer value
     */
    private int getMaxDurabilityForType(DeviceType type) {
        return switch (type) {
            case TV, LIGHTS -> 1000;
            case DISHWASHER, WASHER, AIR_CONDITIONER -> 500;
            case STOVE, THERMOSTAT -> 700;
            case WINDOW_SHADE -> 1500;
        };
    }

    /**
     * Returns power consumption rate for given device type.
     *
     * @param type device type
     * @return power consumption in kW
     */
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

    /**
     * Accepts a visitor to visit this device (Visitor pattern).
     *
     * @param visitor visitor instance
     */
    @Override
    public void accept(Visitor visitor) {
        visitor.visit(this);
    }
}