package org.kirill.taskarrays1;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.kirill.taskarrays1.exception.ArrayException;
import org.kirill.taskarrays1.reader.ArrayFileReader;
import org.kirill.taskarrays1.reader.impl.ArrayFileReaderImpl;

import java.util.List;
import java.util.regex.Pattern;

/**
 * Hello world!
 *
 */
public class App 
{
    private static final String FILE_PATH = "data/array.txt";
    static Logger logger = LogManager.getLogger();

    public static void main( String[] args )
    {
        Pattern pattern = Pattern.compile("\\d+");
        ArrayFileReader arrayFileReader = new ArrayFileReaderImpl();
        try {
            List<String> arr = arrayFileReader.readAllFile(FILE_PATH);
            for(String string : arr){
                System.out.println(string);
                System.out.println(pattern.matcher(string).matches());
            }

        } catch (ArrayException e) {
            throw new RuntimeException(e);
        }

//        logger.info("info first prg");
//        try{
//            throw new RuntimeException("Exception 1");
//        } catch (RuntimeException e){
//            logger.log(Level.ERROR, "first Runtime" , e);
//        }

    }
}
