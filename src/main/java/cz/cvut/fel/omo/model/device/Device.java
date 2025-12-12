package cz.cvut.fel.omo.model.device;

import cz.cvut.fel.omo.model.device.factory.DeviceType;
import cz.cvut.fel.omo.model.device.state.DeviceState;
import cz.cvut.fel.omo.model.device.state.OffState;
import cz.cvut.fel.omo.model.house.Room;
import lombok.Getter;

@Getter
public abstract class Device {
    private final int id;
    private final DeviceType type;
    private String customName;
    private Room room;
    private DeviceState state;

    public Device(int id, DeviceType type) {
        this.id = id;
        this.type = type;
        this.state = new OffState();
    }

    // State Hlavní Metody!
    public void turnOn() {
        this.state = state.turnOn();
    }

    public void turnOff() {
        this.state = state.turnOff();
    }

    public void breakDevice() {
        this.state = state.breakDevice();
    }

    public void repair() {
        // TODO Přidat logiku aby mohl opravovat jen Adult
        this.state = state.repair();
    }

    // State pomocné Metody!

    public String getStateName() {
        return state.getStateName();
    }

    public boolean isOn() {
        return state.getStateName().equals("ON");
    }

    public boolean isOff() {
        return state.getStateName().equals("OFF");
    }

    public boolean isBroken() {
        return state.getStateName().equals("BROKEN");
    }

    // Room managment

    public void setRoom(Room room) {
        this.room = room;
    }

    public void moveToRoom(Room newRoom) {
        if (newRoom != null) {
            newRoom.addDevice(this);
        } else if (this.room != null) {
            this.room.removeDevice(this);
        }
    }

    // Name Managment

    public String getName() {
        return customName != null ? customName : (type.name() + id);
    }

    public void setCustomName(String customName) {
        this.customName = customName;
    }

    // TODO Spotřeba energie, životnost?
}