package cz.cvut.fel.omo.model.sports_equipment.factory;

import cz.cvut.fel.omo.model.sports_equipment.SportEquipment;

/**
 * Factory interface for creating sport equipment instances.
 */
public interface SportEquipmentFactory {
    /**
     * Creates a new sport equipment instance.
     *
     * @return new sport equipment
     */
    SportEquipment create();
}
