package cz.cvut.fel.omo.model.device;

import cz.cvut.fel.omo.model.device.state.DeviceState;
import cz.cvut.fel.omo.model.device.state.OffState;
import cz.cvut.fel.omo.model.house.Room;
import lombok.Getter;

@Getter
public abstract class Device {
    private final int id;
    private String name;
    private Room room;
    private DeviceState state;

    public Device(int id, String name) {
        this.id = id;
        this.name = name;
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


}
