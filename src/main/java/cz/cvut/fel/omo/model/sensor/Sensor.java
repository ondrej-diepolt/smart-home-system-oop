package cz.cvut.fel.omo.model.sensor;

import cz.cvut.fel.omo.model.house.Room;
import cz.cvut.fel.omo.model.observer.Observable;
import cz.cvut.fel.omo.model.observer.Observer;
import lombok.Getter;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;


public abstract class Sensor implements Observable {
    private final long id;
    @Getter
    private final String type;
    @Getter
    @Setter
    private Room room;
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
            System.out.println(String.format(">> %s (ID %d) naměřil novou hodnotu: %.1f%n", this.type, this.id, this.currentValue));
            notifyObservers();
        } else {
            System.out.println(String.format(">> Hodnota senzoru " + this.type + " se nezměnila."));
        }
    }

    @Override
    public void registerObserver(Observer observer) {
        if (!observers.contains(observer)) {
            observers.add(observer);
            System.out.println(String.format("-> Pozorovatel zaregistrován u " + this.type));
        }
    }

    @Override
    public void removeObserver(Observer observer) {
        observers.remove(observer);
        System.out.println(String.format("-> Pozorovatel odregistrován od " + this.type));
    }

    @Override
    public void notifyObservers() {
        for (Observer observer : observers) {
            observer.update(this.type, this.currentValue);
        }
    }

    public void moveToRoom(Room newRoom) {
        if (newRoom != null) {
            newRoom.addSensor(this);
        } else if (this.room != null) {
            this.room.removeSensor(this);
        }
    }
}
