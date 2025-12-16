package cz.cvut.fel.omo.model.report.visitor;

import cz.cvut.fel.omo.model.house.House;
import cz.cvut.fel.omo.model.report.ActivityAndUsageReport;
import cz.cvut.fel.omo.model.report.ConsumptionReport;
import cz.cvut.fel.omo.model.report.EventReport;
import cz.cvut.fel.omo.model.report.HouseConfigurationReport;
import cz.cvut.fel.omo.service.SmartHomeSystem;

import java.io.File;
import java.io.IOException;
import java.io.PrintWriter;
import java.nio.charset.StandardCharsets;

public class TextFileReportVisitor implements ReportVisitor {

    public TextFileReportVisitor() {
    }

    private void writeToFile(String filename, String content, String title) {
        String outputDirectory = "reports";
        File dir = new File(outputDirectory);

        if (!dir.exists()) {
            boolean created = dir.mkdir();
            System.out.println("ℹ️ Vytvořen adresář pro reporty: " + outputDirectory + ", byl vytvoren: " + created);
        }

        String fullPath = outputDirectory + File.separator + filename;

        try (PrintWriter writer = new PrintWriter(fullPath, StandardCharsets.UTF_8)) {
            writer.println("==================================================");
            writer.println(" " + title);
            writer.println("==================================================");
            writer.println(content);
            writer.println("\n[Vygenerováno systémem SmartHome Report System]");
            System.out.println("✅ Report úspěšně uložen: " + fullPath);
        } catch (IOException e) {
            System.err.println("❌ CHYBA: Nepodařilo se zapsat report do souboru: " + fullPath);
            e.printStackTrace();
        }
    }

    @Override
    public void visit(House house) {
        HouseConfigurationReport configVisitor = new HouseConfigurationReport();
        house.accept(configVisitor);
        writeToFile("house_configuration_report.txt", configVisitor.getStringBuilderResult(), "HOUSE CONFIGURATION REPORT");

        EventReport eventVisitor = new EventReport();
        writeToFile("event_report.txt", eventVisitor.getStringBuilderResult(), "EVENT REPORT");

        SmartHomeSystem smartHomeSystem = SmartHomeSystem.getInstance();
        ActivityAndUsageReport activityReportVisitor = smartHomeSystem.getActivityAndUsageReport();
        writeToFile("activity_and_usage_report.txt", activityReportVisitor.getStringBuilderResult(), "ACTIVITY AND USAGE REPORT");

        ConsumptionReport consumptionVisitor = new ConsumptionReport();
        house.accept(consumptionVisitor);
        writeToFile("consumption_report.txt", consumptionVisitor.getStringBuilderResult(), "CONSUMPTION REPORT");
    }
}
