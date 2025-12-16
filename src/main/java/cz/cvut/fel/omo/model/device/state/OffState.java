package cz.cvut.fel.omo.model.device.state;
import cz.cvut.fel.omo.model.device.Device;

/**
 * Represents the "off" state of a device.
 * In this state, the device is powered off and does not consume energy or decrease durability.
 * The device can be turned on or broken from this state.
 */
public class OffState implements DeviceState {

    @Override
    public DeviceState turnOn() {
        return new OnState();
    }

    @Override
    public DeviceState turnOff() {
        return this;
    }

    @Override
    public DeviceState breakDevice() {
        return new BrokenState();
    }

    @Override
    public DeviceState repair() {
        return this;
    }

    @Override
    public String getStateName() {
        return "OFF";
    }

    @Override
    public void use(Device device, double tickHours) {
    }
}
