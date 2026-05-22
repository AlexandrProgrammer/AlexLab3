package org.Parsers;

import org.Base.Mission;
import org.Base.Sorcerer;
import org.Base.Technique;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.util.LinkedHashMap;
import java.util.Map;

public class TxtMissionParser implements IMissionParser {
    @Override
    public Mission parse(File file) throws Exception {
        Mission mission = new Mission();
        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            String line;
            String currentSection = "GENERAL";

            Sorcerer currentSorcerer = null;
            Technique currentTechnique = null;

            while ((line = br.readLine()) != null) {
                line = line.trim();
                if (line.isEmpty()) continue;

                if (line.startsWith("[") && line.endsWith("]")) {
                    currentSection = line.substring(1, line.length() - 1).toUpperCase();

                    if (currentSection.equals("SORCERER")) {
                        currentSorcerer = new Sorcerer();
                        mission.getSorcerers().add(currentSorcerer);
                    } else if (currentSection.equals("TECHNIQUE")) {
                        currentTechnique = new Technique();
                        mission.getTechniques().add(currentTechnique);
                    }
                    continue;
                }

                String[] parts = line.split("=", 2);
                if (parts.length < 2) continue;

                String key = parts[0].trim();
                String value = parts[1].trim();

                processLine(mission, currentSection, key, value, currentSorcerer, currentTechnique);
            }
        }
        return mission;
    }

    private void processLine(Mission m, String section, String key, String value,
                             Sorcerer s, Technique t) {
        String lowerKey = key.toLowerCase();

        switch (section) {
            case "MISSION":
                if (lowerKey.equals("id") || lowerKey.equals("missionid")) {
                    m.setMissionId(value);
                } else if (lowerKey.equals("location")) {
                    m.setLocation(value);
                } else if (lowerKey.equals("outcome")) {
                    m.setOutcome(value);
                } else if (lowerKey.equals("date")) {
                    m.setDate(value);
                }
                break;

            case "SORCERER":
                if (s != null) {
                    if (lowerKey.equals("name")) s.setName(value);
                    else if (lowerKey.equals("rank")) s.setRank(value);
                }
                break;

            case "TECHNIQUE":
                if (t != null) {
                    if (lowerKey.equals("name")) t.setName(value);
                    else if (lowerKey.equals("type")) t.setType(value);
                    else if (lowerKey.equals("owner")) t.setOwner(value);
                    else if (lowerKey.equals("damage")) {
                        try {
                            t.setDamage(Integer.parseInt(value));
                        } catch (NumberFormatException e) {
                            t.setDamage(0);
                        }
                    }
                }
                break;

            default:
                m.getExtraFields().computeIfAbsent(section, k -> new LinkedHashMap<String, String>());
                ((Map<String, String>) m.getExtraFields().get(section)).put(key, value);
        }
    }
}
