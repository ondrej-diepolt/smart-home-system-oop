package cz.cvut.fel.omo.model.entity;

import cz.cvut.fel.omo.model.device.Device;
import cz.cvut.fel.omo.model.entity.state.PersonState;
import cz.cvut.fel.omo.model.event.DeviceEvent;
import cz.cvut.fel.omo.model.event.EventSeverity;
import cz.cvut.fel.omo.model.event.PersonEvent;
import cz.cvut.fel.omo.model.house.Room;
import cz.cvut.fel.omo.model.sports_equipment.SportEquipment;
import cz.cvut.fel.omo.service.SmartHomeSystem;
import lombok.Getter;
import lombok.Setter;

@Getter
public class Person extends Entity {
    private SportEquipment currentEquipment;
    private boolean isWaitingForEquipment = false;

    private Class<? extends SportEquipment> waitingForType;

    @Setter
    private PersonState state;

    public Person(String name, PersonState state) {
        super(name);
        this.state = state;
    }

    public void moveToRoom(Room room) {
        if (room == null) {
            return;
        }
        SmartHomeSystem.getInstance().logEvent(
                new PersonEvent(
                        String.format("%s (%s) se přesunul do místnosti: %s.", name, getPersonStateName(), room.getName()),
                        EventSeverity.INFO,
                        name
                )
        );
        this.setCurrentRoom(room);
    }

    public void turnOnDevice(Device device) {
        if (device == null) {
            System.out.println(String.format("%s attempted to turn on null device", name));
            return;
        }

        if (!this.state.canControlDevice(device.getType())) {
            System.out.println(String.format("%s (%s) is not allowed to turn on %s",
                    name,
                    state.getStateName(),
                    device.getName()));
            return;
        }
        device.turnOn();
        SmartHomeSystem.getInstance().logEvent(
            new DeviceEvent(
                String.format("%s (%s) zapnul zařízení: %s.", name, getPersonStateName(), device.getName()),
                EventSeverity.INFO,
                device
            )
        );
        System.out.println(String.format("%s turned on %s", name, device.getName()));
    }

    public void turnOffDevice(Device device) {
        if (device == null) {
            System.out.println(String.format("%s attempted to turn off null device", name));
            return;
        }

        if (!this.state.canControlDevice(device.getType())) {
            System.out.println(String.format("%s (%s) is not allowed to turn off %s",
                    name,
                    state.getStateName(),
                    device.getName()));
            return;
        }

        device.turnOff();
        SmartHomeSystem.getInstance().logEvent(
            new DeviceEvent(
                String.format("%s (%s) vypnul zařízení: %s.", name, getPersonStateName(), device.getName()),
                EventSeverity.INFO,
                device
            )
        );
        System.out.println(String.format("%s turned off %s", name, device.getName()));
    }

    public void repairDevice(Device device) {
        if (device == null) {
            System.out.println(String.format("%s attempted to repair null device", name));
            return;
        }

        if (!this.state.canRepairDevices()) {
            System.out.println(String.format("%s (%s) is not allowed to repair devices",
                    name,
                    state.getStateName()));
            return;
        }

        device.repair();
        SmartHomeSystem.getInstance().logEvent(
            new DeviceEvent(
                String.format("%s (%s) opravil zařízení: %s (Max Durability).", name, getPersonStateName(), device.getName()),
                EventSeverity.HIGH,
                device
            )
        );
        System.out.println(String.format("%s repaired %s", name, device.getName()));
    }


    //Equipment managment
    public void gainEquipment(SportEquipment equipment) {
        if (equipment == null) {
            System.out.println(String.format("%s attempted to acquire null equipment", name));
            return;
        }

        if (currentEquipment != null) {
            System.out.println(String.format("%s already has equipment: %s", name, currentEquipment.getName()));
            return;
        }

        this.currentEquipment = equipment;
        this.isWaitingForEquipment = false;
        this.waitingForType = null;
        System.out.println(String.format("%s acquired %s (ID: %d)", name, equipment.getName(), equipment.getId()));
    }

    public SportEquipment returnEquipment() {
        if (currentEquipment == null) {
            System.out.println(String.format("%s has no equipment to release", name));
            return null;
        }

        SportEquipment released = this.currentEquipment;
        this.currentEquipment = null;
        System.out.println(String.format("%s released %s (ID: %d)", name, released.getName(), released.getId()));
        return released;
    }

    public boolean hasEquipment() {
        return currentEquipment != null;
    }

    public void startWaitingFor(Class<? extends SportEquipment> equipmentType) {
        if (equipmentType == null) {
            System.out.println(String.format("%s attempted to wait for null equipment type", name));
            return;
        }

        this.isWaitingForEquipment = true;
        this.waitingForType = equipmentType;
        System.out.println(String.format("%s is now waiting for %s", name, equipmentType.getSimpleName()));
    }

    public void stopWaiting() {
        if (isWaitingForEquipment) {
            System.out.println(String.format("%s stopped waiting for %s", name,
                    waitingForType != null ? waitingForType.getSimpleName() : "equipment"));
        }
        this.isWaitingForEquipment = false;
        this.waitingForType = null;
    }

    public void toChild(){
        this.state = state.child();
    }

    public void toAdult(){
        this.state = state.adult();
    }

    public String getPersonStateName(){
        return state.getStateName();
    }

}
