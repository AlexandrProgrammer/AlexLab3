package org.Output;
import org.Base.Mission;

public class SummaryBase implements Summary {
    protected Mission mission;
    public SummaryBase(Mission mission) { this.mission = mission; }

    @Override
    public String getOutput() {
        return "========== ОТЧЕТ ПО МИССИИ ==========\n" +
                "ID: " + mission.getMissionId() + "\n" +
                "Локация: " + mission.getLocation() + "\n" +
                "Дата: " + mission.getDate() + "\n" +
                "Результат: " + mission.getOutcome() + "\n";
    }
}
