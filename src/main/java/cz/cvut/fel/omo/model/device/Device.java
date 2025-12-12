package cz.cvut.fel.omo.model.device;

import cz.cvut.fel.omo.model.device.state.DeviceState;
import cz.cvut.fel.omo.model.house.Room;

public abstract class Device {
    private final int id;
    private String name;
    private Room room;
    private DeviceState state;

    public Device(int id, String name) {
        this.id = id;
        this.name = name;
    }

    public void setRoom(Room room) {
        this.room = room;
    }

    public int getId() {
        return id;
    }

    public Room getRoom() {
        return room;
    }

    public String getName() {
        return name;
    }

    // TODO: State pattern metody
}
