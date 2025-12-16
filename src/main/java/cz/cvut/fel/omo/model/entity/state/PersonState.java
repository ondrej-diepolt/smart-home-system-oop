package cz.cvut.fel.omo.model.entity.state;

import cz.cvut.fel.omo.model.device.factory.DeviceType;
import cz.cvut.fel.omo.model.sports_equipment.SportEquipment;

/**
 * Interface representing the state of a Person,
 * defining capabilities and behaviors based on state.
 */
public interface PersonState {
    /**
     * Returns the child state of a person.
     *
     * @return child state
     */
    PersonState child();
    /**
     * Returns the adult state of a person.
     *
     * @return adult state
     */
    PersonState adult();
    /**
     * Returns the name of the state.
     *
     * @return state name
     */
    String getStateName();
    /**
     * Checks if the person can use a specific type of sport equipment.
     *
     * @param equipmentType the sport equipment class
     * @return true if allowed, false otherwise
     */
    boolean canUseSportEquipment(Class<? extends SportEquipment> equipmentType);
    /**
     * Checks if the person can control a device of given type.
     *
     * @param deviceType the device type
     * @return true if allowed, false otherwise
     */
    boolean canControlDevice(DeviceType deviceType);
    /**
     * Checks if the person can repair devices.
     *
     * @return true if allowed, false otherwise
     */
    boolean canRepairDevices();
}
