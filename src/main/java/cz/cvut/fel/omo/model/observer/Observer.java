package cz.cvut.fel.omo.model.observer;


/**
 * Observer interface as part of the Observer design pattern.
 * <p>
 * Implementing classes react to updates from observable subjects.
 */
public interface Observer {
    /**
     * Called when the observed subject changes its state.
     *
     * @param sensorType type of the sensor that triggered the update
     * @param value      new measured value
     */
    void update(String sensorType, double value);
}
