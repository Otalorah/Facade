package subsystem;

import java.nio.file.Path;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.charset.StandardCharsets;

public class FileWriter {
    public void write(String filePath, String content) throws IOException {
        Files.writeString(Path.of(filePath), content, StandardCharsets.UTF_8);
    }
}
