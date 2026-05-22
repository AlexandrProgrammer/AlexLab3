package org.Output;
import org.Base.Mission;

public class DetailedSummary extends SummaryDecorator {
    private final Mission mission;

    public DetailedSummary(Summary summary, Mission mission) {
        super(summary);
        this.mission = mission;
    }

    @Override
    public String getOutput() {
        StringBuilder sb = new StringBuilder(super.getOutput());
        if (!mission.getExtraFields().isEmpty()) {
            sb.append("\n>>> РАСШИРЕННАЯ АНАЛИТИКА <<<\n");
            mission.getExtraFields().forEach((k, v) -> sb.append(k).append(": ").append(v).append("\n"));
        }
        return sb.toString();
    }
}