package cz.cvut.fel.omo.model.device.state;
import cz.cvut.fel.omo.model.device.Device;

/**
 * Represents the "broken" state of a device.
 * In this state, the device cannot be turned on or off.
 * Repairing the device transitions it to the OFF state.
 */
public class BrokenState implements DeviceState {

    @Override
    public DeviceState turnOn() {
        return this;
    }

    @Override
    public DeviceState turnOff() {
        return this;
    }

    @Override
    public DeviceState breakDevice() {
        return this;
    }

    @Override
    public DeviceState repair() {
        return new OffState();
    }

    @Override
    public String getStateName() {
        return "BROKEN";
    }

    @Override
    public void use(Device device, double tickHours) {
    }
}
