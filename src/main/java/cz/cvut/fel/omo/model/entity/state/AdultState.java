package cz.cvut.fel.omo.model.entity.state;
import cz.cvut.fel.omo.model.device.factory.DeviceType;
import cz.cvut.fel.omo.model.sports_equipment.SportEquipment;

/**
 * Represents the "Adult" state of a person, allowing full capabilities.
 */
public class AdultState implements PersonState {

    public AdultState(){}

    @Override
    public PersonState child() {
        return new ChildState();
    }

    @Override
    public PersonState adult() {
        return this;
    }

    @Override
    public String getStateName() {
        return "Adult";
    }

    @Override
    public boolean canUseSportEquipment(Class<? extends SportEquipment> equipmentType) {
        return true;
    }

    @Override
    public boolean canControlDevice(DeviceType deviceType) {
        return true;
    }

    @Override
    public boolean canRepairDevices() {
        return true;
    }
}
