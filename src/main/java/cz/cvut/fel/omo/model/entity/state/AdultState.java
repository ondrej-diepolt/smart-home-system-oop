package cz.cvut.fel.omo.model.entity.state;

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
}
