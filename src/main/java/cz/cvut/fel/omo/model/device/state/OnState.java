package cz.cvut.fel.omo.model.device.state;

import cz.cvut.fel.omo.model.device.Device;
import cz.cvut.fel.omo.model.device.factory.DeviceType;

/**
 * Represents the "on" state of a device.
 * In this state, the device consumes power, decreases durability,
 * and certain device types automatically turn off after a period of use.
 */
public class OnState implements DeviceState {

    @Override
    public DeviceState turnOn() {
        return this;
    }

    @Override
    public DeviceState turnOff() {
        return new OffState();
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
        return "ON";
    }

    @Override
    public void use(Device device, double tickHours) {
        double consumedEnergy = device.getPowerConsumption() * tickHours;
        device.addEnergyConsumed(consumedEnergy);

        if ( (device.getType() == DeviceType.STOVE) || (device.getType() == DeviceType.AIR_CONDITIONER) && device.getActiveTimeInHours() >= 1.0) {
            device.turnOff();
        }

        device.decreaseDurability();
    }
}