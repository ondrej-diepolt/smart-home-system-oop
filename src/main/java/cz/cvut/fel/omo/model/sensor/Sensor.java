package cz.cvut.fel.omo.model.sensor;

import cz.cvut.fel.omo.model.house.Room;
import cz.cvut.fel.omo.model.observer.Observable;
import cz.cvut.fel.omo.model.observer.Observer;
import lombok.Getter;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

/**
 * Abstract base class representing a sensor in the smart home.
 * <p>
 * Implements the {@link Observable} interface as part of the Observer pattern.
 * Sensors measure data and notify registered observers when the measured value changes.
 */
@Getter
@Setter
public abstract class Sensor implements Observable {
    /** Unique identifier of the sensor */
    private final long id;
    /** Sensor type identifier */
    private final String type;
    /** Room where the sensor is currently located */
    private Room room;
    /** Registered observers */
    private final List<Observer> observers;
    /** Last measured sensor value */
    private double currentValue;

    /**
     * Creates a new sensor.
     *
     * @param id   unique sensor identifier
     * @param type sensor type name
     */
    public Sensor(long id, String type) {
        this.id = id;
        this.type = type;
        this.observers = new ArrayList<>();
    }

    /**
     * Measures sensor data.
     * <p>
     * Concrete sensor implementations define how the data is measured.
     */
    public abstract void measureData();

    /**
     * Updates the current sensor value.
     * <p>
     * Observers are notified only if the value has changed.
     *
     * @param newValue newly measured value
     */
    protected void setCurrentValue(double newValue) {
        if (this.currentValue != newValue) {
            this.currentValue = newValue;
            System.out.println(String.format(">> %s (ID %d) naměřil novou hodnotu: %.1f%n", this.type, this.id, this.currentValue));
            notifyObservers();
        } else {
            System.out.println(String.format(">> Hodnota senzoru " + this.type + " se nezměnila."));
        }
    }

    /**
     * Registers an observer to this sensor.
     *
     * @param observer observer to register
     */
    @Override
    public void registerObserver(Observer observer) {
        if (!observers.contains(observer)) {
            observers.add(observer);
            System.out.println(String.format("-> Pozorovatel zaregistrován u " + this.type));
        }
    }

    /**
     * Removes a registered observer.
     *
     * @param observer observer to remove
     */
    @Override
    public void removeObserver(Observer observer) {
        observers.remove(observer);
        System.out.println(String.format("-> Pozorovatel odregistrován od " + this.type));
    }

    /**
     * Notifies all registered observers about value change.
     */
    @Override
    public void notifyObservers() {
        for (Observer observer : observers) {
            observer.update(this.type, this.currentValue);
        }
    }
}
