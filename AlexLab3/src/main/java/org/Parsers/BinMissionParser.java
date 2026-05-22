package org.Parsers;

import org.Base.Mission;
import org.Base.Sorcerer;
import org.Base.Technique;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;

public class BinMissionParser implements IMissionParser {
    @Override
    public Mission parse(File file) throws Exception {
        Mission mission = new Mission();
        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = br.readLine()) != null) {
                line = line.trim();
                if (line.isEmpty()) continue;

                String[] parts = line.split("\\|", 2);
                if (parts.length < 2) continue;

                String key = parts[0].trim();
                String value = parts[1].trim();

                mapData(mission, key, value);
            }
        }
        return mission;
    }

    private void mapData(Mission m, String key, String value) {
        String upperKey = key.toUpperCase();

        switch (upperKey) {
            case "MISSION_CREATED":
                String[] info = value.split("\\|");
                if (info.length > 0) m.setMissionId(info[0].trim());
                if (info.length > 1) m.setDate(info[1].trim());
                if (info.length > 2) m.setLocation(info[2].trim());
                break;

            case "MISSION_RESULT":
                String result = value.split("\\|")[0].trim();
                m.setOutcome(result);
                break;

            case "SORCERER":
                String[] sData = value.split("\\|");
                if (sData.length >= 2) {
                    Sorcerer s = new Sorcerer();
                    s.setName(sData[0].trim());
                    s.setRank(sData[1].trim());
                    m.getSorcerers().add(s);
                }
                break;

            case "TECHNIQUE":
                String[] tData = value.split("\\|");
                if (tData.length >= 3) {
                    Technique t = new Technique();
                    t.setName(tData[0].trim());
                    t.setType(tData[1].trim());
                    t.setOwner(tData[2].trim());
                    if (tData.length > 3) {
                        try {
                            t.setDamage(Integer.parseInt(tData[3].trim()));
                        } catch (NumberFormatException e) {
                            t.setDamage(0);
                        }
                    }
                    m.getTechniques().add(t);
                }
                break;

            default:
                m.addExtraField(key, value);
                break;
        }
    }
}
