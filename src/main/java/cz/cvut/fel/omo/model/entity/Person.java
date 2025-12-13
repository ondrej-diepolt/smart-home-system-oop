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
