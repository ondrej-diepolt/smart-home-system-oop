package cz.cvut.fel.omo.model.device.factory;

import cz.cvut.fel.omo.model.device.*;
import cz.cvut.fel.omo.model.house.Room;


public class DeviceFactory {
    private static int idCounter = 0;

    private DeviceFactory() {}

    public static Device createDevice(DeviceType type) {
        int id = idCounter++;

        switch (type) {
            case TV:
                return new TV(id);
            case DISHWASHER:
                return new Dishwasher(id);
            case WASHER:
                return new Washer(id);
            case FRIDGE:
                return new Fridge(id);
            case LIGHTS:
                return new Lights(id);
            case AIR_CONDITIONER:
                return new AirConditioner(id);
            case STOVE:
                return new Stove(id);
            case THERMOSTAT:
                return new Thermostat(id);
            case WINDOW_SHADE:
                return new WindowShade(id);
            default:
                throw new IllegalArgumentException("Unknown device type: " + type);
        }
    }

    public static Device createDevice(DeviceType type, Room room) {
        Device device = createDevice(type);
        device.setRoom(room);
        return device;
    }

    public static void resetCounter() {
        idCounter = 0;
    }

    public static int getCreatedCount() {
        return idCounter;
    }

}
