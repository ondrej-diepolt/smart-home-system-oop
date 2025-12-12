package cz.cvut.fel.omo.model.entity;

import cz.cvut.fel.omo.model.entity.state.PersonState;
import lombok.Getter;
import lombok.Setter;

public class Person extends Entity {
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
