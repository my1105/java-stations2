import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class Station11 {

    public static void q1(Path inputFile, Path outputFile) {
        // ここから
        try {
            String input = Files.readString(inputFile);
            int value = Integer.parseInt(input.trim());
            String output = String.valueOf(value * 2);
            Files.writeString(outputFile, output);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        // ここまで
    }
}
