package cz.cvut.fel.omo.model.report.visitor;


/**
 * Interface for objects that can be visited by a {@link Visitor}.
 */
public interface Visitable {
    /**
     * Accepts a visitor.
     *
     * @param visitor visitor instance
     */
    void accept(Visitor visitor);
}
