package org.Parsers;
import java.io.File;

public class MissionParserFactory {
    public static IMissionParser getParser(File file) {
        String name = file.getName().toLowerCase();
        if (name.endsWith(".json")) return new JsonMissionParser();
        if (name.endsWith(".xml")) return new XmlMissionParser();
        if (name.endsWith(".yaml") || name.endsWith(".yml")) return new YamlMissionParser();
        if (name.endsWith(".txt")) return new TxtMissionParser();
        return new BinMissionParser();
    }
}