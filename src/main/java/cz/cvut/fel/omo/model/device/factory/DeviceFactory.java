package cz.cvut.fel.omo.model.device.factory;

import cz.cvut.fel.omo.exceptions.UnknownDeviceTypeException;
import cz.cvut.fel.omo.model.device.*;
import cz.cvut.fel.omo.model.house.Room;

/**
 * Factory class for creating instances of different Device types.
 * <p>
 * Provides methods to create devices with unique IDs and optionally assign them to a room.
 * Keeps track of how many devices have been created.
 */
public class DeviceFactory {
    /**
     * Counter used to assign unique IDs to devices created by the factory.
     * This static variable increments each time a new device is created.
     */
    private static int idCounter = 0;

    private DeviceFactory() {}
    /**
     * Creates a device of the specified type with a unique ID.
     *
     * @param type the type of the device to create
     * @return a new Device instance of the given type
     * @throws UnknownDeviceTypeException if the device type is not recognized
     */
    public static Device createDevice(DeviceType type) {
        int id = idCounter++;

        return switch (type) {
            case TV -> new TV(id);
            case DISHWASHER -> new Dishwasher(id);
            case WASHER -> new Washer(id);
            case LIGHTS -> new Lights(id);
            case AIR_CONDITIONER -> new AirConditioner(id);
            case STOVE -> new Stove(id);
            case THERMOSTAT -> new Thermostat(id);
            case WINDOW_SHADE -> new WindowShade(id);
            default -> throw new UnknownDeviceTypeException(type);
        };
    }

    /**
     * Creates a device of the specified type with a unique ID and moves it to the given room.
     *
     * @param type the type of the device to create
     * @param room the room to which the device will be assigned
     * @return a new Device instance of the given type assigned to the specified room
     * @throws UnknownDeviceTypeException if the device type is not recognized
     */
    public static Device createDevice(DeviceType type, Room room) {
        Device device = createDevice(type);
        device.moveToRoom(room);
        return device;
    }

    /**
     * Resets the device ID counter to zero.
     */
    public static void resetCounter() {
        idCounter = 0;
    }

    /**
     * Returns the total number of devices created so far.
     *
     * @return the count of created devices
     */
    public static int getCreatedCount() {
        return idCounter;
    }

}
