package cz.cvut.fel.omo.model.report.visitor;

import cz.cvut.fel.omo.model.house.House;

public interface ReportVisitor {
    void visit(House house);
}
