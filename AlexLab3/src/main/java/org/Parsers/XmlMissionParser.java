package org.Parsers;

import com.fasterxml.jackson.dataformat.xml.XmlMapper;
import org.Base.Mission;

import java.io.File;

public class XmlMissionParser implements IMissionParser {
    @Override
    public Mission parse(File file) throws Exception {
        return new XmlMapper().readValue(file, Mission.class);
    }
}