package cz.cvut.fel.omo.model.sports_equipment.factory;

import cz.cvut.fel.omo.model.sports_equipment.Bike;
import cz.cvut.fel.omo.model.sports_equipment.SportEquipment;
/**
 * Factory for creating {@link Bike} instances.
 */
public class BikeFactory implements SportEquipmentFactory {
    private static int idCounter = 0;

    @Override
    public SportEquipment create() {
        return new Bike(idCounter++);
    }
}
