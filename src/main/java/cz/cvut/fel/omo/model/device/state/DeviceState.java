package cz.cvut.fel.omo.model.device.state;


public interface DeviceState {
    DeviceState turnOn();
    DeviceState turnOff();
    DeviceState breakDevice();
    DeviceState repair();

    String getStateName();
}