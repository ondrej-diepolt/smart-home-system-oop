package cz.cvut.fel.omo.model.sensor.observer;

public interface Observer {
    void update(String sensorType, double value);
}
