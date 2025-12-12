package cz.cvut.fel.omo.entity.state;

public interface PersonState {
    PersonState child();
    PersonState adult();
    String getStateName();
}
