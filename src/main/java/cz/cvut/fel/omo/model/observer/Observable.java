package cz.cvut.fel.omo.model.observer;

/**
 * Observable interface as part of the Observer design pattern.
 * <p>
 * Implementing classes allow observers to register and be notified
 * about state changes.
 */
public interface Observable {

    /**
     * Registers an observer to receive updates.
     *
     * @param observer observer to register
     */
    void registerObserver(Observer observer);

    /**
     * Removes a previously registered observer.
     *
     * @param observer observer to remove
     */
    void removeObserver(Observer observer);

    /**
     * Notifies all registered observers about a state change.
     */
    void notifyObservers();
}
