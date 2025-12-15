package cz.cvut.fel.omo.model.report.visitor;

public interface Visitable {
    void accept(Visitor visitor);
}
