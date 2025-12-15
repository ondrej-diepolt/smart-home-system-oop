package cz.cvut.fel.omo.model.report.visitor;

import cz.cvut.fel.omo.model.house.House;
import cz.cvut.fel.omo.model.report.ActivityAndUsageReport;
import cz.cvut.fel.omo.model.report.ConsumptionReport;
import cz.cvut.fel.omo.model.report.EventReport;
import cz.cvut.fel.omo.model.report.HouseConfigurationReport;

public interface ReportVisitor {
    void visit(House house);
}
