package cz.cvut.fel.omo.model.report.visitor;

import cz.cvut.fel.omo.model.report.ActivityAndUsageReport;
import cz.cvut.fel.omo.model.report.ConsumptionReport;
import cz.cvut.fel.omo.model.report.EventReport;
import cz.cvut.fel.omo.model.report.HouseConfigurationReport;

public interface ReportVisitor {
    void visit(HouseConfigurationReport report);
    void visit(EventReport report);
    void visit(ActivityAndUsageReport report);
    void visit(ConsumptionReport report);
}
