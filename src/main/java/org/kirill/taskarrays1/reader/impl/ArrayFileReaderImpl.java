package org.kirill.taskarrays1.reader.impl;

import org.kirill.taskarrays1.exception.ArrayException;
import org.kirill.taskarrays1.reader.ArrayFileReader;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

public class ArrayFileReaderImpl implements ArrayFileReader {
    @Override
    public List<String> readAllFile(String pathToFile) throws ArrayException {
        Path path = Path.of(pathToFile);
        try {
            return Files.readAllLines(path);
        } catch (IOException e){
            throw new ArrayException("Cannot read file: " + path, e);
        }
    }
}
