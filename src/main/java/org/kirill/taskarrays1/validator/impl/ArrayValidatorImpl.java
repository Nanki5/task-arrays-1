package org.kirill.taskarrays1.validator.impl;

import org.kirill.taskarrays1.validator.ArrayValidator;

import java.util.regex.Pattern;

import static org.kirill.taskarrays1.parser.LineParserImpl.DELIMITER_REGEX;

public class ArrayValidatorImpl implements ArrayValidator {
    private static final String NUMBER_REGEX = "-?\\d{1,10}";

    private static final String ARRAY_LINE_REGEX = "\\s*" + NUMBER_REGEX + "(" + DELIMITER_REGEX + NUMBER_REGEX + ")*" + "\\s";

    private static final Pattern ARRAY_LINE_PATTERN = Pattern.compile(ARRAY_LINE_REGEX);
//    private static final Pattern ARRAY_LINE_PATTERN = Pattern.compile("^\\s*-?\\d(\\s*[,;]+\\s*-?\\d)*\\s*$");
    @Override
    public boolean isValid(String line) {
        if(line == null || line.isBlank()){
            return false;
        }
        return ARRAY_LINE_PATTERN.matcher(line).matches();
    }
}
