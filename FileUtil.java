package CA;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class FileUtil {
    //reading file
    public static String getText(String fileName) throws IOException {
        String resultString = Files.readString(Path.of(fileName));
        return resultString;
    }

    //writing file
    public static void writeText(String fileName, String text) throws IOException 
    {
        Files.writeString(Path.of(fileName), text);
    }   
}
