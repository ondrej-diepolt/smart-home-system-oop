package cz.cvut.fel.omo.model.report;

import lombok.Getter;
import lombok.Setter;

public abstract class AbstractReport{
    @Getter
    @Setter
    private String content;

    protected AbstractReport(String content) {
        this.content = content;
    }

}
