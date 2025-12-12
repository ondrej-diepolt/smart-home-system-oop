package cz.cvut.fel.omo.model.entity.state;

public interface PersonState {
    PersonState child();
    PersonState adult();
    String getStateName();
}
