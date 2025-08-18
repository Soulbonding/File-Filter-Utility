package core;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

public class FileProcessor {
    private final Path file;

    public FileProcessor(Path file) {
        this.file = file;
    }

    public List<String> readLines() throws IOException {
        return Files.readAllLines(file);
    }
}
