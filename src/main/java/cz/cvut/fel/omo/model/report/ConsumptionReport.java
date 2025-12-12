package cz.cvut.fel.omo.model.report;

import cz.cvut.fel.omo.model.report.visitor.ReportVisitor;

public class ConsumptionReport extends AbstractReport {
    public ConsumptionReport(String content) {
        super(content);
    }

    @Override
    public void accept(ReportVisitor visitor) {
        visitor.visit(this);
    }
}
