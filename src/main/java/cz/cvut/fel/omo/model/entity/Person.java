package cz.cvut.fel.omo.model.entity;

import cz.cvut.fel.omo.model.entity.state.PersonState;
import cz.cvut.fel.omo.model.sports_equipment.SportEquipment;
import lombok.Getter;
import lombok.Setter;
import lombok.extern.java.Log;

@Log
public class Person extends Entity {
    @Getter
    private SportEquipment currentEquipment;

    @Getter
    private boolean isWaitingForEquipment = false;

    private Class<? extends SportEquipment> waitingForType;

    @Getter
    @Setter
    private PersonState state;

    public Person(String name, PersonState state) {
        super(name);
        this.state = state;
    }

    public void gainEquipment(SportEquipment equipment) {
        if (equipment == null) {
            log.warning(String.format("%s attempted to acquire null equipment", name));
            return;
        }

        if (currentEquipment != null) {
            log.warning(String.format("%s already has equipment: %s", name, currentEquipment.getName()));
            return;
        }

        this.currentEquipment = equipment;
        this.isWaitingForEquipment = false;
        this.waitingForType = null;
        log.info(String.format("%s acquired %s (ID: %d)", name, equipment.getName(), equipment.getId()));
    }

    public SportEquipment returnEquipment() {
        if (currentEquipment == null) {
            log.warning(String.format("%s has no equipment to release", name));
            return null;
        }

        SportEquipment released = this.currentEquipment;
        this.currentEquipment = null;
        log.info(String.format("%s released %s (ID: %d)", name, released.getName(), released.getId()));
        return released;
    }

    public boolean hasEquipment() {
        return currentEquipment != null;
    }

    public void startWaitingFor(Class<? extends SportEquipment> equipmentType) {
        if (equipmentType == null) {
            log.warning(String.format("%s attempted to wait for null equipment type", name));
            return;
        }

        this.isWaitingForEquipment = true;
        this.waitingForType = equipmentType;
        log.info(String.format("%s is now waiting for %s", name, equipmentType.getSimpleName()));
    }

    public void stopWaiting() {
        if (isWaitingForEquipment) {
            log.info(String.format("%s stopped waiting for %s", name,
                    waitingForType != null ? waitingForType.getSimpleName() : "equipment"));
        }
        this.isWaitingForEquipment = false;
        this.waitingForType = null;
    }

    public Class<? extends SportEquipment> getWaitingForType() {
        return waitingForType;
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
