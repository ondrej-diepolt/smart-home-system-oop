package cz.cvut.fel.omo.model.entity.state;

import cz.cvut.fel.omo.model.device.factory.DeviceType;
import cz.cvut.fel.omo.model.sports_equipment.*;

import static cz.cvut.fel.omo.model.device.factory.DeviceType.*;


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

        if (equipmentType.equals(Skis.class)) {
            return false;
        }

        return true;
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

        // Child MŮŽE ovládat tyto bezpečná zařízení:
        switch (deviceType) {
            case TV:
            case LIGHTS:
            case WINDOW_SHADE:
                return true;

            // Child NEMŮŽE ovládat zařízení:
            case STOVE:
            case DISHWASHER:
            case WASHER:
            case AIR_CONDITIONER:
            case THERMOSTAT:
                return false;

            default:
                return false;
        }
    }
}
