package org.Parsers;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.Base.Mission;
import java.io.File;

public class JsonMissionParser implements IMissionParser {
    @Override
    public Mission parse(File file) throws Exception {
        return new ObjectMapper().readValue(file, Mission.class);
    }
}