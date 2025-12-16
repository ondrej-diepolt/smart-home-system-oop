package cz.cvut.fel.omo.model.entity.state;

import cz.cvut.fel.omo.model.device.factory.DeviceType;
import cz.cvut.fel.omo.model.sports_equipment.*;

/**
 * Represents the "Child" state of a person, restricting some actions.
 */
public class ChildState implements PersonState {

    public ChildState() {}

    @Override
    public PersonState child() {
        return this;
    }

    @Override
    public PersonState adult() {
        return new AdultState();
    }

    @Override
    public String getStateName() {
        return "Child";
    }

    @Override
    public boolean canUseSportEquipment(Class<? extends SportEquipment> equipmentType) {
        if (equipmentType == null) {
            return false;
        }

        return !equipmentType.equals(Skis.class);
    }

    @Override
    public boolean canRepairDevices() {
        return false;
    }

    @Override
    public boolean canControlDevice(DeviceType deviceType) {
        if (deviceType == null) {
            return false;
        }

        return switch (deviceType) {
            case TV, LIGHTS, WINDOW_SHADE -> true;
            case STOVE, DISHWASHER, WASHER, AIR_CONDITIONER, THERMOSTAT -> false;
        };
    }
}
