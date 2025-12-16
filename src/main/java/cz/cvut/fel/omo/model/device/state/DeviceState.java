package cz.cvut.fel.omo.model.device.state;


import cz.cvut.fel.omo.model.device.Device;

/**
 * Interface representing the state of a device.
 * Defines methods to change the device's state and to use the device.
 */
public interface DeviceState {
    /**
     * Attempts to turn the device on.
     *
     * @return the new device state after the attempt to turn on
     */
    DeviceState turnOn();
    /**
     * Attempts to turn the device off.
     *
     * @return the new device state after the attempt to turn off
     */
    DeviceState turnOff();
    /**
     * Attempts to break the device (set its state to broken).
     *
     * @return the new device state after breaking
     */
    DeviceState breakDevice();
    /**
     * Attempts to repair the device.
     *
     * @return the new device state after repair
     */
    DeviceState repair();

    /**
     * Returns the name of the current device state.
     *
     * @return the state name (e.g. "ON", "OFF", "BROKEN")
     */
    String getStateName();

    /**
     * Simulates the usage of the device for a given period.
     *
     * @param device the device being used
     * @param tickHours the number of hours the device is used
     */
    void use(Device device, double tickHours);
}