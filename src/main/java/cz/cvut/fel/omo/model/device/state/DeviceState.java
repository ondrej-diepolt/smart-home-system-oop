package cz.cvut.fel.omo.model.device.state;


import cz.cvut.fel.omo.model.device.Device;

public interface DeviceState {
    DeviceState turnOn();
    DeviceState turnOff();
    DeviceState breakDevice();
    DeviceState repair();

    String getStateName();
    void use(Device device, double tickHours);
}