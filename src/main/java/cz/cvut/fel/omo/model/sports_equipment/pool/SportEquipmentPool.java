package cz.cvut.fel.omo.model.sports_equipment.pool;

import cz.cvut.fel.omo.model.sports_equipment.SportEquipment;

import java.util.ArrayList;
import java.util.List;

public class SportEquipmentPool {
    private List<SportEquipment> equipment;

    public SportEquipmentPool() {
        this.equipment = new ArrayList<>();
    }

    public void addEquipment(SportEquipment item) {
        equipment.add(item);
    }

    public SportEquipment borrowEquipment(Class<? extends SportEquipment> type) {
        //TODO Kdo si půjčuje? Smí? atd. == Integrace s Person
        for (SportEquipment item : equipment) {
            if (type.isInstance(item) && item.isAvailable()) {
                item.acquire();
                return item;
            }
        }
        return null;
    }

    public void returnEquipment(SportEquipment item) {
        if (equipment.contains(item)) {
            item.release();
        }
    }

    public int getAvailableCount(Class<? extends SportEquipment> type) {
        int count = 0;
        for (SportEquipment item : equipment) {
            if (type.isInstance(item) && item.isAvailable()) {
                count++;
            }
        }
        return count;
    }

    public List<SportEquipment> getAllEquipment() {
        return new ArrayList<>(equipment);
    }
}
