package org.kirill.taskarrays1.reader;

import org.kirill.taskarrays1.exception.ArrayException;

import java.util.List;

public interface ArrayFileReader {
    List<String> readAllFile(String pathToFile) throws ArrayException;
}
