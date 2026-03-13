package subsystem;

import java.nio.file.Path;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.charset.StandardCharsets;

public class FileReader {
    public String read(String filePath) throws IOException {
        return Files.readString(Path.of(filePath), StandardCharsets.UTF_8);
    }
}
