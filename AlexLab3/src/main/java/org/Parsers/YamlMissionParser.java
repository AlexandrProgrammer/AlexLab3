package org.Parsers;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.dataformat.yaml.YAMLFactory;
import org.Base.Mission;

import java.io.File;

public class YamlMissionParser implements IMissionParser {
    @Override
    public Mission parse(File file) throws Exception {
        return new ObjectMapper(new YAMLFactory()).readValue(file, Mission.class);
    }
}