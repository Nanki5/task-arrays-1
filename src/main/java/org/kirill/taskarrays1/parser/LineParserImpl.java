package org.kirill.taskarrays1.parser;

import org.kirill.taskarrays1.parser.impl.LineParser;

public class LineParserImpl implements LineParser {
    public static final String DELIMITER_REGEX = "\\s*[,;]\\s*";
    @Override
    public int[] parseLine(String line) {
        String[] items = line.split(DELIMITER_REGEX);
        return new int[0];
    }
}
