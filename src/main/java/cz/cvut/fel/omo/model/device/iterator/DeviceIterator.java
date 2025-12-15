package cz.cvut.fel.omo.model.device.iterator;

import cz.cvut.fel.omo.model.device.Device;
import cz.cvut.fel.omo.model.house.Floor;
import cz.cvut.fel.omo.model.house.House;
import cz.cvut.fel.omo.model.house.Room;

import java.util.Iterator;
import java.util.NoSuchElementException;

public class DeviceIterator implements Iterator<Device> {

    private final Iterator<Floor> floorIterator;
    private Iterator<Room> roomIterator;
    private Iterator<Device> deviceIterator;

    public DeviceIterator(House house) {
        this.floorIterator = house.getFloors().iterator();
        this.roomIterator = null;
        this.deviceIterator = null;
    }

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

    @Override
    public Device next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        return deviceIterator.next();
    }
}