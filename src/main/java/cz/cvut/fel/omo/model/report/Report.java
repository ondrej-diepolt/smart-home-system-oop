package cz.cvut.fel.omo.model.report;

import cz.cvut.fel.omo.model.report.visitor.ReportVisitor;

public interface Report {
    void accept(ReportVisitor visitor);
}
