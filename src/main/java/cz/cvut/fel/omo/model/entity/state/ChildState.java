package cz.cvut.fel.omo.model.entity.state;

public class ChildState implements PersonState {

    public ChildState() {}

    @Override
    public PersonState child() {
        return this;
    }

    @Override
    public PersonState adult() {
        return new AdultState();
    }

    @Override
    public String getStateName() {
        return "Child";
    }
}
