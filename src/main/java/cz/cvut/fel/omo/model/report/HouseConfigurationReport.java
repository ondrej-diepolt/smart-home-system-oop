package cz.cvut.fel.omo.model.report;

import cz.cvut.fel.omo.model.report.visitor.ReportVisitor;

public class HouseConfigurationReport extends AbstractReport {
    public HouseConfigurationReport(String content) {
        super(content);
    }

    @Override
    public void accept(ReportVisitor visitor) {
        visitor.visit(this);
    }
}
