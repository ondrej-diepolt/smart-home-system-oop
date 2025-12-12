package cz.cvut.fel.omo.model.sensor;

import cz.cvut.fel.omo.model.sensor.observer.Observable;
import cz.cvut.fel.omo.model.sensor.observer.Observer;
import lombok.Getter;

import java.util.ArrayList;
import java.util.List;

public abstract class Sensor implements Observable {
    private final long id;
    @Getter
    private final String type;
    private final List<Observer> observers;

    private double currentValue;

    public Sensor(long id, String type) {
        this.id = id;
        this.type = type;
        this.observers = new ArrayList<>();
    }

    public abstract void measureData();

    protected void setCurrentValue(double newValue) {
        if (this.currentValue != newValue) {
            this.currentValue = newValue;
            System.out.printf(">> %s (ID %d) naměřil novou hodnotu: %.1f%n", this.type, this.id, this.currentValue);
            notifyObservers();
        } else {
            System.out.println(">> Hodnota senzoru " + this.type + " se nezměnila.");
        }
    }

    @Override
    public void registerObserver(Observer observer) {
        if (!observers.contains(observer)) {
            observers.add(observer);
            System.out.println("-> Pozorovatel zaregistrován u " + this.type);
        }
    }

    @Override
    public void removeObserver(Observer observer) {
        observers.remove(observer);
        System.out.println("-> Pozorovatel odregistrován od " + this.type);
    }

    @Override
    public void notifyObservers() {
        for (Observer observer : observers) {
            observer.update(this.type, this.currentValue);
        }
    }
}
