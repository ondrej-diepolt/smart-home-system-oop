package cz.cvut.fel.omo.model.entity.state;

import cz.cvut.fel.omo.model.device.factory.DeviceType;
import cz.cvut.fel.omo.model.sports_equipment.SportEquipment;

public interface PersonState {
    PersonState child();
    PersonState adult();
    String getStateName();

    boolean canUseSportEquipment(Class<? extends SportEquipment> equipmentType);
    boolean canControlDevice(DeviceType deviceType);
    boolean canRepairDevices();
}
