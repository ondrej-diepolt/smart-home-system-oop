package cz.cvut.fel.omo.model.report;

import lombok.Getter;

public abstract class AbstractReport implements Report {
    @Getter
    private final String content;

    protected AbstractReport(String content) {
        this.content = content;
    }

}
