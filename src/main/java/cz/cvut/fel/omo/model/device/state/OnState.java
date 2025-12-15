package cz.cvut.fel.omo.model.device.state;

import cz.cvut.fel.omo.model.device.Device;
import cz.cvut.fel.omo.model.device.factory.DeviceType;


public class OnState implements DeviceState {

    @Override
    public DeviceState turnOn() {
        //System.out.println("Device cannot be turned ON, it is already ON");
        return this;
    }

    @Override
    public DeviceState turnOff() {
        //System.out.println("Device turning OFF");
        return new OffState();
    }

    @Override
    public DeviceState breakDevice() {
        //System.out.println("Device is BROKEN!");
        return new BrokenState();
    }

    @Override
    public DeviceState repair() {
        //System.out.println("Device is not broken, no repair needed");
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