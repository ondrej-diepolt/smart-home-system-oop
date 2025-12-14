package cz.cvut.fel.omo.model.device;

import cz.cvut.fel.omo.model.device.factory.DeviceType;
import cz.cvut.fel.omo.model.device.state.DeviceState;
import cz.cvut.fel.omo.model.device.state.OffState;
import cz.cvut.fel.omo.model.house.Room;
import lombok.Getter;
import lombok.extern.java.Log;

@Log
@Getter
public abstract class Device {
    private final int id;
    private final DeviceType type;
    private String customName;
    private Room room;
    private DeviceState state;

    @Getter
    private int durability;
    private final int maxDurability;

    public Device(int id, DeviceType type) {
        this.id = id;
        this.type = type;
        this.state = new OffState();
        this.maxDurability = getMaxDurabilityForType(type);
        this.durability = maxDurability;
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
        this.state = state.repair();
        this.durability = maxDurability;
        log.info(String.format("%s has been repaired to full durability (%d)",
                getName(), maxDurability));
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
    private static int getMaxDurabilityForType(DeviceType type) {
        switch (type) {
            case TV:
            case LIGHTS:
                return 1000;

            case DISHWASHER:
            case WASHER:
            case AIR_CONDITIONER:
                return 500;

            case STOVE:
            case THERMOSTAT:
                return 700;

            case WINDOW_SHADE:
                return 1500;

            default:
                return 500;
        }
    }

    public void decreaseDurability() {
        if (!isOn()) {
            return;
        }

        if (isBroken()) {
            return;
        }

        durability--;

        if (durability <= 0) {
            durability = 0;
            breakDevice();
            log.warning(String.format("%s has worn out and broke down!", getName()));
        }
    }
}