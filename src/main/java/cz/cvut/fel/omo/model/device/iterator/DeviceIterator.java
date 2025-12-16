package cz.cvut.fel.omo.model.device.iterator;

import cz.cvut.fel.omo.model.device.Device;
import cz.cvut.fel.omo.model.house.Floor;
import cz.cvut.fel.omo.model.house.House;
import cz.cvut.fel.omo.model.house.Room;

import java.util.Iterator;
import java.util.NoSuchElementException;

/**
 * Iterator over all devices in a given house.
 * <p>
 * This iterator traverses all floors of the house, then all rooms on each floor,
 * and finally all devices within each room, returning devices one by one.
 */
public class DeviceIterator implements Iterator<Device> {
    /**
     * Iterator over the floors of the house.
     */
    private final Iterator<Floor> floorIterator;
    /**
     * Iterator over the rooms on the current floor.
     */
    private Iterator<Room> roomIterator;
    /**
     * Iterator over the devices in the current room.
     */
    private Iterator<Device> deviceIterator;

    /**
     * Constructs a DeviceIterator for the specified house.
     *
     * @param house the house whose devices are to be iterated over
     */
    public DeviceIterator(House house) {
        this.floorIterator = house.getFloors().iterator();
        this.roomIterator = null;
        this.deviceIterator = null;
    }

    /**
     * Checks if there are more devices to iterate over.
     *
     * @return true if there is at least one more device, false otherwise
     */
    @Override
    public boolean hasNext() {
        while (true) {
            if (deviceIterator != null && deviceIterator.hasNext()) {
                return true;
            }

            if (roomIterator != null && roomIterator.hasNext()) {
                Room room = roomIterator.next();
                deviceIterator = room.getDevices().iterator();
                continue;
            }

            if (floorIterator.hasNext()) {
                Floor floor = floorIterator.next();
                roomIterator = floor.getRooms().iterator();
                continue;
            }

            return false;
        }
    }

    /**
     * Returns the next device in the iteration.
     *
     * @return the next Device object
     * @throws NoSuchElementException if no more devices are available
     */
    @Override
    public Device next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        return deviceIterator.next();
    }
}