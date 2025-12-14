package cz.cvut.fel.omo.model.observer;

public interface Observer {
    void update(String sensorType, double value);
}
