package org.Base;

import com.fasterxml.jackson.annotation.JsonAnySetter;
import java.util.*;

public class Mission {
    private String missionId;
    private String date;
    private String location;
    private String outcome;
    private Curse curse;
    private List<Sorcerer> sorcerers = new ArrayList<>();
    private List<Technique> techniques = new ArrayList<>();
    private Map<String, Object> extraFields = new LinkedHashMap<>();

    public String getMissionId() { return missionId; }
    public void setMissionId(String missionId) { this.missionId = missionId; }

    public String getDate() { return date; }
    public void setDate(String date) { this.date = date; }

    public String getLocation() { return location; }
    public void setLocation(String location) { this.location = location; }

    public String getOutcome() { return outcome; }
    public void setOutcome(String outcome) { this.outcome = outcome; }

    public Curse getCurse() { return curse; }
    public void setCurse(Curse curse) { this.curse = curse; }

    public List<Sorcerer> getSorcerers() { return sorcerers; }
    public void setSorcerers(List<Sorcerer> s) { this.sorcerers = s; }

    public List<Technique> getTechniques() { return techniques; }
    public void setTechniques(List<Technique> techniques) { this.techniques = techniques; }



    @JsonAnySetter
    public void addExtraField(String key, Object value) {
        if ("techniques".equalsIgnoreCase(key) && value instanceof List) {
            this.extraFields.remove(key);
        } else {
            this.extraFields.put(key, value);
        }
    }

    public void setExtraFields(Map<String, Object> extraFields) { this.extraFields = extraFields; }
    public Map<String, Object> getExtraFields() { return extraFields; }
}