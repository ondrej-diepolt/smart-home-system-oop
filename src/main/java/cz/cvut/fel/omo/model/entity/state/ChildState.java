package cz.cvut.fel.omo.model.entity.state;

import cz.cvut.fel.omo.model.sports_equipment.*;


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
}
