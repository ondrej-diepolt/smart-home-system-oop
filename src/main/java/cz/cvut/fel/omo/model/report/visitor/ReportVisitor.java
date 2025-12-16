package cz.cvut.fel.omo.model.report.visitor;

import cz.cvut.fel.omo.model.house.House;

/**
 * Visitor interface for report generation entry point.
 */
public interface ReportVisitor {
    /**
     * Visitor interface for report generation entry point.
     */
    void reportVisit(House house);
}
