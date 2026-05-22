package org.Parsers;
import org.Base.Mission;
import java.io.File;

public interface IMissionParser {
    Mission parse(File file) throws Exception;
}